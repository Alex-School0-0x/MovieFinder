package com.example.moviefinder.network.model;

import java.util.List;

public class MediaListResponse {
    public int page;
    public List<MediaItem> results;
    public int total_pages;
    public int total_results;
}
