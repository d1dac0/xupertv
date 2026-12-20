<#
.SYNOPSIS
    Checks that this machine can build the XuperTV Gradle project.

.DESCRIPTION
    Validates and prints:
      - JDK 17 (version reported by JAVA_HOME)
      - Android SDK path from java-project/local.properties
      - Android build-tools 36.1.0
      - Android platform android-36
      - Python 3
      - Whether keystore.properties exists (optional, for signed builds)

    Exits 1 and lists what is missing when a requirement fails, 0 otherwise.

.EXAMPLE
    powershell -ExecutionPolicy Bypass -File java-project/tools/check_build_env.ps1
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Continue'

$projectDir         = Split-Path -Parent $PSScriptRoot
$localProperties    = Join-Path $projectDir 'local.properties'
$keystoreProperties = Join-Path $projectDir 'keystore.properties'
$exampleProperties  = Join-Path $projectDir 'local.properties.example'
$requiredBuildTools = '36.1.0'
$requiredPlatform   = 'android-36'

$script:failures = New-Object System.Collections.Generic.List[string]

function Write-Check {
    param(
        [string]$Name,
        [ValidateSet('OK', 'FAIL', 'WARN')][string]$Status,
        [string]$Detail
    )
    $tag = switch ($Status) {
        'OK'   { '[ OK ]' }
        'FAIL' { '[FAIL]' }
        'WARN' { '[WARN]' }
    }
    $color = switch ($Status) {
        'OK'   { 'Green' }
        'FAIL' { 'Red' }
        'WARN' { 'Yellow' }
    }
    Write-Host ("{0} " -f $tag) -ForegroundColor $color -NoNewline
    Write-Host ("{0,-12} {1}" -f $Name, $Detail)
    if ($Status -eq 'FAIL') {
        $script:failures.Add("${Name}: $Detail")
    }
}

Write-Host "XuperTV build environment check"
Write-Host "Project: $projectDir"
Write-Host ""

# --- JDK 17 -----------------------------------------------------------------
$javaExe = $null
if ([string]::IsNullOrWhiteSpace($env:JAVA_HOME)) {
    Write-Check 'JDK 17' 'FAIL' 'JAVA_HOME is not set (point it to a JDK 17 installation)'
}
else {
    $javaExe = Join-Path $env:JAVA_HOME 'bin\java.exe'
    if (-not (Test-Path $javaExe)) {
        Write-Check 'JDK 17' 'FAIL' "JAVA_HOME=$env:JAVA_HOME has no bin\java.exe"
    }
    else {
        $versionOutput = (cmd /c "`"$javaExe`" -version 2>&1" | Out-String)
        $major = $null
        if ($versionOutput -match 'version "(\d+)(?:\.(\d+))?') {
            $major = [int]$Matches[1]
            if ($major -eq 1 -and $Matches[2]) { $major = [int]$Matches[2] }
        }
        $firstLine = ($versionOutput -split "`r?`n" | Where-Object { $_.Trim() } | Select-Object -First 1)
        if ($null -eq $major) {
            Write-Check 'JDK 17' 'FAIL' "could not read the Java version from $javaExe"
        }
        elseif ($major -ne 17) {
            Write-Check 'JDK 17' 'FAIL' "found Java $major ($firstLine), need JDK 17 (JAVA_HOME=$env:JAVA_HOME)"
        }
        else {
            Write-Check 'JDK 17' 'OK' "$firstLine (JAVA_HOME=$env:JAVA_HOME)"
        }
    }
}

# --- Android SDK from local.properties --------------------------------------
$sdkDir = $null
if (-not (Test-Path $localProperties)) {
    Write-Check 'Android SDK' 'FAIL' "local.properties not found - copy local.properties.example to local.properties and set sdk.dir"
}
else {
    $sdkLine = Select-String -Path $localProperties -Pattern '^\s*sdk\.dir\s*=' | Select-Object -First 1
    if (-not $sdkLine) {
        Write-Check 'Android SDK' 'FAIL' "no sdk.dir entry in $localProperties"
    }
    else {
        $sdkDir = ($sdkLine.Line -split '=', 2)[1].Trim()
        if ($sdkDir -match '^[A-Za-z]:[\\/]' -or $sdkDir.StartsWith('/')) {
            # Already a native path: only normalize separators.
            $sdkDir = $sdkDir.Replace('/', '\')
        }
        else {
            # Java properties escaping: \\ -> \, \: -> :
            $sdkDir = $sdkDir -replace '\\\\', '\' -replace '\\:', ':'
            $sdkDir = $sdkDir.Replace('/', '\')
        }
        if (-not (Test-Path $sdkDir)) {
            Write-Check 'Android SDK' 'FAIL' "sdk.dir points to a missing directory: $sdkDir"
            $sdkDir = $null
        }
        else {
            Write-Check 'Android SDK' 'OK' $sdkDir
        }
    }
}

# --- build-tools 36.1.0 and platform android-36 ------------------------------
if ($sdkDir) {
    $buildToolsDir = Join-Path (Join-Path $sdkDir 'build-tools') $requiredBuildTools
    if (Test-Path $buildToolsDir) {
        Write-Check 'build-tools' 'OK' "$requiredBuildTools ($buildToolsDir)"
    }
    else {
        Write-Check 'build-tools' 'FAIL' "$requiredBuildTools not installed under $sdkDir\build-tools (install it with sdkmanager `"build-tools;$requiredBuildTools`")"
    }

    $platformDir = Join-Path (Join-Path $sdkDir 'platforms') $requiredPlatform
    if ((Test-Path $platformDir) -and (Test-Path (Join-Path $platformDir 'android.jar'))) {
        Write-Check 'platform' 'OK' "$requiredPlatform ($platformDir)"
    }
    elseif (Test-Path $platformDir) {
        Write-Check 'platform' 'FAIL' "$platformDir exists but android.jar is missing (reinstall with sdkmanager `"platforms;$requiredPlatform`")"
    }
    else {
        Write-Check 'platform' 'FAIL' "$requiredPlatform not installed under $sdkDir\platforms (install it with sdkmanager `"platforms;$requiredPlatform`")"
    }
}
else {
    Write-Check 'build-tools' 'FAIL' "skipped - Android SDK path unknown"
    Write-Check 'platform' 'FAIL' "skipped - Android SDK path unknown"
}

