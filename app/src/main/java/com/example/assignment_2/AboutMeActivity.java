package com.example.assignment_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class AboutMeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Make sure this matches your layout file name
        setContentView(R.layout.activity_about_me);

        // This adds the title to the top bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("About Me");
        }
    }

    // This makes the menu actually show up on this page
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_home) {
            // Go back to the main home screen
            Intent intent = new Intent(AboutMeActivity.this, MainActivity.class);
            startActivity(intent);
            return true;
        }else if (id == R.id.menu_hobbies) {
            Intent intent = new Intent(AboutMeActivity.this, HobbiesActivity.class);
            startActivity(intent);
            return true;
        }else if (id == R.id.menu_skills) {
        Intent intent = new Intent(AboutMeActivity.this, SkillsActivity.class);
        startActivity(intent);
        return true;
    } else if (id == R.id.menu_resume) {
        Intent intent = new Intent(AboutMeActivity.this, ResumeActivity.class);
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


    // If you are already on the About Me page, you don't need to do
        // anything when R.id.menu_about is clicked.

        return super.onOptionsItemSelected(item);
    }
}