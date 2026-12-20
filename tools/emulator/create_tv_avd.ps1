<#
.SYNOPSIS
    Creates a reproducible Android TV AVD for XuperTV testing.

.DESCRIPTION
    Creates an AVD with avdmanager and then pins the hardware settings that
    matter for TV testing (RAM, heap, data partition, 1080p/xhdpi display,
    software GPU, remote-friendly input) in the AVD's config.ini.

    The script is additive only: if an AVD with the requested name already
    exists it stops. It never deletes, recreates or edits another AVD, and it
    never starts the emulator.

    If the requested system image is not installed, the script prints the
    exact sdkmanager command to install it and exits with code 2.

.PARAMETER Name
    AVD name. Default: xtv_tv_test.

.PARAMETER ApiLevel
    API level of the system image. Default: 33.

.PARAMETER Tag
    System image tag. Default: google_apis.

.PARAMETER Abi
    System image ABI. Default: x86_64 (Intel/AMD hosts; use arm64-v8a on Apple Silicon).

.PARAMETER Device
    avdmanager device profile. Default: empty, which auto-selects tv_1080p when
    available and falls back to a phone profile otherwise.

.PARAMETER RamMb
    hw.ramSize in MB. Default: 2048.

.PARAMETER HeapMb
    vm.heapSize in MB. Default: 256.

.PARAMETER DataPartitionGb
    disk.dataPartition.size in GB. Default: 4.

.PARAMETER SdCardMb
    SD card size in MB. Default: 512.

.PARAMETER SdkRoot
    Android SDK root. Defaults to ANDROID_SDK_ROOT, ANDROID_HOME or a known
    install location.

.EXAMPLE
    .\create_tv_avd.ps1

.EXAMPLE
    .\create_tv_avd.ps1 -Name xtv_tv_api28_lowram -ApiLevel 28 -RamMb 1536 -DataPartitionGb 2

.NOTES
    Requires JDK 17 (JAVA_HOME) and Android cmdline-tools.
#>
[CmdletBinding()]
param(
    [string]$Name = 'xtv_tv_test',
    [int]$ApiLevel = 33,
    [string]$Tag = 'google_apis',
    [string]$Abi = 'x86_64',
    [string]$Device = '',
    [int]$RamMb = 2048,
    [int]$HeapMb = 256,
    [int]$DataPartitionGb = 4,
    [int]$SdCardMb = 512,
    [string]$SdkRoot = ''
)

$ErrorActionPreference = 'Stop'

function Find-SdkRoot {
    param([string]$Explicit)

    $candidates = New-Object System.Collections.Generic.List[string]
    if ($Explicit) { $candidates.Add($Explicit) }
    if ($env:ANDROID_SDK_ROOT) { $candidates.Add($env:ANDROID_SDK_ROOT) }
    if ($env:ANDROID_HOME) { $candidates.Add($env:ANDROID_HOME) }
    if ($env:LOCALAPPDATA) { $candidates.Add((Join-Path $env:LOCALAPPDATA 'Android\Sdk')) }
    if ($env:USERPROFILE) { $candidates.Add((Join-Path $env:USERPROFILE 'tools\android-sdk')) }

    foreach ($candidate in $candidates) {
        if ($candidate -and (Test-Path -LiteralPath (Join-Path $candidate 'cmdline-tools'))) {
            return (Resolve-Path -LiteralPath $candidate).Path
        }
    }
    return $null
}

function Find-CmdlineTools {
    param([string]$SdkRoot)

    $root = Join-Path $SdkRoot 'cmdline-tools'
    $latest = Join-Path $root 'latest'
    if (Test-Path -LiteralPath (Join-Path $latest 'bin\avdmanager.bat')) {
        return $latest
    }

    $dirs = Get-ChildItem -LiteralPath $root -Directory -ErrorAction SilentlyContinue |
        Where-Object { Test-Path -LiteralPath (Join-Path $_.FullName 'bin\avdmanager.bat') } |
        Sort-Object Name -Descending
    if ($dirs) { return $dirs[0].FullName }
    return $null
}

function Get-AvdHomes {
    # avdmanager uses ANDROID_USER_HOME\avd (default ~\.android\avd) and
    # ignores ANDROID_AVD_HOME, while the emulator may honour
    # ANDROID_AVD_HOME. Check every location that could hold an AVD.
    $homes = New-Object System.Collections.Generic.List[string]
    if ($env:ANDROID_USER_HOME) { $homes.Add((Join-Path $env:ANDROID_USER_HOME 'avd')) }
    if ($env:ANDROID_AVD_HOME) { $homes.Add($env:ANDROID_AVD_HOME) }
    if ($env:USERPROFILE) { $homes.Add((Join-Path $env:USERPROFILE '.android\avd')) }
    return @($homes | Select-Object -Unique)
}

