package com.example.ershisi_jieqi;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.ershisi_jieqi.data.PreferenceManager;
import com.example.ershisi_jieqi.data.SolarTermDbHelper;
import com.example.ershisi_jieqi.model.Recipe;

public class RecipeDetailActivity extends AppCompatActivity {

    private SolarTermDbHelper dbHelper;
    private PreferenceManager prefManager;
    private int recipeId;
    private int userId;
    private boolean isFavorite;
    private Recipe recipe;

    private ImageView ivDetailImage;
    private TextView tvDetailTitle, tvName, tvTermName, tvSeasonTag;
    private TextView tvDescription, tvIngredients, tvSteps;
    private TextView tvBack, tvFavoriteBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);

        dbHelper = new SolarTermDbHelper(this);
        prefManager = PreferenceManager.getInstance(this);
        recipeId = getIntent().getIntExtra("recipe_id", 0);
        userId = prefManager.getCurrentUserId();

        initViews();
        loadData();
        setupClickListeners();
    }

    private void initViews() {
        ivDetailImage = findViewById(R.id.iv_detail_image);
        tvDetailTitle = findViewById(R.id.tv_detail_title);
        tvName = findViewById(R.id.tv_name);
        tvTermName = findViewById(R.id.tv_term_name);
        tvSeasonTag = findViewById(R.id.tv_season_tag);
        tvDescription = findViewById(R.id.tv_description);
        tvIngredients = findViewById(R.id.tv_ingredients);
        tvSteps = findViewById(R.id.tv_steps);
        tvBack = findViewById(R.id.tv_back);
        tvFavoriteBtn = findViewById(R.id.tv_favorite_btn);
    }

    private void loadData() {
        recipe = dbHelper.getRecipeById(recipeId);
        if (recipe == null) return;

        tvDetailTitle.setText(recipe.getName());
        tvName.setText(recipe.getName());
        tvTermName.setText(recipe.getTermName() + " · 传统美食");
        tvSeasonTag.setText(recipe.getSeason());
        tvDescription.setText(recipe.getDescription());
        tvIngredients.setText(recipe.getIngredients());
        tvSteps.setText(recipe.getSteps());

        Glide.with(this).load(recipe.getImageUrl()).placeholder(android.R.color.darker_gray).into(ivDetailImage);

        isFavorite = dbHelper.isRecipeFavorite(userId, recipeId);
        updateFavoriteUI();
    }

    private void setupClickListeners() {
        tvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        tvFavoriteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isFavorite) {
                    dbHelper.removeRecipeFavorite(userId, recipeId);
                    isFavorite = false;
                    Toast.makeText(RecipeDetailActivity.this, "已取消收藏", Toast.LENGTH_SHORT).show();
                } else {
                    dbHelper.addRecipeFavorite(userId, recipeId);
                    isFavorite = true;
                    Toast.makeText(RecipeDetailActivity.this, "已添加收藏", Toast.LENGTH_SHORT).show();
                }
                updateFavoriteUI();
            }
        });
    }

    private void updateFavoriteUI() {
        if (isFavorite) {
            tvFavoriteBtn.setText("♥ 已收藏");
        } else {
            tvFavoriteBtn.setText("♡ 收藏");
        }
    }
}
