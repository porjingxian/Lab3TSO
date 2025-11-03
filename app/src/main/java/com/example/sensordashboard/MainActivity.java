package com.example.sensordashboard;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
public class MainActivity extends AppCompatActivity {
    private WebView dashboardWebView;
    private ProgressBar progressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dashboardWebView = findViewById(R.id.dashboardWebView);
        progressBar = findViewById(R.id.progressBar);
        // Configure WebView settings
        WebSettings webSettings = dashboardWebView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setUseWideViewPort(true);
        webSettings.setSupportZoom(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setDisplayZoomControls(false);
        // Hide progress bar when page loads
        dashboardWebView.setWebViewClient(new WebViewClient() {
          @Override
          public void onPageFinished(WebView view, String
                  url) {
              progressBar.setVisibility(View.GONE);
              super.onPageFinished(view, url);
          }
        });
        // Replace with your actual Looker Studio dashboard embed URL
        String dashboardUrl = "https://lookerstudio.google.com/embed/reporting/08870358-cffb-4806-9057-07a5f0928dc2/page/8zVdF";
        dashboardWebView.loadUrl(dashboardUrl);
    }
    @Override
    public void onBackPressed() {
        if (dashboardWebView.canGoBack()) {
            dashboardWebView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}