function Invoke-Native {
    # avdmanager/sdkmanager write warnings to stderr even on success. With
    # $ErrorActionPreference = 'Stop' those would become terminating errors,
    # so relax it locally and always return output plus exit code.
    param(
        [string]$Command,
        [string[]]$Arguments,
        [string]$InputText
    )

    $ErrorActionPreference = 'Continue'
    if ($null -ne $InputText) {
        $output = ($InputText | & $Command @Arguments 2>&1 | Out-String)
    } else {
        $output = (& $Command @Arguments 2>&1 | Out-String)
    }
    return [pscustomobject]@{ Output = $output; ExitCode = $LASTEXITCODE }
}

function Set-IniValue {
    param(
        [string]$Path,
        [string]$Key,
        [string]$Value
    )

    $lines = New-Object System.Collections.Generic.List[string]
    if (Test-Path -LiteralPath $Path) {
        foreach ($line in (Get-Content -LiteralPath $Path)) { $lines.Add($line) }
    }

    $pattern = '^\s*' + [regex]::Escape($Key) + '\s*='
    $found = $false
    for ($i = 0; $i -lt $lines.Count; $i++) {
        if ($lines[$i] -match $pattern) {
            $lines[$i] = '{0}={1}' -f $Key, $Value
            $found = $true
        }
    }
    if (-not $found) { $lines.Add(('{0}={1}' -f $Key, $Value)) }

    [System.IO.File]::WriteAllText($Path, (($lines -join "`r`n") + "`r`n"))
}

# ---------------------------------------------------------------------------
# Locate the SDK and tools
# ---------------------------------------------------------------------------

$sdk = Find-SdkRoot -Explicit $SdkRoot
if (-not $sdk) {
    Write-Error 'Android SDK not found. Pass -SdkRoot, or set ANDROID_SDK_ROOT / ANDROID_HOME.'
    exit 1
}

$cmdline = Find-CmdlineTools -SdkRoot $sdk
if (-not $cmdline) {
    Write-Error ("cmdline-tools with avdmanager not found under '{0}'. Install them with sdkmanager." -f (Join-Path $sdk 'cmdline-tools'))
    exit 1
}

$avdmanager = Join-Path $cmdline 'bin\avdmanager.bat'
$sdkmanager = Join-Path $cmdline 'bin\sdkmanager.bat'
$emulator = Join-Path $sdk 'emulator\emulator.exe'

if ($env:JAVA_HOME) {
    $env:PATH = (Join-Path $env:JAVA_HOME 'bin') + ';' + $env:PATH
}
if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
    Write-Error 'java not found. Set JAVA_HOME (JDK 17) or put java on PATH.'
    exit 1
}

$avdHomes = @(Get-AvdHomes)
$avdHome = $avdHomes[0]
$imagePackage = 'system-images;android-{0};{1};{2}' -f $ApiLevel, $Tag, $Abi
$imageDir = Join-Path $sdk ('system-images\android-{0}\{1}\{2}' -f $ApiLevel, $Tag, $Abi)

Write-Host ("SDK root      : {0}" -f $sdk)
Write-Host ("cmdline-tools : {0}" -f $cmdline)
Write-Host ("AVD home(s)   : {0}" -f ($avdHomes -join '; '))
Write-Host ("System image  : {0}" -f $imagePackage)
Write-Host ''

# ---------------------------------------------------------------------------
# Never touch an existing AVD
# ---------------------------------------------------------------------------

$avdDir = $null
$avdIni = $null
foreach ($avdHomeCandidate in $avdHomes) {
    $candidateDir = Join-Path $avdHomeCandidate ($Name + '.avd')
    $candidateIni = Join-Path $avdHomeCandidate ($Name + '.ini')
    if (Test-Path -LiteralPath $candidateDir) { $avdDir = $candidateDir }
    if (Test-Path -LiteralPath $candidateIni) { $avdIni = $candidateIni }
}
if ($avdDir -or $avdIni) {
    Write-Error ("AVD '{0}' already exists (dir: {1}, ini: {2}). Refusing to modify it; choose another -Name or remove it yourself." -f $Name, $avdDir, $avdIni)
    exit 1
}

# ---------------------------------------------------------------------------
# Require the system image, otherwise print the exact install command
# ---------------------------------------------------------------------------

if (-not (Test-Path -LiteralPath $imageDir)) {
    Write-Host ("System image not installed: {0}" -f $imagePackage) -ForegroundColor Yellow
    Write-Host 'Install it with:'
    Write-Host ('  & "{0}" "{1}"' -f $sdkmanager, $imagePackage)
    Write-Host 'Accept licenses with:'
    Write-Host ('  & "{0}" --licenses' -f $sdkmanager)
    exit 2
}

# ---------------------------------------------------------------------------
# Pick a device profile: TV first, otherwise a 1080p phone profile
# ---------------------------------------------------------------------------

