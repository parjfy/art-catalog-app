package com.example.artcatalog;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    ListView genreList;
    AppDatabase db;
    ArrayAdapter<String> adapter;
    ArrayList<String> genreNames = new ArrayList<>();

    String[] defaultGenres = {
            "Ренессанс",
            "Барокко",
            "Импрессионизм",
            "Реализм",
            "Модернизм"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        genreList = findViewById(R.id.genreList);

        // ✅ создаём базу данных
        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class,
                "art_catalog_db"
        ).build();

        // адаптер списка
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                genreNames
        );

        genreList.setAdapter(adapter);

        // сохраняем стандартные жанры (если база пустая)
        saveDefaultGenres();

        // загружаем жанры из базы
        loadGenresFromDatabase();

        // нажатие на жанр
        genreList.setOnItemClickListener((parent, view, position, id) -> {
            String selectedGenre = genreNames.get(position);

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("genre", selectedGenre);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // ✅ сохраняем жанры в базу
    private void saveDefaultGenres() {
        Executors.newSingleThreadExecutor().execute(() -> {

            List<Genre> existing = db.genreDao().getAll();

            if (existing.isEmpty()) {
                for (String name : defaultGenres) {
                    db.genreDao().insert(new Genre(name));
                }
            }
        });
    }

    // ✅ читаем жанры из базы
    private void loadGenresFromDatabase() {
        Executors.newSingleThreadExecutor().execute(() -> {

            List<Genre> genres = db.genreDao().getAll();

            genreNames.clear();

            for (Genre g : genres) {
                genreNames.add(g.name);
            }

            runOnUiThread(() -> adapter.notifyDataSetChanged());
        });
    }
}