# --- Python 3 ---------------------------------------------------------------
$pythonInfo = $null
foreach ($candidate in @('python', 'python3', 'py')) {
    $cmd = Get-Command $candidate -ErrorAction SilentlyContinue
    if (-not $cmd) { continue }
    $pyOutput = (cmd /c "$candidate --version 2>&1" | Out-String).Trim()
    if ($pyOutput -match 'Python (\d+)\.(\d+)') {
        if ([int]$Matches[1] -eq 3) {
            $pythonInfo = "$pyOutput ($($cmd.Source))"
            break
        }
        if (-not $pythonInfo) { $pythonInfo = "found $pyOutput, need Python 3" }
    }
}
if ($pythonInfo -and $pythonInfo -match '^Python 3') {
    Write-Check 'Python 3' 'OK' $pythonInfo
}
elseif ($pythonInfo) {
    Write-Check 'Python 3' 'FAIL' $pythonInfo
}
else {
    Write-Check 'Python 3' 'FAIL' 'python not found on PATH'
}

# --- keystore.properties (optional) -----------------------------------------
if (Test-Path $keystoreProperties) {
    Write-Check 'keystore' 'OK' "keystore.properties found (signed release builds enabled)"
}
else {
    Write-Check 'keystore' 'WARN' "keystore.properties not found - only needed for signed release builds, debug builds work without it"
}

# --- summary ----------------------------------------------------------------
Write-Host ""
if ($script:failures.Count -gt 0) {
    Write-Host "Missing or invalid requirements ($($script:failures.Count)):" -ForegroundColor Red
    $i = 0
    foreach ($failure in $script:failures) {
        $i++
        Write-Host ("  {0}. {1}" -f $i, $failure)
    }
    Write-Host ""
    Write-Host "Fix the items above, then re-run this script."
    Write-Host "Required versions are documented in java-project/README.md."
    exit 1
}

Write-Host "Environment OK - JDK 17, SDK $requiredPlatform + build-tools $requiredBuildTools, Python 3." -ForegroundColor Green
exit 0
