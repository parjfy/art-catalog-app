package com.example.artcatalog;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    TextView titleText, descriptionText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        titleText = findViewById(R.id.titleText);
        descriptionText = findViewById(R.id.descriptionText);

        String genreName = getIntent().getStringExtra("genre");

        titleText.setText(genreName);
        descriptionText.setText(getDescription(genreName));
    }

    private String getDescription(String genre) {
        switch (genre) {
            case "Ренессанс":
                return "Эпоха возрождения античной культуры, гармония и реализм.";
            case "Барокко":
                return "Динамика, эмоциональность, пышность форм.";
            case "Импрессионизм":
                return "Передача света и момента, быстрые мазки.";
            case "Реализм":
                return "Правдивое изображение действительности.";
            case "Модернизм":
                return "Эксперименты с формой и стилем.";
            default:
                return "Описание отсутствует.";
        }
    }
}