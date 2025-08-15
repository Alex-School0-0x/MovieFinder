package com.example.moviefinder.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.moviefinder.data.AppDatabase;
import com.example.moviefinder.data.FavoriteEntity;
import com.example.moviefinder.databinding.FragmentListBinding;
import java.util.ArrayList;
import java.util.List;

public class FavoritesFragment extends Fragment {
    private FragmentListBinding b;
    private final ArrayList<FavoriteEntity> favorites = new ArrayList<>();
    private FavoritesListAdapter adapter;

    @Nullable @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        b = FragmentListBinding.inflate(inflater, container, false);
        adapter = new FavoritesListAdapter(favorites, requireContext());
        b.recycler.setLayoutManager(new GridLayoutManager(getContext(), 2));
        b.recycler.setAdapter(adapter);
        b.swipe.setEnabled(false);

        AppDatabase.get(requireContext()).favoriteDao().getAll()
                .observe(getViewLifecycleOwner(), new Observer<List<FavoriteEntity>>() {
                    @Override public void onChanged(List<FavoriteEntity> data) {
                        favorites.clear();
                        favorites.addAll(data);
                        adapter.notifyDataSetChanged();
                    }
                });

        return b.getRoot();
    }
}
