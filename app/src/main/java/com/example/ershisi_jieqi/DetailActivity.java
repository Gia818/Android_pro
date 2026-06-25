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
import com.example.ershisi_jieqi.model.SolarTerm;

public class DetailActivity extends AppCompatActivity {

    private SolarTermDbHelper dbHelper;
    private PreferenceManager prefManager;
    private int termId;
    private int userId;
    private boolean isFavorite;
    private SolarTerm term;

    private ImageView ivDetailImage;
    private TextView tvDetailTitle, tvName, tvPinyin, tvSeasonTag;
    private TextView tvLongitude, tvGregorianDate;
    private TextView tvMeaning, tvClimate, tvDescription, tvCustoms, tvHealthTips;
    private TextView tvBack, tvFavoriteBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        dbHelper = new SolarTermDbHelper(this);
        prefManager = PreferenceManager.getInstance(this);
        termId = getIntent().getIntExtra("term_id", 0);
        userId = prefManager.getCurrentUserId();

        initViews();
        loadData();
        setupClickListeners();
    }

    private void initViews() {
        ivDetailImage = findViewById(R.id.iv_detail_image);
        tvDetailTitle = findViewById(R.id.tv_detail_title);
        tvName = findViewById(R.id.tv_name);
        tvPinyin = findViewById(R.id.tv_pinyin);
        tvSeasonTag = findViewById(R.id.tv_season_tag);
        tvLongitude = findViewById(R.id.tv_longitude);
        tvGregorianDate = findViewById(R.id.tv_gregorian_date);
        tvMeaning = findViewById(R.id.tv_meaning);
        tvClimate = findViewById(R.id.tv_climate);
        tvDescription = findViewById(R.id.tv_description);
        tvCustoms = findViewById(R.id.tv_customs);
        tvHealthTips = findViewById(R.id.tv_health_tips);
        tvBack = findViewById(R.id.tv_back);
        tvFavoriteBtn = findViewById(R.id.tv_favorite_btn);
    }

    private void loadData() {
        term = dbHelper.getSolarTermById(termId);
        if (term == null) return;

        tvDetailTitle.setText(term.getName());
        tvName.setText(term.getName());
        tvPinyin.setText(term.getPinyin());
        tvSeasonTag.setText(term.getSeason());
        tvLongitude.setText(term.getSolarLongitude() + "°");
        tvGregorianDate.setText(term.getGregorianDate());
        tvMeaning.setText(term.getMeaning());
        tvClimate.setText(term.getClimateFeatures());
        tvDescription.setText(term.getDescription());
        tvCustoms.setText(term.getCustoms());
        tvHealthTips.setText(term.getHealthTips());

        Glide.with(this).load(term.getImageUrl()).placeholder(android.R.color.darker_gray).into(ivDetailImage);

        isFavorite = dbHelper.isFavorite(userId, termId);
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
                    dbHelper.removeFavorite(userId, termId);
                    isFavorite = false;
                    Toast.makeText(DetailActivity.this, "已取消收藏", Toast.LENGTH_SHORT).show();
                } else {
                    dbHelper.addFavorite(userId, termId);
                    isFavorite = true;
                    Toast.makeText(DetailActivity.this, "已添加收藏", Toast.LENGTH_SHORT).show();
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
