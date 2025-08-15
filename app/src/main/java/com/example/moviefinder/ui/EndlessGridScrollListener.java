package com.example.moviefinder.ui;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public abstract class EndlessGridScrollListener extends RecyclerView.OnScrollListener {
    private final GridLayoutManager layout;

    public EndlessGridScrollListener(GridLayoutManager layout) { this.layout = layout; }

    public abstract void onLoadMore();

    @Override public void onScrolled(RecyclerView rv, int dx, int dy) {
        super.onScrolled(rv, dx, dy);
        int visible = layout.getChildCount();
        int total = layout.getItemCount();
        int firstVisible = layout.findFirstVisibleItemPosition();
        if ((visible + firstVisible) >= total - 4 && firstVisible >= 0) {
            onLoadMore();
        }
    }
}
