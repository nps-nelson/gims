package com.nps.gims;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

public class MainActivity extends Activity {
    private WebView webView;
    private static final String APP_URL = "file:///android_asset/www/index.html";
    private static final int BG_COLOR = Color.parseColor("#101012");
    private static final int REQ_NOTIFICATIONS = 101;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        if (window != null) {
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(BG_COLOR);
            window.setNavigationBarColor(BG_COLOR);
        }

        if (Build.VERSION.SDK_INT >= 33) {
            if (checkSelfPermission("android.permission.POST_NOTIFICATIONS") != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, REQ_NOTIFICATIONS);
            }
        }

        webView = new WebView(this);
        webView.setBackgroundColor(BG_COLOR);
        setContentView(webView);

        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true);
        s.setAllowFileAccessFromFileURLs(true);
        s.setAllowUniversalAccessFromFileURLs(true);
        s.setUseWideViewPort(true);
        s.setLoadWithOverviewMode(true);
        s.setBuiltInZoomControls(false);
        s.setSupportZoom(false);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        s.setMediaPlaybackRequiresUserGesture(false);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            s.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        }

        webView.addJavascriptInterface(new AndroidBridge(), "AndroidBridge");

        MusicNotificationService.setActionListener(action -> runOnUiThread(() -> {
            if (webView != null) {
                String safeAction = action.replace("'", "");
                webView.evaluateJavascript(
                    "window.GimsNativeControl && window.GimsNativeControl('" + safeAction + "');",
                    null
                );
            }
        }));

        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                Uri uri = r.getUrl();
                if (uri == null) return false;
                String url = uri.toString();
                if (url.startsWith("file://")) return false;
                if (url.startsWith("mailto:")) {
                    handleMailto(uri);
                    return true;
                }
                if (url.startsWith("http://") || url.startsWith("https://")) {
                    openExternalUrl(url);
                    return true;
                }
                return true;
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                if (request.isForMainFrame()) {
                    view.loadUrl(APP_URL);
                }
            }
        });

        if (savedInstanceState != null) {
            webView.restoreState(savedInstanceState);
        } else {
            webView.loadUrl(APP_URL);
        }
    }

    private void handleMailto(Uri uri) {
        try {
            String schemeSpecific = uri.getSchemeSpecificPart();
            String to = schemeSpecific;
            int qIndex = schemeSpecific.indexOf('?');
            if (qIndex != -1) {
                to = schemeSpecific.substring(0, qIndex);
            }
            String subject = uri.getQueryParameter("subject");
            String body = uri.getQueryParameter("body");
            openEmailApp(to, subject != null ? subject : "", body != null ? body : "");
        } catch (Exception e) {
            showToast("Aucune application e-mail disponible");
        }
    }

    private void openEmailApp(String to, String subject, String body) {
        try {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:"));
            if (to != null && !to.isEmpty()) {
                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{to});
            }
            intent.putExtra(Intent.EXTRA_SUBJECT, subject != null ? subject : "");
            intent.putExtra(Intent.EXTRA_TEXT, body != null ? body : "");
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(Intent.createChooser(intent, "Envoyer un e-mail"));
        } catch (Exception e) {
            showToast("Aucune application e-mail disponible");
        }
    }

    private void openExternalUrl(String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        } catch (Exception e) {
            showToast("Impossible d'ouvrir le lien");
        }
    }

    private void shareText(String title, String text, String url) {
        try {
            String combined = (text != null && !text.isEmpty() ? text + "\n" : "") + (url != null ? url : "");
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_SUBJECT, title != null ? title : "MAITRE GIMS");
            intent.putExtra(Intent.EXTRA_TEXT, combined.trim());
            startActivity(Intent.createChooser(intent, "Partager"));
        } catch (Exception e) {
            showToast("Impossible de partager");
        }
    }

    private void showToast(String message) {
        runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show());
    }

    public class AndroidBridge {
        @JavascriptInterface
        public void updateNotification(String title, String artist, boolean isPlaying) {
            Intent serviceIntent = new Intent(MainActivity.this, MusicNotificationService.class);
            serviceIntent.setAction(MusicNotificationService.ACTION_UPDATE);
            serviceIntent.putExtra(MusicNotificationService.EXTRA_TITLE, title);
            serviceIntent.putExtra(MusicNotificationService.EXTRA_ARTIST, artist);
            serviceIntent.putExtra(MusicNotificationService.EXTRA_IS_PLAYING, isPlaying);
            try {
                if (isPlaying && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    startForegroundService(serviceIntent);
                } else {
                    startService(serviceIntent);
                }
            } catch (Exception ignored) {
                try {
                    startService(serviceIntent);
                } catch (Exception ignored2) {}
            }
        }

        @JavascriptInterface
        public void hideNotification() {
            try {
                stopService(new Intent(MainActivity.this, MusicNotificationService.class));
            } catch (Exception ignored) {}
        }

        @JavascriptInterface
        public void sendEmail(String to, String subject, String body) {
            runOnUiThread(() -> openEmailApp(to, subject, body));
        }

        @JavascriptInterface
        public void share(String title, String text, String url) {
            runOnUiThread(() -> shareText(title, text, url));
        }

        @JavascriptInterface
        public void openUrl(String url) {
            runOnUiThread(() -> openExternalUrl(url));
        }

        @JavascriptInterface
        public String getVersionName() {
            try {
                return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            } catch (Exception e) {
                return "1.2.0";
            }
        }

        @JavascriptInterface
        public String getPackageNameJs() {
            return getPackageName();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (webView != null) {
            webView.saveState(outState);
        }
    }

    @Override
    protected void onDestroy() {
        MusicNotificationService.setActionListener(null);
        try {
            stopService(new Intent(this, MusicNotificationService.class));
        } catch (Exception ignored) {}
        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {
        if (webView != null) {
            webView.evaluateJavascript("window.GimsHandleBack ? window.GimsHandleBack() : false;", result -> {
                if ("true".equals(result)) {
                    return;
                }
                runOnUiThread(this::showExitDialog);
            });
            return;
        }
        showExitDialog();
    }

    private void showExitDialog() {
        String appName = getString(R.string.app_name);
        new AlertDialog.Builder(this)
            .setTitle(appName)
            .setMessage("Voulez-vous quitter " + appName + " ?")
            .setPositiveButton("Oui", (d, w) -> MainActivity.super.onBackPressed())
            .setNegativeButton("Non", null)
            .show();
    }
}
