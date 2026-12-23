package in.srkpayroll.app;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String HOME_URL = "https://srkpayroll.github.io/SRK-BOSS/";
    private static final String HOME_HOST = "srkpayroll.github.io";
    private static final int FILE_CHOOSER_REQUEST = 2401;

    private WebView webView;
    private ProgressBar progressBar;
    private ValueCallback<Uri[]> fileCallback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(6, 43, 66));
        getWindow().setNavigationBarColor(Color.rgb(6, 43, 66));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(246, 248, 250));

        progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setMax(100);
        progressBar.setIndeterminate(false);
        progressBar.setProgressTintList(android.content.res.ColorStateList.valueOf(Color.rgb(0, 159, 190)));
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(3)));
        root.addView(progressBar);

        webView = new WebView(this);
        webView.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        root.addView(webView);
        setContentView(root);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setUseWideViewPort(false);
        settings.setLoadWithOverviewMode(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportMultipleWindows(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(webView, true);

        webView.addJavascriptInterface(new DownloadBridge(), "SRKNative");
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return handleUrl(request.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return handleUrl(Uri.parse(url));
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                injectBlobDownloadSupport(view);
                progressBar.setVisibility(View.GONE);
                CookieManager.getInstance().flush();
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                progressBar.setProgress(newProgress);
                progressBar.setVisibility(newProgress >= 100 ? View.GONE : View.VISIBLE);
            }

            @Override
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> callback,
                                             FileChooserParams params) {
                if (fileCallback != null) fileCallback.onReceiveValue(null);
                fileCallback = callback;
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("*/*");
                intent.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{
                        "application/vnd.ms-excel",
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                        "text/csv", "application/octet-stream", "*/*"
                });
                try {
                    startActivityForResult(intent, FILE_CHOOSER_REQUEST);
                } catch (ActivityNotFoundException ex) {
                    fileCallback = null;
                    callback.onReceiveValue(null);
                    Toast.makeText(MainActivity.this, "File picker not available", Toast.LENGTH_LONG).show();
                }
                return true;
            }
        });

        webView.setDownloadListener(new DownloadListener() {
            @Override
            public void onDownloadStart(String url, String userAgent, String contentDisposition,
                                        String mimeType, long contentLength) {
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
                    String cookie = CookieManager.getInstance().getCookie(url);
                    if (cookie != null) request.addRequestHeader("Cookie", cookie);
                    request.addRequestHeader("User-Agent", userAgent);
                    request.setMimeType(mimeType);
                    request.setTitle(URLUtil.guessFileName(url, contentDisposition, mimeType));
                    request.setDescription("Downloading SRK Payroll report");
                    request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS,
                            URLUtil.guessFileName(url, contentDisposition, mimeType));
                    DownloadManager manager = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
                    manager.enqueue(request);
                    Toast.makeText(MainActivity.this, "Download started", Toast.LENGTH_SHORT).show();
                } catch (Exception ex) {
                    Toast.makeText(MainActivity.this, "Download could not start", Toast.LENGTH_LONG).show();
                }
            }
        });

        if (savedInstanceState == null) {
            webView.loadUrl(HOME_URL);
        } else {
            webView.restoreState(savedInstanceState);
        }
    }
