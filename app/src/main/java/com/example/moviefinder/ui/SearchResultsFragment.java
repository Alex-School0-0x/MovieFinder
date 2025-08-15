package com.example.moviefinder.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.moviefinder.BuildConfig;
import com.example.moviefinder.databinding.FragmentListBinding;
import com.example.moviefinder.network.RetrofitClient;
import com.example.moviefinder.network.TmdbService;
import com.example.moviefinder.network.model.MediaItem;
import com.example.moviefinder.network.model.MediaListResponse;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SearchResultsFragment extends Fragment {

    private static final String ARG_QUERY = "query";
    private FragmentListBinding b;
    private final ArrayList<MediaItem> items = new ArrayList<>();
    private MediaListAdapter adapter;
    private int page = 1;
    private String query;

    public static SearchResultsFragment newInstance(String q) {
        SearchResultsFragment f = new SearchResultsFragment();
        Bundle args = new Bundle();
        args.putString(ARG_QUERY, q);
        f.setArguments(args);
        return f;
    }

    @Nullable @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        b = FragmentListBinding.inflate(inflater, container, false);
        query = getArguments().getString(ARG_QUERY);
        adapter = new MediaListAdapter(items, requireContext());
        b.recycler.setLayoutManager(new GridLayoutManager(getContext(), 2));
        b.recycler.setAdapter(adapter);

        b.swipe.setOnRefreshListener(() -> {
            page = 1; items.clear(); search();
        });

        b.recycler.addOnScrollListener(new EndlessGridScrollListener((GridLayoutManager) b.recycler.getLayoutManager()) {
            @Override public void onLoadMore() { page++; search(); }
        });

        search();
        return b.getRoot();
    }

    private void search() {
        TmdbService api = RetrofitClient.service();
        api.search(BuildConfig.TMDB_BEARER_TOKEN, query, page, false)
                .enqueue(new Callback<MediaListResponse>() {
                    @Override public void onResponse(Call<MediaListResponse> call, Response<MediaListResponse> response) {
                        b.swipe.setRefreshing(false);
                        if (response.isSuccessful() && response.body() != null && response.body().results != null) {
                            items.addAll(response.body().results);
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<MediaListResponse> call, Throwable t) {
                        b.swipe.setRefreshing(false);
                        Toast.makeText(getContext(), "Netværksfejl: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
