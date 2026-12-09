package tn.isim.suiviabsences.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import tn.isim.suiviabsences.databinding.ActivitySplashBinding;
import tn.isim.suiviabsences.util.Prefs;

public class SplashActivity extends AppCompatActivity {

    private static final long DELAI_MS = 1500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Prefs.appliquerTheme(this);
        super.onCreate(savedInstanceState);
        ActivitySplashBinding binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }, DELAI_MS);
    }
}