package in.srkpayroll.app;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String HOME_URL =
            "https://srkpayroll.github.io/SRK-BOSS/";

    private static final String HOME_HOST = "srkpayroll.github.io";
    private static final int FILE_CHOOSER_REQUEST = 2401;

    private WebView webView;
    private ProgressBar progressBar;
    private ValueCallback<Uri[]> fileCallback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Force Landscape
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);

        // Full Screen
        applyFullScreen();

        getWindow().setStatusBarColor(Color.rgb(6, 43, 66));
        getWindow().setNavigationBarColor(Color.rgb(6, 43, 66));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(246, 248, 250));

        progressBar = new ProgressBar(
                this, null,
                android.R.attr.progressBarStyleHorizontal
        );

        progressBar.setMax(100);
        progressBar.setIndeterminate(false);
        progressBar.setProgressTintList(
                android.content.res.ColorStateList.valueOf(
                        Color.rgb(0, 159, 190)
                )
        );

        progressBar.setLayoutParams(
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        dp(3)
                )
        );

        root.addView(progressBar);

        webView = new WebView(this);

        webView.setLayoutParams(
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        0,
                        1f
                )
        );

        root.addView(webView);
        setContentView(root);

        // WebView Settings
        WebSettings settings = webView.getSettings();

        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);

        // Initial Page Fit
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);

        // User Pinch Zoom
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);

        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportMultipleWindows(false);

        settings.setMixedContentMode(
                WebSettings.MIXED_CONTENT_NEVER_ALLOW
        );

        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        // Cookies
        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(webView, true);

        // Download Bridge
        webView.addJavascriptInterface(
                new DownloadBridge(),
                "SRKNative"
        );

        // WebView Client
        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(
                    WebView view,
                    WebResourceRequest request
            ) {
                return handleUrl(request.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(
                    WebView view,
                    String url
            ) {
                return handleUrl(Uri.parse(url));
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);

                injectBlobDownloadSupport(view);

                progressBar.setVisibility(View.GONE);

                CookieManager.getInstance().flush();
            }
        });

        // Web Chrome Client
        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(
                    WebView view,
                    int newProgress
            ) {
                progressBar.setProgress(newProgress);

                progressBar.setVisibility(
                        newProgress >= 100
                                ? View.GONE
                                : View.VISIBLE
                );
            }

            @Override
            public boolean onShowFileChooser(
                    WebView view,
                    ValueCallback<Uri[]> callback,
                    FileChooserParams params
            ) {

                if (fileCallback != null) {
                    fileCallback.onReceiveValue(null);
                }

                fileCallback = callback;

                Intent intent = new Intent(
                        Intent.ACTION_OPEN_DOCUMENT
                );

                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("*/*");

                intent.putExtra(
                        Intent.EXTRA_MIME_TYPES,
                        new String[]{
                                "application/vnd.ms-excel",
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                                "text/csv",
                                "application/octet-stream",
                                "*/*"
                        }
                );

                try {
                    startActivityForResult(
                            intent,
                            FILE_CHOOSER_REQUEST
                    );

                } catch (ActivityNotFoundException ex) {

                    fileCallback = null;
                    callback.onReceiveValue(null);

                    Toast.makeText(
                            MainActivity.this,
                            "File picker not available",
                            Toast.LENGTH_LONG
                    ).show();
                }

                return true;
            }
        });

        // Normal File Download
        webView.setDownloadListener(
                new DownloadListener() {

            @Override
            public void onDownloadStart(
                    String url,
                    String userAgent,
                    String contentDisposition,
                    String mimeType,
                    long contentLength
            ) {

                try {
                    DownloadManager.Request request =
                            new DownloadManager.Request(Uri.parse(url));

                    String cookie =
                            CookieManager.getInstance().getCookie(url);

                    if (cookie != null) {
                        request.addRequestHeader("Cookie", cookie);
                    }

                    request.addRequestHeader(
                            "User-Agent",
                            userAgent
                    );

                    request.setMimeType(mimeType);

                    request.setTitle(
                            URLUtil.guessFileName(
                                    url,
                                    contentDisposition,
                                    mimeType
                            )
                    );

                    request.setDescription(
                            "Downloading SRK Payroll report"
                    );

                    request.setNotificationVisibility(
                            DownloadManager.Request
                                    .VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                    );

                    request.setDestinationInExternalPublicDir(
                            Environment.DIRECTORY_DOWNLOADS,
                            URLUtil.guessFileName(
                                    url,
                                    contentDisposition,
                                    mimeType
                            )
                    );

                    DownloadManager manager =
                            (DownloadManager) getSystemService(
                                    DOWNLOAD_SERVICE
                            );

                    manager.enqueue(request);

                    Toast.makeText(
                            MainActivity.this,
                            "Download started",
                            Toast.LENGTH_SHORT
                    ).show();

                } catch (Exception ex) {

                    Toast.makeText(
                            MainActivity.this,
                            "Download could not start",
                            Toast.LENGTH_LONG
                    ).show();
                }
            }
        });

        // Load or Restore WebView
        if (savedInstanceState == null) {
            webView.loadUrl(HOME_URL);
        } else {
            webView.restoreState(savedInstanceState);
        }
    }

    // Full Screen Helper
    private void applyFullScreen() {

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );
    }

    // Keep Full Screen after returning to app
    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);

        if (hasFocus) {
            applyFullScreen();
        }
    }

    private boolean handleUrl(Uri uri) {

        if (uri == null) return false;

        String scheme = uri.getScheme() == null
                ? "" : uri.getScheme();

        String host = uri.getHost() == null
                ? "" : uri.getHost();

        if (("https".equalsIgnoreCase(scheme)
                || "http".equalsIgnoreCase(scheme))
                && HOME_HOST.equalsIgnoreCase(host)) {

            return false;
        }

        try {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    uri
            );

            startActivity(intent);

        } catch (Exception ignored) {

            Toast.makeText(
                    this,
                    "This link cannot be opened",
                    Toast.LENGTH_SHORT
            ).show();
        }

        return true;
    }

    // Blob Download Support
    private void injectBlobDownloadSupport(WebView view) {

        String script =
                "(function(){if(window.__srkBlobHook)return;"
                + "window.__srkBlobHook=true;"
                + "function save(a){try{var u=a.href||'';"
                + "if(!u.startsWith('blob:'))return false;"
                + "fetch(u).then(function(r){return r.blob()})"
                + ".then(function(b){var fr=new FileReader();"
                + "fr.onload=function(){var s=String(fr.result)"
                + ".split(',')[1]||'';"
                + "SRKNative.saveBase64(s,b.type||"
                + "'application/octet-stream',a.download||'SRK-Report');};"
                + "fr.readAsDataURL(b);}).catch(function(){});"
                + "return true;}catch(e){return false;}}"
                + "document.addEventListener('click',function(e){"
                + "var a=e.target&&e.target.closest?"
                + "e.target.closest('a[download]'):null;"
                + "if(a&&save(a)){e.preventDefault();"
                + "e.stopImmediatePropagation();}},true);"
                + "var old=HTMLAnchorElement.prototype.click;"
                + "HTMLAnchorElement.prototype.click=function(){"
                + "if(save(this))return;"
                + "return old.apply(this,arguments);};})();";

        view.evaluateJavascript(script, null);
    }

    private int dp(int value) {

        return (int) (
                value * getResources()
                        .getDisplayMetrics().density + 0.5f
        );
    }

    // File Picker Result
    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {

        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );

        if (requestCode == FILE_CHOOSER_REQUEST
                && fileCallback != null) {

            Uri[] results = null;

            if (resultCode == RESULT_OK
                    && data != null
                    && data.getData() != null) {

                results = new Uri[]{data.getData()};
            }

            fileCallback.onReceiveValue(results);
            fileCallback = null;
        }
    }

    // Save WebView State
    @Override
    protected void onSaveInstanceState(Bundle outState) {

        if (webView != null) {
            webView.saveState(outState);
        }

        super.onSaveInstanceState(outState);
    }

    // Back Button
    @Override
    public void onBackPressed() {

        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    // Destroy WebView
    @Override
    protected void onDestroy() {

        if (fileCallback != null) {
            fileCallback.onReceiveValue(null);
            fileCallback = null;
        }

        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
            webView = null;
        }

        super.onDestroy();
    }

    // Native Download Bridge
    private class DownloadBridge {

        @JavascriptInterface
        public void saveBase64(
                String base64,
                String mimeType,
                String fileName
        ) {

            runOnUiThread(() -> {

                try {

                    byte[] bytes = android.util.Base64.decode(
                            base64,
                            android.util.Base64.DEFAULT
                    );

                    String safeName =
                            (fileName == null || fileName.trim().isEmpty())
                                    ? "SRK-Report"
                                    : fileName;
package in.srkpayroll.app;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String HOME_URL =
            "https://srkpayroll.github.io/SRK-BOSS/";

    private static final String HOME_HOST =
            "srkpayroll.github.io";

    private static final int FILE_CHOOSER_REQUEST = 2401;

    private WebView webView;
    private ProgressBar progressBar;
    private ValueCallback<Uri[]> fileCallback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        applyFullScreen();

        getWindow().setStatusBarColor(Color.rgb(6, 43, 66));
        getWindow().setNavigationBarColor(Color.rgb(6, 43, 66));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(246, 248, 250));

        progressBar = new ProgressBar(
                this, null,
                android.R.attr.progressBarStyleHorizontal
        );

        progressBar.setMax(100);
        progressBar.setIndeterminate(false);

        progressBar.setProgressTintList(
                android.content.res.ColorStateList.valueOf(
                        Color.rgb(0, 159, 190)
                )
        );

        progressBar.setLayoutParams(
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        dp(3)
                )
        );

        root.addView(progressBar);

        webView = new WebView(this);

        webView.setLayoutParams(
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        0,
                        1f
                )
        );

        root.addView(webView);
        setContentView(root);

        WebSettings settings = webView.getSettings();

        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);

        // Initial page fit
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);

        // Manual zoom enabled
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);

        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportMultipleWindows(false);

        settings.setMixedContentMode(
                WebSettings.MIXED_CONTENT_NEVER_ALLOW
        );

        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(webView, true);

        webView.addJavascriptInterface(
                new DownloadBridge(),
                "SRKNative"
        );

        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(
                    WebView view,
                    WebResourceRequest request
            ) {
                return handleUrl(request.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(
                    WebView view,
                    String url
            ) {
                return handleUrl(Uri.parse(url));
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);

                injectBlobDownloadSupport(view);

                progressBar.setVisibility(View.GONE);

                CookieManager.getInstance().flush();
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(
                    WebView view,
                    int newProgress
            ) {
                progressBar.setProgress(newProgress);

                progressBar.setVisibility(
                        newProgress >= 100
                                ? View.GONE
                                : View.VISIBLE
                );
            }

            @Override
            public boolean onShowFileChooser(
                    WebView view,
                    ValueCallback<Uri[]> callback,
                    FileChooserParams params
            ) {
                if (fileCallback != null) {
                    fileCallback.onReceiveValue(null);
                }

                fileCallback = callback;

                Intent intent = new Intent(
                        Intent.ACTION_OPEN_DOCUMENT
                );

                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("*/*");

                intent.putExtra(
                        Intent.EXTRA_MIME_TYPES,
                        new String[]{
                                "application/vnd.ms-excel",
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                                "text/csv",
                                "application/octet-stream",
                                "*/*"
                        }
                );

                try {
                    startActivityForResult(
                            intent,
                            FILE_CHOOSER_REQUEST
                    );

                } catch (ActivityNotFoundException ex) {

                    fileCallback = null;
                    callback.onReceiveValue(null);

                    Toast.makeText(
                            MainActivity.this,
                            "File picker not available",
                            Toast.LENGTH_LONG
                    ).show();
                }

                return true;
            }
        });

        webView.setDownloadListener(
                new DownloadListener() {

            @Override
            public void onDownloadStart(
                    String url,
                    String userAgent,
                    String contentDisposition,
                    String mimeType,
                    long contentLength
            ) {
                try {
                    DownloadManager.Request request =
                            new DownloadManager.Request(
                                    Uri.parse(url)
                            );

                    String cookie =
                            CookieManager.getInstance().getCookie(url);

                    if (cookie != null) {
                        request.addRequestHeader("Cookie", cookie);
                    }

                    request.addRequestHeader(
                            "User-Agent",
                            userAgent
                    );

                    request.setMimeType(mimeType);

                    String fileName = URLUtil.guessFileName(
                            url,
                            contentDisposition,
                            mimeType
                    );

                    request.setTitle(fileName);

                    request.setDescription(
                            "Downloading SRK Payroll report"
                    );

                    request.setNotificationVisibility(
                            DownloadManager.Request
                                    .VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                    );

                    request.setDestinationInExternalPublicDir(
                            Environment.DIRECTORY_DOWNLOADS,
                            fileName
                    );

                    DownloadManager manager =
                            (DownloadManager) getSystemService(
                                    DOWNLOAD_SERVICE
                            );

                    manager.enqueue(request);

                    Toast.makeText(
                            MainActivity.this,
                            "Download started",
                            Toast.LENGTH_SHORT
                    ).show();

                } catch (Exception ex) {

                    Toast.makeText(
                            MainActivity.this,
                            "Download could not start",
                            Toast.LENGTH_LONG
                    ).show();
                }
            }
        });

        if (savedInstanceState == null) {
            webView.loadUrl(HOME_URL);
        } else {
            webView.restoreState(savedInstanceState);
        }
    }

    // Full screen immersive mode
    private void applyFullScreen() {

        getWindow().addFlags(
                WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
        );

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        );
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);

        if (hasFocus) {
            applyFullScreen();
        }
    }

    private boolean handleUrl(Uri uri) {

        if (uri == null) return false;

        String scheme = uri.getScheme() == null
                ? "" : uri.getScheme();

        String host = uri.getHost() == null
                ? "" : uri.getHost();

        if (("https".equalsIgnoreCase(scheme)
                || "http".equalsIgnoreCase(scheme))
                && HOME_HOST.equalsIgnoreCase(host)) {

            return false;
        }

        try {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    uri
            );

            startActivity(intent);

        } catch (Exception ignored) {

            Toast.makeText(
                    this,
                    "This link cannot be opened",
                    Toast.LENGTH_SHORT
            ).show();
        }

        return true;
    }

    private void injectBlobDownloadSupport(WebView view) {

        String script =
                "(function(){if(window.__srkBlobHook)return;"
                + "window.__srkBlobHook=true;"
                + "function save(a){try{var u=a.href||'';"
                + "if(!u.startsWith('blob:'))return false;"
                + "fetch(u).then(function(r){return r.blob()})"
                + ".then(function(b){var fr=new FileReader();"
                + "fr.onload=function(){var s=String(fr.result)"
                + ".split(',')[1]||'';"
                + "SRKNative.saveBase64(s,b.type||"
                + "'application/octet-stream',a.download||"
                + "'SRK-Report');};"
                + "fr.readAsDataURL(b);}).catch(function(){});"
                + "return true;}catch(e){return false;}}"
                + "document.addEventListener('click',function(e){"
                + "var a=e.target&&e.target.closest?"
                + "e.target.closest('a[download]'):null;"
                + "if(a&&save(a)){e.preventDefault();"
                + "e.stopImmediatePropagation();}},true);"
                + "var old=HTMLAnchorElement.prototype.click;"
                + "HTMLAnchorElement.prototype.click=function(){"
                + "if(save(this))return;"
                + "return old.apply(this,arguments);};})();";

        view.evaluateJavascript(script, null);
    }

    private int dp(int value) {

        return (int) (
                value * getResources()
                        .getDisplayMetrics().density + 0.5f
        );
    }

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == FILE_CHOOSER_REQUEST
                && fileCallback != null) {

            Uri[] results = null;

            if (resultCode == RESULT_OK
                    && data != null
                    && data.getData() != null) {

                results = new Uri[]{data.getData()};
            }

            fileCallback.onReceiveValue(results);
            fileCallback = null;
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        if (webView != null) {
            webView.saveState(outState);
        }

        super.onSaveInstanceState(outState);
    }

    @Override
    public void onBackPressed() {

        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {

        if (fileCallback != null) {
            fileCallback.onReceiveValue(null);
        }

        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
            webView = null;
        }

        super.onDestroy();
    }

    private class DownloadBridge {

        @JavascriptInterface
        public void saveBase64(
                String base64,
                String mimeType,
                String fileName
        ) {
            runOnUiThread(() -> {

                try {
                    byte[] bytes = android.util.Base64.decode(
                            base64,
                            android.util.Base64.DEFAULT
                    );

                    String safeName =
                            (fileName == null
                                    || fileName.trim().isEmpty())
                                    ? "SRK-Report"
                                    : fileName;

                    if (android.os.Build.VERSION.SDK_INT >= 29) {

                        android.content.ContentValues values =
                                new android.content.ContentValues();

                        values.put(
                                android.provider.MediaStore.Downloads.DISPLAY_NAME,
                                safeName
                        );

                        values.put(
                                android.provider.MediaStore.Downloads.MIME_TYPE,
                                mimeType == null
                                        ? "application/octet-stream"
                                        : mimeType
                        );

                        values.put(
                                android.provider.MediaStore.Downloads.IS_PENDING,
                                1
                        );

                        Uri collection =
                                android.provider.MediaStore.Downloads
                                        .getContentUri(
                                                android.provider.MediaStore
                                                        .VOLUME_EXTERNAL_PRIMARY
                                        );

                        Uri item = getContentResolver().insert(
                                collection,
                                values
                        );

                        if (item == null) {
                            throw new IllegalStateException(
                                    "Could not create download"
                            );
                        }

                        try (
                                java.io.OutputStream out =
                                        getContentResolver()
                                                .openOutputStream(item)
                        ) {
                            if (out == null) {
                                throw new IllegalStateException(
                                        "Could not open download"
                                );
                            }

                            out.write(bytes);
                        }

                        values.clear();

                        values.put(
                                android.provider.MediaStore.Downloads.IS_PENDING,
                                0
                        );

                        getContentResolver().update(
                                item,
                                values,
                                null,
                                null
                        );

                    } else {

                        java.io.File dir =
                                getExternalFilesDir(
                                        Environment.DIRECTORY_DOWNLOADS
                                );

                        if (dir == null) {
                            throw new IllegalStateException(
                                    "Download folder unavailable"
                            );
                        }

                        try (
                                java.io.FileOutputStream out =
                                        new java.io.FileOutputStream(
                                                new java.io.File(
                                                        dir,
                                                        safeName
                                                )
                                        )
                        ) {
                            out.write(bytes);
                        }
                    }

                    Toast.makeText(
                            MainActivity.this,
                            "Report saved in Downloads",
                            Toast.LENGTH_LONG
                    ).show();

                } catch (Exception ex) {

                    Toast.makeText(
                            MainActivity.this,
                            "Could not save report",
                            Toast.LENGTH_LONG
                    ).show();
                }
            });
        }
    }
}
