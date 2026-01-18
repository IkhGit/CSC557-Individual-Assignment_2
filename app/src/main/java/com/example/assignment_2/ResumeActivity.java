package com.example.assignment_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.WebView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class ResumeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.resume_website);
        WebView myWebView = findViewById(R.id.webView);
        myWebView.loadUrl("file:///android_asset/resume.html");
        myWebView.getSettings().setJavaScriptEnabled(true);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Resume");
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_home) {
            startActivity(new Intent(ResumeActivity.this, MainActivity.class));
            return true;
        }  else if (id == R.id.menu_hobbies) {
            Intent intent = new Intent(ResumeActivity.this, HobbiesActivity.class);
            startActivity(intent);
            return true;
        }else if (id == R.id.menu_about) {
            Intent intent = new Intent(ResumeActivity.this, AboutMeActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_skills) {
        Intent intent = new Intent(ResumeActivity.this, SkillsActivity.class);
        startActivity(intent);
        return true;
    } else if (id == R.id.menu_resume) {
        Intent intent = new Intent(ResumeActivity.this, ResumeActivity.class);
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
