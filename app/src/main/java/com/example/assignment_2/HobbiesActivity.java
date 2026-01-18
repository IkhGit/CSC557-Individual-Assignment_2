package com.example.assignment_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class HobbiesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hobbies);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Hobbies");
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
            startActivity(new Intent(this, MainActivity.class));
            return true;
        }  else if (id == R.id.menu_hobbies) {
            Intent intent = new Intent(HobbiesActivity.this, HobbiesActivity.class);
            startActivity(intent);
            return true;
        }else if (id == R.id.menu_about) {
            Intent intent = new Intent(HobbiesActivity.this, AboutMeActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_skills) {
        Intent intent = new Intent(HobbiesActivity.this, SkillsActivity.class);
        startActivity(intent);
        return true;
    } else if (id == R.id.menu_resume) {
        Intent intent = new Intent(HobbiesActivity.this, ResumeActivity.class);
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