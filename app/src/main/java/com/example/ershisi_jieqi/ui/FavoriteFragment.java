package com.example.ershisi_jieqi.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ershisi_jieqi.DetailActivity;
import com.example.ershisi_jieqi.R;
import com.example.ershisi_jieqi.RecipeDetailActivity;
import com.example.ershisi_jieqi.adapter.RecipeAdapter;
import com.example.ershisi_jieqi.adapter.SolarTermAdapter;
import com.example.ershisi_jieqi.data.PreferenceManager;
import com.example.ershisi_jieqi.data.SolarTermDbHelper;
import com.example.ershisi_jieqi.model.Recipe;
import com.example.ershisi_jieqi.model.SolarTerm;

import java.util.List;

public class FavoriteFragment extends Fragment {

    private static final int TYPE_TERMS = 0;
    private static final int TYPE_RECIPES = 1;

    private RecyclerView rvFavorites;
    private LinearLayout emptyView;
    private TextView chipTerms, chipRecipes, tvEmptyMessage;
    private SolarTermAdapter termAdapter;
    private RecipeAdapter recipeAdapter;
    private SolarTermDbHelper dbHelper;
    private int userId;
    private int currentType = TYPE_TERMS;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorite, container, false);
        dbHelper = new SolarTermDbHelper(getContext());
        userId = PreferenceManager.getInstance(getContext()).getCurrentUserId();

        rvFavorites = view.findViewById(R.id.rv_favorites);
        rvFavorites.setLayoutManager(new LinearLayoutManager(getContext()));
        emptyView = view.findViewById(R.id.empty_view);
        chipTerms = view.findViewById(R.id.chip_terms);
        chipRecipes = view.findViewById(R.id.chip_recipes);
        tvEmptyMessage = view.findViewById(R.id.tv_empty_message);

        chipTerms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentType = TYPE_TERMS;
                updateChipUI();
                loadFavorites();
            }
        });

        chipRecipes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentType = TYPE_RECIPES;
                updateChipUI();
                loadFavorites();
            }
        });

        loadFavorites();
        return view;
    }

    private void updateChipUI() {
        if (currentType == TYPE_TERMS) {
            chipTerms.setBackgroundResource(R.drawable.chip_selected);
            chipTerms.setTextColor(Color.WHITE);
            chipRecipes.setBackgroundResource(R.drawable.chip_unselected);
            chipRecipes.setTextColor(getResources().getColor(R.color.primary));
        } else {
            chipRecipes.setBackgroundResource(R.drawable.chip_selected);
            chipRecipes.setTextColor(Color.WHITE);
            chipTerms.setBackgroundResource(R.drawable.chip_unselected);
            chipTerms.setTextColor(getResources().getColor(R.color.primary));
        }
    }

    private void loadFavorites() {
        if (currentType == TYPE_TERMS) {
            loadTermFavorites();
        } else {
            loadRecipeFavorites();
        }
    }

    private void loadTermFavorites() {
        List<SolarTerm> favorites = dbHelper.getFavoritesByUser(userId);

        if (favorites.isEmpty()) {
            rvFavorites.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
            tvEmptyMessage.setText(R.string.no_favorites);
        } else {
            rvFavorites.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);

            if (termAdapter == null) {
                termAdapter = new SolarTermAdapter(favorites, new SolarTermAdapter.OnItemClickListener() {
                    @Override
                    public void onItemClick(SolarTerm term) {
                        Intent intent = new Intent(getActivity(), DetailActivity.class);
                        intent.putExtra("term_id", term.getId());
                        startActivity(intent);
                    }

                    @Override
                    public void onFavoriteClick(SolarTerm term, int position) {
                        showDeleteTermDialog(term);
                    }
                });
            } else {
                termAdapter.updateList(favorites);
            }
            rvFavorites.setAdapter(termAdapter);
        }
    }

    private void loadRecipeFavorites() {
        List<Recipe> favorites = dbHelper.getRecipeFavoritesByUser(userId);

        if (favorites.isEmpty()) {
            rvFavorites.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
            tvEmptyMessage.setText(R.string.no_recipe_favorites);
        } else {
            rvFavorites.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);

            if (recipeAdapter == null) {
                recipeAdapter = new RecipeAdapter(favorites, new RecipeAdapter.OnItemClickListener() {
                    @Override
                    public void onItemClick(Recipe recipe) {
                        Intent intent = new Intent(getActivity(), RecipeDetailActivity.class);
                        intent.putExtra("recipe_id", recipe.getId());
                        startActivity(intent);
                    }
                });
            } else {
                recipeAdapter.updateList(favorites);
            }
            rvFavorites.setAdapter(recipeAdapter);
        }
    }

    private void showDeleteTermDialog(SolarTerm term) {
        new AlertDialog.Builder(getContext())
                .setTitle("取消收藏")
                .setMessage(R.string.delete_favorite_confirm)
                .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dbHelper.removeFavorite(userId, term.getId());
                        loadFavorites();
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (dbHelper != null) {
            loadFavorites();
        }
    }
}
