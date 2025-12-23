package com.example.restoapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AdminHomePage extends AppCompatActivity {

    private static final String TAG = "AdminHomePage";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home_page);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation_admin);

        // Load default fragment on startup
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_admin, new OrdersPageAdmin())
                    .commit();
        }


        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            if (item.getItemId() == R.id.nav_order) {
                selectedFragment = new OrdersPageAdmin();
            } else if (item.getItemId() == R.id.nav_profile) {
                selectedFragment = new ProfilePageAdmin();
            }

            // Null check for Fragment
            if (selectedFragment != null && !isFinishing()) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container_admin, selectedFragment)
                        .addToBackStack(null)
                        .commitAllowingStateLoss(); // Ensures fragment transaction happens even during lifecycle changes
            }


            return true;
        });

    }
}