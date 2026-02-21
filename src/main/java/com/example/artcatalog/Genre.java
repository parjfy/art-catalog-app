package com.example.artcatalog;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Genre {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;

    // ✅ ОБЯЗАТЕЛЬНЫЙ пустой конструктор для Room
    public Genre() {}

    // ✅ конструктор с параметром (чтобы Genre(name) работал)
    public Genre(String name) {
        this.name = name;
    }
}