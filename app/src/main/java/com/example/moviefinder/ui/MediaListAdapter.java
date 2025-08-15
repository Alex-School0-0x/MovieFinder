package com.example.moviefinder.ui;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.moviefinder.databinding.ItemMediaBinding;
import com.example.moviefinder.network.model.MediaItem;
import java.util.List;

public class MediaListAdapter extends RecyclerView.Adapter<MediaListAdapter.VH> {
    private final List<MediaItem> data;
    private final Context ctx;

    public MediaListAdapter(List<MediaItem> data, Context ctx) {
        this.data = data; this.ctx = ctx;
    }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ItemMediaBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override public void onBindViewHolder(@NonNull VH h, int pos) {
        MediaItem m = data.get(pos);
        h.b.title.setText(m.getDisplayTitle());
        h.b.date.setText(m.getDisplayDate());
        Glide.with(ctx)
                .load(m.posterPath != null ? "https://image.tmdb.org/t/p/w500" + m.posterPath : null)
                .into(h.b.poster);

        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(ctx, DetailActivity.class);
            i.putExtra(DetailActivity.EXTRA_ID, m.id);
            i.putExtra(DetailActivity.EXTRA_TITLE, m.getDisplayTitle());
            i.putExtra(DetailActivity.EXTRA_OVERVIEW, m.overview);
            i.putExtra(DetailActivity.EXTRA_POSTER, m.posterPath);
            i.putExtra(DetailActivity.EXTRA_DATE, m.getDisplayDate());
            i.putExtra(DetailActivity.EXTRA_TYPE, m.mediaType);
            ctx.startActivity(i);
        });
    }

    @Override public int getItemCount() { return data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ItemMediaBinding b;
        VH(ItemMediaBinding b) { super(b.getRoot()); this.b = b; }
    }
}
