package com.nps.gims;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.webkit.*;
import android.widget.Toast;
import android.util.Base64;
import android.database.Cursor;
import android.provider.OpenableColumns;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.core.content.FileProvider;
import androidx.core.content.ContextCompat;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import android.os.Build;
import android.provider.Settings;
import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import java.util.HashSet;
import java.util.Set;
public class MainActivity extends Activity {
    private WebView webView;
    private ValueCallback<Uri[]> fileCallback;
    private boolean pageReady = false;
    private String pendingFileName;
    private String pendingFileMime;
    private String pendingFileBase64;
    private static final boolean IMMERSIVE_MODE = true;
    private Set<Long> pendingApkDownloadIds = new HashSet<Long>();
    private BroadcastReceiver downloadCompleteReceiver = new BroadcastReceiver() {
        @Override public void onReceive(Context ctx, Intent intent) {
            long id = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1);
            if (id == -1 || !pendingApkDownloadIds.remove(id)) return;
            try {
                DownloadManager dm = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);
                Uri fileUri = dm.getUriForDownloadedFile(id);
                if (fileUri == null) return;
                Intent install = new Intent(Intent.ACTION_VIEW);
                install.setDataAndType(fileUri, "application/vnd.android.package-archive");
                install.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                install.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(install);
            } catch (Exception e) {
                Toast.makeText(MainActivity.this, "APK telecharge. Ouvrez-le depuis vos telechargements pour installer.", Toast.LENGTH_LONG).show();
            }
        }
    };
    @SuppressLint({"SetJavaScriptEnabled","AddJavascriptInterface"})
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        webView = new WebView(this);
        setContentView(webView);
        webView.addJavascriptInterface(new AppBridge(this), "AppBridge");
        if (IMMERSIVE_MODE) { enableImmersiveMode(); }
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true); s.setAllowFileAccessFromFileURLs(true);
        s.setAllowUniversalAccessFromFileURLs(true);
        s.setUseWideViewPort(true); s.setLoadWithOverviewMode(true);
        s.setBuiltInZoomControls(false); s.setSupportZoom(false);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setUserAgentString("Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
        webView.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                String url = r.getUrl().toString();
                if (url.startsWith("file://")) return false;
                if (isDownloadUrl(url)) return false;
                return false;
            }
            @Override public void onPageFinished(WebView v, String u) {
                pageReady = true;
                dispatchPendingFile();
            }
        });
        webView.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView wv, ValueCallback<Uri[]> cb, FileChooserParams p) {
                if (fileCallback != null) fileCallback.onReceiveValue(null);
                fileCallback = cb;
                Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("*/*");
                startActivityForResult(Intent.createChooser(intent, "Choisir fichier"), 1);
                return true;
            }
        });
        webView.setDownloadListener(new DownloadListener() {
            @Override public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimeType, long contentLength) {
                try {
                    String fileName = URLUtil.guessFileName(url, contentDisposition, mimeType);
                    boolean isApk = fileName != null && fileName.toLowerCase().endsWith(".apk");
                    DownloadManager.Request req = new DownloadManager.Request(Uri.parse(url));
                    req.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                    req.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName);
                    req.setMimeType(mimeType != null ? mimeType : "application/vnd.android.package-archive");
                    DownloadManager dm = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);
                    long id = dm.enqueue(req);
                    if (isApk) { pendingApkDownloadIds.add(id); }
                    Toast.makeText(MainActivity.this, "Telechargement: " + fileName, Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Erreur: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });
        ContextCompat.registerReceiver(this, downloadCompleteReceiver, new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE), ContextCompat.RECEIVER_EXPORTED);
        webView.loadUrl("file:///android_asset/www/index.html");
        handleIncomingIntent(getIntent());
    }
    @Override protected void onActivityResult(int req, int res, Intent data) {
        if (fileCallback == null) return;
        Uri[] results = null;
        if (res == RESULT_OK && data != null) results = new Uri[]{data.getData()};
        fileCallback.onReceiveValue(results);
        fileCallback = null;
    }
    @Override protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIncomingIntent(intent);
    }
    private void handleIncomingIntent(Intent intent) {
        if (intent == null) return;
        String action = intent.getAction();
        Uri uri = null;
        if (Intent.ACTION_VIEW.equals(action)) uri = intent.getData();
        else if (Intent.ACTION_SEND.equals(action)) uri = intent.getParcelableExtra(Intent.EXTRA_STREAM);
        if (uri == null) return;
        final Uri fUri = uri;
        final String mime = intent.getType() != null ? intent.getType() : "application/octet-stream";
        new Thread(new Runnable() {
            @Override public void run() {
                try {
                    final String name = getDisplayNameForUri(fUri);
                    final String b64 = readUriAsBase64(fUri);
                    runOnUiThread(new Runnable() {
                        @Override public void run() {
                            pendingFileName = name;
                            pendingFileMime = mime;
                            pendingFileBase64 = b64;
                            if (pageReady) dispatchPendingFile();
                        }
                    });
                } catch (Exception e) {}
            }
        }).start();
    }
    private void dispatchPendingFile() {
        if (pendingFileBase64 == null) return;
        String script = "(function(){try{window.dispatchEvent(new CustomEvent('externalFileReceived',{detail:{name:'" + escapeJs(pendingFileName) + "',mime:'" + escapeJs(pendingFileMime) + "',base64:'" + pendingFileBase64 + "'}}));}catch(e){}})();";
        webView.evaluateJavascript(script, null);
        pendingFileBase64 = null;
    }
    private String escapeJs(String s) {
        if (s == null) return "";
        String r = s.replace("\\", "\\\\");
        r = r.replace("'", "\\'");
        r = r.replace("\n", " ").replace("\r", " ");
        return r;
    }
    private String getDisplayNameForUri(Uri uri) {
        String result = null;
        if ("content".equals(uri.getScheme())) {
            Cursor cursor = getContentResolver().query(uri, null, null, null, null);
            try {
                if (cursor != null && cursor.moveToFirst()) {
                    int idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                    if (idx >= 0) result = cursor.getString(idx);
                }
            } finally {
                if (cursor != null) cursor.close();
            }
        }
        if (result == null) result = uri.getLastPathSegment();
        return result != null ? result : "fichier";
    }
    private String readUriAsBase64(Uri uri) throws Exception {
        java.io.InputStream in = getContentResolver().openInputStream(uri);
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int n;
        while ((n = in.read(buffer)) != -1) out.write(buffer, 0, n);
        in.close();
        return Base64.encodeToString(out.toByteArray(), Base64.NO_WRAP);
    }
    private boolean isDownloadUrl(String url) {
        return url.endsWith(".apk")
            || url.contains("objects.githubusercontent.com")
            || url.contains("release-assets.githubusercontent.com")
            || url.contains("/releases/download/");
    }
    
