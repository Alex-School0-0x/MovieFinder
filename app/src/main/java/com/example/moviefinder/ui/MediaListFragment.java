package com.example.moviefinder.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.moviefinder.BuildConfig;
import com.example.moviefinder.R;
import com.example.moviefinder.databinding.FragmentListBinding;
import com.example.moviefinder.network.RetrofitClient;
import com.example.moviefinder.network.TmdbService;
import com.example.moviefinder.network.model.MediaItem;
import com.example.moviefinder.network.model.MediaListResponse;
import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MediaListFragment extends Fragment {

    public enum Mode { TRENDING, POPULAR_MOVIES, POPULAR_TV }

    private static final String ARG_MODE = "mode";
    private FragmentListBinding b;
    private final ArrayList<MediaItem> items = new ArrayList<>();
    private MediaListAdapter adapter;
    private int page = 1;
    private boolean loading = false;
    private Mode mode;

    public static MediaListFragment newInstance(Mode mode) {
        MediaListFragment f = new MediaListFragment();
        Bundle args = new Bundle();
        args.putString(ARG_MODE, mode.name());
        f.setArguments(args);
        return f;
    }

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        b = FragmentListBinding.inflate(inflater, container, false);
        mode = Mode.valueOf(getArguments().getString(ARG_MODE));
        adapter = new MediaListAdapter(items, requireContext());
        b.recycler.setLayoutManager(new GridLayoutManager(getContext(), 2));
        b.recycler.setAdapter(adapter);

        b.swipe.setOnRefreshListener(() -> {
            page = 1;
            items.clear();
            load();
        });

        // simple endless scroll
        b.recycler.addOnScrollListener(new EndlessGridScrollListener((GridLayoutManager) b.recycler.getLayoutManager()) {
            @Override public void onLoadMore() {
                if (!loading) {
                    page++;
                    load();
                }
            }
        });

        load();
        return b.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recycler);

        if (recyclerView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(recyclerView, (v, insets) -> {
                Insets navBarInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(
                        v.getPaddingLeft(),
                        v.getPaddingTop(),
                        v.getPaddingRight(),
                        navBarInsets.bottom
                );
                return insets;
            });
        }
    }

    private void load() {
        loading = true;
        TmdbService api = RetrofitClient.service();
        Call<MediaListResponse> call;
        switch (mode) {
            case POPULAR_MOVIES:
                call = api.getPopularMovies(BuildConfig.TMDB_BEARER_TOKEN, page); break;
            case POPULAR_TV:
                call = api.getPopularTv(BuildConfig.TMDB_BEARER_TOKEN, page); break;
            default:
                call = api.getTrending(BuildConfig.TMDB_BEARER_TOKEN, page); break;
        }

        call.enqueue(new Callback<MediaListResponse>() {
            @Override public void onResponse(Call<MediaListResponse> call, Response<MediaListResponse> response) {
                b.swipe.setRefreshing(false);
                loading = false;
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().results != null) {
                        items.addAll(response.body().results);
                        adapter.notifyDataSetChanged();
                    }
                } else {
                    Toast.makeText(getContext(), "Fejl ved indlæsning", Toast.LENGTH_SHORT).show();
                }
            }
            @Override public void onFailure(Call<MediaListResponse> call, Throwable t) {
                b.swipe.setRefreshing(false);
                loading = false;
                Toast.makeText(getContext(), "Netværksfejl: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
