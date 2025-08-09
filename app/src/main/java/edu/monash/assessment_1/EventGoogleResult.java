package edu.monash.assessment_1;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EventGoogleResult extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_google_result);

        WebView webView = findViewById(R.id.webView);

        String newEventName = getIntent().getExtras().getString("newEventName");
        String googlePageURL = "https://www.google.com/search?q=" + newEventName;

        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(googlePageURL);
    }
}