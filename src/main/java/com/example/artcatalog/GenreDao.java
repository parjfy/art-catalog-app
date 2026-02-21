package com.example.artcatalog;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface GenreDao {

    @Insert
    void insert(Genre genre);

    @Query("SELECT * FROM Genre")
    List<Genre> getAll();
}