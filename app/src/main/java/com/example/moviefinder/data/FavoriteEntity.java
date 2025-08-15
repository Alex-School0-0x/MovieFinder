package com.example.moviefinder.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorites")
public class FavoriteEntity {
    @PrimaryKey public int id;
    public String title;
    public String overview;
    public String posterPath;
    public String releaseDate;
    public String mediaType; // "movie" / "tv"

    public FavoriteEntity(int id, String title, String overview, String posterPath, String releaseDate, String mediaType) {
        this.id = id;
        this.title = title;
        this.overview = overview;
        this.posterPath = posterPath;
        this.releaseDate = releaseDate;
        this.mediaType = mediaType;
    }
}
