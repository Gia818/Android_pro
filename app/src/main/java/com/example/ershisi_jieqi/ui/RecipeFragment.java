package com.example.ershisi_jieqi.ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ershisi_jieqi.RecipeDetailActivity;
import com.example.ershisi_jieqi.R;
import com.example.ershisi_jieqi.adapter.RecipeAdapter;
import com.example.ershisi_jieqi.data.PreferenceManager;
import com.example.ershisi_jieqi.data.SolarTermDbHelper;
import com.example.ershisi_jieqi.model.Recipe;

import java.util.ArrayList;
import java.util.List;

public class RecipeFragment extends Fragment {

    private RecyclerView rvRecipes;
    private RecipeAdapter adapter;
    private SolarTermDbHelper dbHelper;
    private int userId;
    private List<Recipe> allRecipes = new ArrayList<>();
    private String currentSeason = "全部";

    private TextView chipAll, chipSpring, chipSummer, chipAutumn, chipWinter;
    private List<TextView> chips = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recipe, container, false);
        dbHelper = new SolarTermDbHelper(getContext());
        userId = PreferenceManager.getInstance(getContext()).getCurrentUserId();

        rvRecipes = view.findViewById(R.id.rv_recipes);
        rvRecipes.setLayoutManager(new LinearLayoutManager(getContext()));

        initChips(view);
        loadData();
        return view;
    }

    private void initChips(View view) {
        chipAll = view.findViewById(R.id.chip_all);
        chipSpring = view.findViewById(R.id.chip_spring);
        chipSummer = view.findViewById(R.id.chip_summer);
        chipAutumn = view.findViewById(R.id.chip_autumn);
        chipWinter = view.findViewById(R.id.chip_winter);

        chips.add(chipAll);
        chips.add(chipSpring);
        chips.add(chipSummer);
        chips.add(chipAutumn);
        chips.add(chipWinter);

        View.OnClickListener chipListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.chip_all) currentSeason = "全部";
                else if (id == R.id.chip_spring) currentSeason = "春";
                else if (id == R.id.chip_summer) currentSeason = "夏";
                else if (id == R.id.chip_autumn) currentSeason = "秋";
                else if (id == R.id.chip_winter) currentSeason = "冬";
                updateChipUI();
                filterData();
            }
        };

        for (TextView chip : chips) {
            chip.setOnClickListener(chipListener);
        }
    }

    private void updateChipUI() {
        int index;
        switch (currentSeason) {
            case "春": index = 1; break;
            case "夏": index = 2; break;
            case "秋": index = 3; break;
            case "冬": index = 4; break;
            default: index = 0; break;
        }
        for (int i = 0; i < chips.size(); i++) {
            TextView chip = chips.get(i);
            if (i == index) {
                chip.setBackgroundResource(R.drawable.chip_selected);
                chip.setTextColor(Color.WHITE);
            } else {
                chip.setBackgroundResource(R.drawable.chip_unselected);
                chip.setTextColor(getSeasonColor(i));
            }
        }
    }

    private int getSeasonColor(int index) {
        switch (index) {
            case 1: return getResources().getColor(R.color.spring);
            case 2: return getResources().getColor(R.color.summer);
            case 3: return getResources().getColor(R.color.autumn);
            case 4: return getResources().getColor(R.color.winter);
            default: return getResources().getColor(R.color.primary);
        }
    }

    private void loadData() {
        allRecipes = dbHelper.getAllRecipes();
        for (Recipe recipe : allRecipes) {
            recipe.setFavorite(dbHelper.isRecipeFavorite(userId, recipe.getId()));
        }
        filterData();
    }

    private void filterData() {
        List<Recipe> filtered;
        if ("全部".equals(currentSeason)) {
            filtered = allRecipes;
        } else {
            filtered = new ArrayList<>();
            for (Recipe recipe : allRecipes) {
                if (currentSeason.equals(recipe.getSeason())) {
                    filtered.add(recipe);
                }
            }
        }

        if (adapter == null) {
            adapter = new RecipeAdapter(filtered, new RecipeAdapter.OnItemClickListener() {
                @Override
                public void onItemClick(Recipe recipe) {
                    Intent intent = new Intent(getActivity(), RecipeDetailActivity.class);
                    intent.putExtra("recipe_id", recipe.getId());
                    startActivity(intent);
                }
            });
            rvRecipes.setAdapter(adapter);
        } else {
            adapter.updateList(filtered);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (dbHelper != null) {
            loadData();
        }
    }
}
