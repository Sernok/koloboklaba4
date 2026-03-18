package com.example.kolobok;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.kolobok.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private static final long TRAVEL_DURATION_MS = 4500;
    private static final long PAUSE_AFTER_ARRIVAL_MS = 2800;
    private static final float HOUSE_SCALE_MAX = 1.28f;
    private static final float HOUSE_SCALE_DURATION = 420f;

    private ActivityMainBinding binding;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private boolean isJourneyActive = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Сразу сбрасываем масштаб дома (на случай поворота экрана)
        binding.house.setScaleX(1f);
        binding.house.setScaleY(1f);

        startJourney();
    }

    private void startJourney() {
        if (isJourneyActive) return;
        isJourneyActive = true;

        // Сбрасываем трансформации
        binding.kolobok.setTranslationX(0f);
        binding.kolobok.setRotation(0f);

        showToast(R.string.kolobok_started);

        // Движение + лёгкое вращение
        float targetX = binding.house.getX() - binding.kolobok.getX()
                + (binding.house.getWidth() - binding.kolobok.getWidth()) / 2f;

        binding.kolobok.animate()
                .translationX(targetX)
                .rotationBy(720f)           // 2 полных оборота для живости
                .setDuration(TRAVEL_DURATION_MS)
                .withEndAction(this::onArrival)
                .start();
    }

    private void onArrival() {
        if (!isJourneyActive) return;

        showToast(R.string.kolobok_arrived, Toast.LENGTH_LONG);

        // Радость домика
        binding.house.animate()
                .scaleX(HOUSE_SCALE_MAX)
                .scaleY(HOUSE_SCALE_MAX)
                .setDuration((long) HOUSE_SCALE_DURATION)
                .withEndAction(() ->
                        binding.house.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(680)
                                .start())
                .start();

        // Через паузу — возвращаем
        mainHandler.postDelayed(this::resetAndRestart, PAUSE_AFTER_ARRIVAL_MS);
    }

    private void resetAndRestart() {
        showToast(R.string.kolobok_started_again);

        // Плавный возврат (можно убрать .translationX(0) если хочешь мгновенный сброс)
        binding.kolobok.animate()
                .translationX(0f)
                .rotation(0f)
                .setDuration(1200)
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        isJourneyActive = false;
                        startJourney();
                    }
                })
                .start();
    }

    private void showToast(int resId) {
        showToast(resId, Toast.LENGTH_SHORT);
    }

    private void showToast(int resId, int duration) {
        if (isFinishing() || isDestroyed()) return;
        Toast.makeText(this, resId, duration).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mainHandler.removeCallbacksAndMessages(null);
        binding = null;
    }
}