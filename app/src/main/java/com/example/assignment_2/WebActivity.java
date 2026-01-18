package com.example.assignment_2;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.WebView;
import android.os.Bundle;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

    public class WebActivity extends AppCompatActivity {
        WebView webView;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.resume_website);

            webView = findViewById(R.id.webView);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.setWebViewClient(new WebViewClient()); // Keeps navigation inside the app

            String type = getIntent().getStringExtra("type");

            if ("local".equals(type)) {
                setTitle("Resume");
                webView.loadUrl("file:///android_asset/resume.html");
            } else {
                String url = getIntent().getStringExtra("url");
                setTitle("Website");
                webView.loadUrl(url);
            }
        }

        // Requirement: "The user can go to the previous page"
        public void onBackPressedDispatcher() {
            if (webView.canGoBack()) {
                webView.goBack();
            } else {
                super.getOnBackPressedDispatcher();
            }
        }

        public boolean onCreateOptionsMenu(Menu menu) {
            // This adds items to the action bar if it is present.
            getMenuInflater().inflate(R.menu.main_menu, menu);
            return true;
        }

        @Override
        public boolean onOptionsItemSelected(@NonNull MenuItem item) {
            int id = item.getItemId();
            if (id == R.id.menu_home) {
                startActivity(new Intent(this, MainActivity.class));
                return true;
            } else if (id == R.id.menu_hobbies) {
                Intent intent = new Intent(WebActivity.this, HobbiesActivity.class);
                startActivity(intent);
                return true;
            } else if (id == R.id.menu_about) {
                Intent intent = new Intent(WebActivity.this, AboutMeActivity.class);
                startActivity(intent);
                return true;
            } else if (id == R.id.menu_skills) {
                Intent intent = new Intent(WebActivity.this, SkillsActivity.class);
                startActivity(intent);
                return true;
            } else if (id == R.id.menu_resume) {
                Intent intent = new Intent(WebActivity.this, ResumeActivity.class);
                startActivity(intent);
                return true;
            } else if (id == R.id.menu_uitm) {
                Intent intent = new Intent(this, WebActivity.class);
                intent.putExtra("type", "url");
                intent.putExtra("url", "https://www.uitm.edu.my");
                startActivity(intent);
            } else if (id == R.id.menu_istudent) {
                Intent intent = new Intent(this, WebActivity.class);
                intent.putExtra("type", "url");
                intent.putExtra("url", "https://istudent.uitm.edu.my");
                startActivity(intent);
            }

            Toast.makeText(this, item.getTitle() + " selected", Toast.LENGTH_SHORT).show();

            return super.onOptionsItemSelected(item);
        }
    }

