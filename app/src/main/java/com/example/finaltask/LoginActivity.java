package com.example.finaltask;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentContainerView;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class LoginActivity extends AppCompatActivity {

    SessionManager sessionManager;
    private NavController navController;
    protected FragmentContainerView fragmentContainerView;
    protected BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        sessionManager = new SessionManager(this);

        if (sessionManager.isLoggedIn()) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }

        bottomNavigationView=findViewById(R.id.bottomNavigationView);
        NavHostFragment navHostFragment=(NavHostFragment)
                getSupportFragmentManager()
                        .findFragmentById(R.id.fragmentContainerViewLogin);
        navController=navHostFragment.getNavController();
        NavigationUI.setupWithNavController(bottomNavigationView,navController);
    }

    public void moveToMainActivity(long userId, String email) {
        sessionManager.createLoginSession(userId,email);
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}