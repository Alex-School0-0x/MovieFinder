package com.example.moviefinder.ui;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.example.moviefinder.data.AppDatabase;
import com.example.moviefinder.data.FavoriteEntity;
import com.example.moviefinder.databinding.ActivityDetailBinding;

public class DetailActivity extends AppCompatActivity {
    public static final String EXTRA_ID = "id";
    public static final String EXTRA_TITLE = "title";
    public static final String EXTRA_OVERVIEW = "overview";
    public static final String EXTRA_POSTER = "poster";
    public static final String EXTRA_DATE = "date";
    public static final String EXTRA_TYPE = "type";

    private ActivityDetailBinding b;
    private int mediaId;
    private String mediaType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        mediaId = getIntent().getIntExtra(EXTRA_ID, -1);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String overview = getIntent().getStringExtra(EXTRA_OVERVIEW);
        String poster = getIntent().getStringExtra(EXTRA_POSTER);
        String date = getIntent().getStringExtra(EXTRA_DATE);
        mediaType = getIntent().getStringExtra(EXTRA_TYPE);

        setSupportActionBar(b.toolbar);
        getSupportActionBar().setTitle(title);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        b.toolbar.setNavigationOnClickListener(v -> finish());

        b.title.setText(title);
        b.overview.setText(overview != null && !overview.isEmpty() ? overview : "Ingen beskrivelse.");
        b.date.setText(date != null ? date : "-");

        Glide.with(this)
                .load(poster != null ? "https://image.tmdb.org/t/p/w500" + poster : null)
                .into(b.poster);

        AppDatabase db = AppDatabase.get(this);

        // observe fav status
        db.favoriteDao().isFavorite(mediaId).observe(this, new Observer<Boolean>() {
            @Override public void onChanged(Boolean isFav) {
                boolean fav = isFav != null && isFav;
                b.fav.setText(fav ? "Fjern fra favoritter" : "Tilføj til favoritter");
                b.fav.setOnClickListener(v -> {
                    new Thread(() -> {
                        if (fav) {
                            db.favoriteDao().deleteById(mediaId);
                            runOnUiThread(() -> Toast.makeText(DetailActivity.this, "Fjernet fra favoritter", Toast.LENGTH_SHORT).show());
                        } else {
                            db.favoriteDao().upsert(new FavoriteEntity(mediaId, title, overview, poster, date, mediaType));
                            runOnUiThread(() -> Toast.makeText(DetailActivity.this, "Tilføjet til favoritter", Toast.LENGTH_SHORT).show());
                        }
                    }).start();
                });
            }
        });
    }
}

