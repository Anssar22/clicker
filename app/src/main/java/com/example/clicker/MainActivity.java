package com.example.clicker;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView mainText;
    ImageView mainImage;
    Button minusBtn, resetBtn;
    private long score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainText = findViewById(R.id.mainTxt);
        mainImage = findViewById(R.id.main_image);
        minusBtn = findViewById(R.id.minus_btn);
        resetBtn = findViewById(R.id.reset_btn);

        updateText();

        // Увеличение (картинка)
        mainImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                score++;
                updateText();
            }
        });

        // Уменьшение
        minusBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                score--;
                updateText();
            }
        });

        // Сброс
        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                score = 0;
                updateText();
            }
        });
    }

    // Обновление текста
    private void updateText() {
        String s = "Кнопка нажата " + score + " " + getWord(score);
        mainText.setText(s);
    }

    // Правильное склонение
    private String getWord(long n) {
        if (n % 10 == 1 && n % 100 != 11)
            return "раз";
        else if (n % 10 >= 2 && n % 10 <= 4 && (n % 100 < 10 || n % 100 >= 20))
            return "раза";
        else
            return "раз";
    }
}
