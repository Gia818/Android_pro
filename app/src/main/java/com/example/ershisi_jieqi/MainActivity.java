package com.example.ershisi_jieqi;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.ershisi_jieqi.ui.RecipeFragment;
import com.example.ershisi_jieqi.ui.DailyRecordFragment;
import com.example.ershisi_jieqi.ui.FavoriteFragment;
import com.example.ershisi_jieqi.ui.HomeFragment;
import com.example.ershisi_jieqi.ui.ProfileFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottom_nav);

        Fragment homeFragment = new HomeFragment();
        Fragment recipeFragment = new RecipeFragment();
        Fragment dailyRecordFragment = new DailyRecordFragment();
        Fragment favoriteFragment = new FavoriteFragment();
        Fragment profileFragment = new ProfileFragment();

        getSupportFragmentManager().beginTransaction()
                .add(R.id.fragment_container, profileFragment, "profile")
                .add(R.id.fragment_container, favoriteFragment, "favorite")
                .add(R.id.fragment_container, dailyRecordFragment, "record")
                .add(R.id.fragment_container, recipeFragment, "recipe")
                .add(R.id.fragment_container, homeFragment, "home")
                .hide(profileFragment)
                .hide(favoriteFragment)
                .hide(dailyRecordFragment)
                .hide(recipeFragment)
                .commit();

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected;
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                selected = getSupportFragmentManager().findFragmentByTag("home");
            } else if (id == R.id.nav_recipe) {
                selected = getSupportFragmentManager().findFragmentByTag("recipe");
            } else if (id == R.id.nav_record) {
                selected = getSupportFragmentManager().findFragmentByTag("record");
            } else if (id == R.id.nav_favorite) {
                selected = getSupportFragmentManager().findFragmentByTag("favorite");
            } else if (id == R.id.nav_profile) {
                selected = getSupportFragmentManager().findFragmentByTag("profile");
            } else {
                return false;
            }

            hideAllFragments();
            getSupportFragmentManager().beginTransaction().show(selected).commit();
            return true;
        });
    }

    private void hideAllFragments() {
        Fragment home = getSupportFragmentManager().findFragmentByTag("home");
        Fragment recipe = getSupportFragmentManager().findFragmentByTag("recipe");
        Fragment record = getSupportFragmentManager().findFragmentByTag("record");
        Fragment favorite = getSupportFragmentManager().findFragmentByTag("favorite");
        Fragment profile = getSupportFragmentManager().findFragmentByTag("profile");
        getSupportFragmentManager().beginTransaction()
                .hide(home).hide(recipe).hide(record).hide(favorite).hide(profile).commit();
    }
}