@Override protected void onDestroy() {
        super.onDestroy();
        try { unregisterReceiver(downloadCompleteReceiver); } catch (Exception e) {}
    }
private void enableImmersiveMode() {
    View decor = getWindow().getDecorView();
    decor.setSystemUiVisibility(
        View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
        | View.SYSTEM_UI_FLAG_FULLSCREEN
        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
}
@Override public void onWindowFocusChanged(boolean hasFocus) {
    super.onWindowFocusChanged(hasFocus);
    if (hasFocus && IMMERSIVE_MODE) enableImmersiveMode();
}
private File getDeviceExportFolder() {
    String androidId = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
    String safeModel = Build.MODEL.replaceAll("[^A-Za-z0-9]", "");
    String shortId = androidId != null ? androidId.substring(0, Math.min(6, androidId.length())) : "unk";
    File dir = new File(getExternalFilesDir(null), "APK-Backup_" + safeModel + "_" + shortId);
    if (!dir.exists()) dir.mkdirs();
    return dir;
}
private File copyApkToCache(String pkgName) throws Exception {
    PackageManager pm = getPackageManager();
    ApplicationInfo appInfo = pm.getApplicationInfo(pkgName, 0);
    File src = new File(appInfo.sourceDir);
    File cacheDir = new File(getCacheDir(), "apk-share");
    if (!cacheDir.exists()) cacheDir.mkdirs();
    File dst = new File(cacheDir, pkgName + ".apk");
    FileInputStream in = new FileInputStream(src);
    FileOutputStream out = new FileOutputStream(dst);
    byte[] buf = new byte[8192];
    int n;
    while ((n = in.read(buf)) != -1) out.write(buf, 0, n);
    in.close(); out.close();
    return dst;
}
public class AppBridge {
    Context ctx;
    AppBridge(Context c) { ctx = c; }
    @JavascriptInterface
    public String listInstalledApps() {
        try {
            PackageManager pm = getPackageManager();
            List<ApplicationInfo> apps = pm.getInstalledApplications(PackageManager.GET_META_DATA);
            JSONArray arr = new JSONArray();
            for (ApplicationInfo appInfo : apps) {
                boolean isSystem = (appInfo.flags & ApplicationInfo.FLAG_SYSTEM) != 0;
                if (isSystem) continue;
                try {
                    PackageInfo pInfo = pm.getPackageInfo(appInfo.packageName, 0);
                    JSONObject o = new JSONObject();
                    o.put("name", pm.getApplicationLabel(appInfo).toString());
                    o.put("packageName", appInfo.packageName);
                    o.put("versionName", pInfo.versionName != null ? pInfo.versionName : "");
                    arr.put(o);
                } catch (Exception ignore) {}
            }
            return arr.toString();
        } catch (Exception e) {
            return "[]";
        }
    }
    @JavascriptInterface
    public void shareApk(final String pkgName) {
        runOnUiThread(new Runnable() {
            @Override public void run() {
                try {
                    File apk = copyApkToCache(pkgName);
                    Uri uri = FileProvider.getUriForFile(MainActivity.this, getPackageName() + ".fileprovider", apk);
                    Intent share = new Intent(Intent.ACTION_SEND);
                    share.setType("application/vnd.android.package-archive");
                    share.putExtra(Intent.EXTRA_STREAM, uri);
                    share.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivity(Intent.createChooser(share, "Partager cet APK"));
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Erreur partage: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });
    }
    @JavascriptInterface
    public void installApk(final String pkgName) {
        runOnUiThread(new Runnable() {
            @Override public void run() {
                try {
                    File apk = copyApkToCache(pkgName);
                    Uri uri = FileProvider.getUriForFile(MainActivity.this, getPackageName() + ".fileprovider", apk);
                    Intent install = new Intent(Intent.ACTION_VIEW);
                    install.setDataAndType(uri, "application/vnd.android.package-archive");
                    install.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    install.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(install);
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Erreur installation: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });
    }
    @JavascriptInterface
    public void saveApkToFolder(final String pkgName) {
        runOnUiThread(new Runnable() {
            @Override public void run() {
                try {
                    File apk = copyApkToCache(pkgName);
                    File dest = new File(getDeviceExportFolder(), pkgName + ".apk");
                    FileInputStream in = new FileInputStream(apk);
                    FileOutputStream out = new FileOutputStream(dest);
                    byte[] buf = new byte[8192];
                    int n;
                    while ((n = in.read(buf)) != -1) out.write(buf, 0, n);
                    in.close(); out.close();
                    Toast.makeText(MainActivity.this, "APK sauvegarde: " + dest.getName(), Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Erreur sauvegarde: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}

    @Override public void onBackPressed() {
        if (webView.canGoBack()) { webView.goBack(); return; }
        String appName = getString(R.string.app_name);
        new android.app.AlertDialog.Builder(this)
            .setTitle(appName)
            .setMessage("Voulez-vous quitter " + appName + " ?")
            .setPositiveButton("Oui", (d, w) -> MainActivity.super.onBackPressed())
            .setNegativeButton("Non", null)
            .show();
    }
}
