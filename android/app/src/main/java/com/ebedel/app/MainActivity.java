package com.ebedel.app;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.activity.ComponentActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends ComponentActivity {
    private static final int CALL_PERMISSION_REQUEST = 4102;
    private WebView webView;
    private Uri pendingUssdUri;

    private static final String WEBSITE = "https://ebedel-api.cabdihakiimjaamac112.workers.dev/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setSupportZoom(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                if ("tel".equalsIgnoreCase(uri.getScheme())) {
                    launchUssd(uri);
                    return true;
                }
                return false;
            }

            @SuppressWarnings("deprecation")
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Uri uri = Uri.parse(url);
                if ("tel".equalsIgnoreCase(uri.getScheme())) {
                    launchUssd(uri);
                    return true;
                }
                return false;
            }
        });

        webView.loadUrl(WEBSITE);
    }

    private void launchUssd(Uri uri) {
        String raw = uri.getSchemeSpecificPart();
        if (raw == null || !raw.matches("[*#0-9%]+")) {
            Toast.makeText(this, "USSD code-ka sax ma aha.", Toast.LENGTH_LONG).show();
            return;
        }
        pendingUssdUri = uri;
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CALL_PHONE},
                    CALL_PERMISSION_REQUEST);
            return;
        }
        placeUssdCall(uri);
    }

    private void placeUssdCall(Uri uri) {
        try {
            Intent intent = new Intent(Intent.ACTION_CALL, uri);
            startActivity(intent);
        } catch (SecurityException | android.content.ActivityNotFoundException error) {
            Toast.makeText(this,
                    "USSD si toos ah looma furi karin. Hubi oggolaanshaha telefoonka iyo SIM-ka.",
                    Toast.LENGTH_LONG).show();
            try {
                startActivity(new Intent(Intent.ACTION_DIAL, uri));
            } catch (Exception ignored) {
                // No compatible dialer is available.
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CALL_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED
                    && pendingUssdUri != null) {
                placeUssdCall(pendingUssdUri);
            } else {
                Toast.makeText(this,
                        "Oggolaanshaha wicitaanka lama siin. USSD-ga waxa lagu furi karaa Dialer-ka.",
                        Toast.LENGTH_LONG).show();
                if (pendingUssdUri != null) {
                    try {
                        startActivity(new Intent(Intent.ACTION_DIAL, pendingUssdUri));
                    } catch (Exception ignored) {
                        // No compatible dialer is available.
                    }
                }
            }
            pendingUssdUri = null;
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
