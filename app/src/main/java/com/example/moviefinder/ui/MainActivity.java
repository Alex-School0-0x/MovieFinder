package com.example.moviefinder.ui;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.moviefinder.R;
import com.example.moviefinder.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding b;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        setSupportActionBar(b.toolbar);
        getSupportActionBar().setTitle("MovieFinder");

        b.bottomNav.setOnItemSelectedListener(item -> {
            Fragment f;
            int id = item.getItemId();
            if (id == R.id.menu_trending) {
                f = MediaListFragment.newInstance(MediaListFragment.Mode.TRENDING);
            } else if (id == R.id.menu_movies) {
                f = MediaListFragment.newInstance(MediaListFragment.Mode.POPULAR_MOVIES);
            } else if (id == R.id.menu_tv) {
                f = MediaListFragment.newInstance(MediaListFragment.Mode.POPULAR_TV);
            } else {
                f = new FavoritesFragment();
            }
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, f)
                    .commit();
            return true;
        });

        // default
        b.bottomNav.setSelectedItemId(R.id.menu_trending);

        // search click
        b.search.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override public boolean onQueryTextSubmit(String query) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, SearchResultsFragment.newInstance(query))
                        .addToBackStack(null)
                        .commit();
                return true;
            }
            @Override public boolean onQueryTextChange(String newText) { return false; }
        });

    }

}
