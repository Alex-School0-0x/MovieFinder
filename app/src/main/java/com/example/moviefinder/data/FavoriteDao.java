package com.example.moviefinder.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FavoriteDao {
    @Query("SELECT * FROM favorites ORDER BY title ASC")
    LiveData<List<FavoriteEntity>> getAll();

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE id = :id)")
    LiveData<Boolean> isFavorite(int id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void upsert(FavoriteEntity entity);

    @Delete
    void delete(FavoriteEntity entity);

    @Query("DELETE FROM favorites WHERE id = :id")
    void deleteById(int id);
}
