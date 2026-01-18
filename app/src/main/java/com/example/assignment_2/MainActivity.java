package com.example.assignment_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.homepage);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        // Navigation Logic
        if (id == R.id.menu_home) {
            startActivity(new Intent(this, MainActivity.class));
        } else if (id == R.id.menu_about) {
            Intent intent = new Intent(MainActivity.this, AboutMeActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_hobbies) {
            Intent intent = new Intent(MainActivity.this, HobbiesActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_skills) {
            Intent intent = new Intent(MainActivity.this, SkillsActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_resume) {
            Intent intent = new Intent(MainActivity.this, ResumeActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_uitm) {
            Intent intent = new Intent(this, WebActivity.class);
            intent.putExtra("type", "url");
            intent.putExtra("url", "https://www.uitm.edu.my");
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_istudent) {
            Intent intent = new Intent(this, WebActivity.class);
            intent.putExtra("type", "url");
            intent.putExtra("url", "https://istudent.uitm.edu.my");
            startActivity(intent);
            return true;
        }

        Toast.makeText(this, item.getTitle() + " selected", Toast.LENGTH_SHORT).show();
        return super.onOptionsItemSelected(item);
    }

    // Helper to start a generic content activity (you'd need to create InfoActivity.java)
    private void goToContentActivity(String title, String content) {
        // You can create a simple Activity that displays these strings in TextViews
    }
}
