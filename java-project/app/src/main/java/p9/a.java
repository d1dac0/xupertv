package p9;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.mobile.bean.UpdateBean;
import com.module.diagnostics.DiagnosticsLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dns;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Update client backed by the GitHub releases of the XuperTV repository.
 *
 * The legacy call sites pass the portal domain and a server version, but the
 * callback contract is the same: {@link r9.a#a(Object)} with an UpdateBean when
 * a newer release exists, {@link r9.a#b()} when there is none and
 * {@link r9.a#onError(Throwable)} on failure.
 *
 * EDITABLE class: compiled from source by the hybrid build.
 */
public class a {
   private static final String RELEASES_API = "https://api.github.com/repos/d1dac0/xupertv/releases/latest";
   private static final long CHECK_INTERVAL_MS = 5L * 60L * 1000L;
   private static final OkHttpClient CLIENT = new OkHttpClient();
   private static final Handler MAIN = new Handler(Looper.getMainLooper());
   private static long sLastCheckMs;
   private static UpdateBean sLastResult;

   private final Context mContext;

   public a(Context context, Dns dns, Interceptor interceptor) {
      this.mContext = context != null ? context.getApplicationContext() : null;
   }

   public void f(String str, String str2, final r9.a callback) {
      if (callback == null) {
         return;
      }
      synchronized (a.class) {
         if (System.currentTimeMillis() - sLastCheckMs < CHECK_INTERVAL_MS) {
            deliver(callback, sLastResult);
            return;
         }
      }

      Request request = new Request.Builder()
              .url(RELEASES_API)
              .header("Accept", "application/vnd.github+json")
              .header("User-Agent", "XuperTV-Update")
              .build();
      CLIENT.newCall(request).enqueue(new Callback() {
         @Override
         public void onFailure(Call call, IOException e) {
            postError(callback, e);
         }

         @Override
         public void onResponse(Call call, Response response) {
            UpdateBean bean = null;
            try (ResponseBody body = response.body()) {
               if (response.code() == 404) {
                  // No release published yet: not an error, just no update.
                  bean = null;
               } else if (!response.isSuccessful()) {
                  throw new IOException("GitHub releases HTTP " + response.code());
               } else if (body != null) {
                  bean = parse(body.string());
               }
            } catch (Throwable t) {
               postError(callback, t);
               return;
            }
            synchronized (a.class) {
               sLastCheckMs = System.currentTimeMillis();
               sLastResult = bean;
            }
            deliver(callback, bean);
         }
      });
   }

   public void d() {
   }

   private static void deliver(final r9.a callback, final UpdateBean bean) {
      MAIN.post(new Runnable() {
         @Override
         public void run() {
            if (bean != null) {
               callback.a(bean);
            } else {
               callback.b();
            }
         }
      });
   }

   private static void postError(final r9.a callback, final Throwable error) {
      MAIN.post(new Runnable() {
         @Override
         public void run() {
            callback.onError(error);
         }
      });
   }

   private UpdateBean parse(String json) throws Exception {
      JSONObject release = new JSONObject(json);
      String tag = release.optString("tag_name");
      String version = stripPrefix(tag);
      if (TextUtils.isEmpty(version) || !isNewer(version, installedVersion())) {
         return null;
      }
      String apkUrl = pickApk(release.optJSONArray("assets"));
      if (TextUtils.isEmpty(apkUrl)) {
         return null;
      }

      String changelog = release.optString("body");
      UpdateBean bean = new UpdateBean();
      bean.versionName = version;
      bean.versionCode = versionCode(version);
      bean.name = release.optString("name", tag);
      bean.note = changelog;
      bean.url = apkUrl;
      bean.spareUrl = apkUrl;
      bean.md5 = "";
      // Mark a release as mandatory with [FORCE] or FORCE_UPDATE in its notes.
      bean.forceUpdate = isForced(changelog) ? 1 : 0;
      bean.packageName = this.mContext != null ? this.mContext.getPackageName() : "com.lite.fczx";
      return bean;
   }

   private String installedVersion() {
      if (this.mContext == null) {
         return "";
      }
      try {
         PackageInfo info = this.mContext.getPackageManager()
                 .getPackageInfo(this.mContext.getPackageName(), 0);
         return info.versionName != null ? info.versionName : "";
      } catch (Exception e) {
         DiagnosticsLog.append("Update", "Could not read installed version: " + Log.getStackTraceString(e));
         return "";
      }
   }

   private static String pickApk(JSONArray assets) throws Exception {
      if (assets == null) {
         return null;
      }
      String abi = currentAbi();
      String bestUrl = null;
      int bestScore = -1;
      for (int i = 0; i < assets.length(); i++) {
         JSONObject asset = assets.optJSONObject(i);
         if (asset == null) {
            continue;
         }
         String name = asset.optString("name", "").toLowerCase(Locale.US);
         String url = asset.optString("browser_download_url", "");
         if (!name.endsWith(".apk") || TextUtils.isEmpty(url)) {
            continue;
         }
         int score = 0;
         if (name.contains("universal")) {
            score += 100;
         }
         if (!TextUtils.isEmpty(abi) && name.contains(abi)) {
            score += 50;
         }
         if (abi.startsWith("arm64") && name.contains("arm64")) {
            score += 50;
         }
         if (abi.startsWith("armeabi") && name.contains("armeabi")) {
            score += 50;
         }
         if (score > bestScore) {
            bestScore = score;
            bestUrl = url;
         }
      }
      return bestUrl;
   }

   private static String currentAbi() {
      String abi = "";
      if (Build.VERSION.SDK_INT >= 21) {
         if (Build.SUPPORTED_ABIS.length > 0) {
            abi = Build.SUPPORTED_ABIS[0];
         }
      } else {
         abi = Build.CPU_ABI;
      }
      return abi != null ? abi.toLowerCase(Locale.US) : "";
   }

   private static String stripPrefix(String version) {
      if (version == null) {
         return "";
      }
      String trimmed = version.trim();
      if (trimmed.startsWith("v") || trimmed.startsWith("V")) {
         return trimmed.substring(1);
      }
      return trimmed;
   }

   private static boolean isForced(String changelog) {
      if (changelog == null) {
         return false;
      }
      String upper = changelog.toUpperCase(Locale.US);
      return upper.contains("[FORCE]") || upper.contains("FORCE_UPDATE");
   }

   private static int versionCode(String version) {
      int[] parts = versionParts(version);
      int code = 0;
      for (int i = 0; i < 3; i++) {
         code = code * 100 + (i < parts.length ? Math.min(parts[i], 99) : 0);
      }
      return code;
   }

   private static boolean isNewer(String remote, String local) {
      int[] remoteParts = versionParts(remote);
      int[] localParts = versionParts(local);
      int count = Math.max(remoteParts.length, localParts.length);
      for (int i = 0; i < count; i++) {
         int r = i < remoteParts.length ? remoteParts[i] : 0;
         int l = i < localParts.length ? localParts[i] : 0;
         if (r != l) {
            return r > l;
         }
      }
      return false;
   }

   private static int[] versionParts(String version) {
      if (TextUtils.isEmpty(version)) {
         return new int[0];
      }
      String cleaned = stripPrefix(version);
      String[] tokens = cleaned.split("[^0-9]+");
      ArrayList<Integer> numbers = new ArrayList<Integer>();
      for (String token : tokens) {
         if (token.length() == 0) {
            continue;
         }
         try {
            numbers.add(Integer.valueOf(Integer.parseInt(token)));
         } catch (NumberFormatException e) {
            DiagnosticsLog.append("Update", "Unparseable version token '" + token + "' in '" + version + "': " + Log.getStackTraceString(e));
            numbers.add(Integer.valueOf(0));
         }
      }
      int[] result = new int[numbers.size()];
      for (int i = 0; i < result.length; i++) {
         result[i] = numbers.get(i).intValue();
      }
      return result;
   }
}
