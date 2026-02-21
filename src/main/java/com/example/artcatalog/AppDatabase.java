package com.example.artcatalog;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Genre.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract GenreDao genreDao();

}