package com.example.moviefinder.network;

import com.example.moviefinder.network.model.MediaListResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface TmdbService {
    @GET("trending/all/day")
    Call<MediaListResponse> getTrending(@Query("api_key") String apiKey, @Query("page") int page);

    @GET("movie/popular")
    Call<MediaListResponse> getPopularMovies(@Query("api_key") String apiKey, @Query("page") int page);

    @GET("tv/popular")
    Call<MediaListResponse> getPopularTv(@Query("api_key") String apiKey, @Query("page") int page);

    @GET("search/multi")
    Call<MediaListResponse> search(@Query("api_key") String apiKey,
                                   @Query("query") String query,
                                   @Query("page") int page,
                                   @Query("include_adult") boolean includeAdult);
}
