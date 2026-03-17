package com.example.kolobok;

import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView kolobokImageView;
    private ImageView houseImageView;
    private Animation kolobokMoveAnimation;
    private boolean hasReachedHouse = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Получаем ссылки на изображения
        kolobokImageView = findViewById(R.id.kolobok);
        houseImageView = findViewById(R.id.house);

        // Загружаем анимацию для Колобка
        kolobokMoveAnimation = AnimationUtils.loadAnimation(this, R.anim.kolobok_move);

        // Запускаем анимацию Колобка
        kolobokImageView.startAnimation(kolobokMoveAnimation);

        // Добавляем обработчик окончания анимации
        kolobokMoveAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                // Показываем сообщение о начале путешествия
                Toast.makeText(MainActivity.this, "Колобок покатился к домику!", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                if (!hasReachedHouse) {
                    hasReachedHouse = true;
                    // Колобок достиг домика
                    Toast.makeText(MainActivity.this, "Колобок добрался до домика!", Toast.LENGTH_LONG).show();

                    // Добавляем эффект радости - увеличиваем домик
                    expandHouse();

                    // Через 3 секунды возвращаем Колобка обратно
                    returnKolobok();
                }
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                // Не используется
            }
        });
    }

    private void expandHouse() {
        // Анимация увеличения домика (радость)
        Animation houseExpandAnimation = AnimationUtils.loadAnimation(this, R.anim.house_expand);
        houseImageView.startAnimation(houseExpandAnimation);
    }

    private void returnKolobok() {
        // Возвращаем Колобка на исходную позицию через 3 секунды
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                hasReachedHouse = false;

                // Сбрасываем позицию Колобка
                kolobokImageView.clearAnimation();

                // Перезапускаем анимацию
                kolobokImageView.startAnimation(kolobokMoveAnimation);

                Toast.makeText(MainActivity.this, "Колобок снова покатился к домику!", Toast.LENGTH_SHORT).show();
            }
        }, 3000);
    }
}