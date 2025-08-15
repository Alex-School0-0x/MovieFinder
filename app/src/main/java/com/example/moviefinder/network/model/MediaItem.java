package com.example.moviefinder.network.model;

import com.google.gson.annotations.SerializedName;

public class MediaItem {
    public int id;

    @SerializedName("media_type")
    public String mediaType; // "movie" eller "tv"

    // Film
    public String title;
    @SerializedName("release_date") public String releaseDate;

    // TV
    public String name;
    @SerializedName("first_air_date") public String firstAirDate;

    public String overview;
    @SerializedName("poster_path") public String posterPath;

    public String getDisplayTitle() {
        return title != null ? title : (name != null ? name : "");
    }

    public String getDisplayDate() {
        return releaseDate != null ? releaseDate : (firstAirDate != null ? firstAirDate : "");
    }
}