$deviceResult = Invoke-Native -Command $avdmanager -Arguments @('list', 'device')
$deviceOut = $deviceResult.Output
$deviceProfile = $Device
$deviceIsTv = $false
if (-not $deviceProfile) {
    if ($deviceOut -match '"tv_1080p"') {
        $deviceProfile = 'tv_1080p'
        $deviceIsTv = $true
    } elseif ($deviceOut -match '"tv_720p"') {
        $deviceProfile = 'tv_720p'
        $deviceIsTv = $true
    } elseif ($deviceOut -match '"Nexus 5"') {
        $deviceProfile = 'Nexus 5'
    } elseif ($deviceOut -match '"pixel"') {
        $deviceProfile = 'pixel'
    } else {
        $deviceProfile = 'medium_phone'
    }
} else {
    $deviceIsTv = ($deviceProfile -match '^tv_')
}

if ($deviceIsTv) {
    Write-Host ("Device profile: {0} (TV)" -f $deviceProfile)
} else {
    Write-Host ("Device profile: {0} (phone profile; display overridden to 1920x1080 xhdpi)" -f $deviceProfile)
}

# ---------------------------------------------------------------------------
# Create the AVD (no --force: avdmanager must not overwrite anything)
# ---------------------------------------------------------------------------

$createArgs = @(
    'create', 'avd',
    '--name', $Name,
    '--package', $imagePackage,
    '--device', $deviceProfile,
    '--sdcard', ('{0}M' -f $SdCardMb)
)

Write-Host ''
Write-Host ("Running: avdmanager {0}" -f ($createArgs -join ' '))
$createResult = Invoke-Native -Command $avdmanager -Arguments $createArgs -InputText 'no'
$createOutput = $createResult.Output
$createExit = $createResult.ExitCode
Write-Host $createOutput.Trim()

$config = $null
foreach ($avdHomeCandidate in $avdHomes) {
    $candidate = Join-Path $avdHomeCandidate ($Name + '.avd\config.ini')
    if (Test-Path -LiteralPath $candidate) {
        $avdDir = Split-Path -Parent $candidate
        $config = $candidate
        break
    }
}

if ($createExit -ne 0 -or -not $config) {
    Write-Error ("avdmanager failed to create AVD '{0}' (exit {1})." -f $Name, $createExit)
    if ($createExit -ne 0) { exit $createExit }
    exit 1
}

# ---------------------------------------------------------------------------
# Pin hardware settings in config.ini (documented in README.md)
# ---------------------------------------------------------------------------

# $config was located above, in whichever AVD home avdmanager used.
$settings = [ordered]@{
    'hw.ramSize'               = $RamMb
    'vm.heapSize'              = $HeapMb
    'disk.dataPartition.size'  = ('{0}G' -f $DataPartitionGb)
    'hw.lcd.width'             = 1920
    'hw.lcd.height'            = 1080
    'hw.lcd.density'           = 320
    'hw.initialOrientation'    = 'landscape'
    'hw.keyboard'              = 'yes'
    'hw.dPad'                  = 'yes'
    'hw.gpu.enabled'           = 'yes'
    'hw.gpu.mode'              = 'swiftshader_indirect'
    'hw.cpu.ncore'             = 4
    'hw.audioInput'            = 'no'
    'hw.camera.back'           = 'none'
    'hw.camera.front'          = 'none'
    'showDeviceFrame'          = 'no'
    'PlayStore.enabled'        = 'no'
    'fastboot.forceColdBoot'   = 'yes'
    'fastboot.forceFastBoot'   = 'no'
}

foreach ($key in $settings.Keys) {
    Set-IniValue -Path $config -Key $key -Value ([string]$settings[$key])
}

Write-Host ''
Write-Host ("AVD created: {0}" -f $Name) -ForegroundColor Green
Write-Host ("  Path      : {0}" -f $avdDir)
Write-Host ("  Config    : {0}" -f $config)
Write-Host ("  Image     : {0}" -f $imagePackage)
Write-Host ("  Device    : {0}" -f $deviceProfile)
Write-Host ("  RAM/heap : {0} MB / {1} MB" -f $RamMb, $HeapMb)
Write-Host ("  Display   : 1920x1080 @ 320 dpi (xhdpi), landscape")
Write-Host ("  Data      : {0} GB, SD card {1} MB" -f $DataPartitionGb, $SdCardMb)
Write-Host ''
if (Test-Path -LiteralPath $emulator) {
    Write-Host 'Start it with:'
    Write-Host ('  & "{0}" -avd {1} -no-snapshot -gpu swiftshader_indirect' -f $emulator, $Name)
} else {
    Write-Host ("Emulator not installed at '{0}'. Install it with:" -f $emulator)
    Write-Host ('  & "{0}" "emulator"' -f $sdkmanager)
}
Write-Host 'Then: adb wait-for-device; adb install -r <app>-universal-debug.apk'
