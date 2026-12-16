
package com.nebula.myapp;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private int tapCount = 0;
    private LinearLayout root;
    private TextView counterText;
    private TextView statusText;
    private Handler handler = new Handler();

    private int bgColor = Color.rgb(10, 15, 29);
    private int green = Color.rgb(0, 255, 157);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(7, 12, 24));
        getWindow().setNavigationBarColor(Color.rgb(7, 12, 24));

        showLoadingScreen();
    }

    // MODERN LOADING SCREEN
    private void showLoadingScreen() {

        LinearLayout loading = new LinearLayout(this);
        loading.setOrientation(LinearLayout.VERTICAL);
        loading.setGravity(Gravity.CENTER);
        loading.setBackgroundColor(bgColor);

        TextView logo = new TextView(this);
        logo.setText("N");
        logo.setTextSize(65);
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setTextColor(green);
        logo.setGravity(Gravity.CENTER);

        TextView title = new TextView(this);
        title.setText("MY NEBULA");
        title.setTextSize(25);
        title.setTextColor(Color.WHITE);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Preparing your experience...");
        subtitle.setTextSize(13);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 12, 0, 30);

        TextView progress = new TextView(this);
        progress.setText("●  ●  ●");
        progress.setTextSize(18);
        progress.setTextColor(green);
        progress.setGravity(Gravity.CENTER);

        loading.addView(logo);
        loading.addView(title);
        loading.addView(subtitle);
        loading.addView(progress);

        setContentView(loading);

        AlphaAnimation animation = new AlphaAnimation(0.2f, 1f);
        animation.setDuration(1000);
        animation.setRepeatCount(AlphaAnimation.INFINITE);
        animation.setRepeatMode(AlphaAnimation.REVERSE);
        logo.startAnimation(animation);

        handler.postDelayed(() -> buildDynamicUi(), 1800);
    }

    private GradientDrawable createBackground(
            int color,
            int strokeColor,
            int radius
    ) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        drawable.setStroke(2, strokeColor);
        return drawable;
    }

    private TextView createText(
            String text,
            int size,
            int color,
            boolean bold
    ) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER);

        if (bold) {
            view.setTypeface(Typeface.DEFAULT_BOLD);
        }

        return view;
    }

    private void buildDynamicUi() {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(28, 35, 28, 25);

        GradientDrawable background = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.rgb(8, 15, 32),
                        Color.rgb(15, 28, 48),
                        Color.rgb(5, 12, 25)
                }
        );

        root.setBackground(background);

        // HEADER

        TextView header = createText(
                "MY NEBULA",
                27,
                green,
                true
        );

        root.addView(header);

        TextView subtitle = createText(
                "Built with Nebula IDE",
                14,
                Color.rgb(176, 196, 222),
                false
        );

        LinearLayout.LayoutParams subParams =
                new LinearLayout.LayoutParams(
                        -1,
                        -2
                );

        subParams.setMargins(0, 10, 0, 35);
        root.addView(subtitle, subParams);

        // MAIN GLASS CARD

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(20, 30, 20, 30);

        card.setBackground(createBackground(
                Color.rgb(24, 37, 56),
                Color.rgb(0, 180, 130),
                35
        ));

        LinearLayout.LayoutParams cardParams =
                new LinearLayout.LayoutParams(
                        -1,
                        -2
                );

        cardParams.setMargins(0, 10, 0, 25);

        root.addView(card, cardParams);

        TextView cardTitle = createText(
                "INTERACTION CENTER",
                13,
                Color.LTGRAY,
                true
        );

        card.addView(cardTitle);

        counterText = createText(
                "0",
                65,
                green,
                true
        );

        LinearLayout.LayoutParams countParams =
                new LinearLayout.LayoutParams(
                        -1,
                        -2
                );

        countParams.setMargins(0, 20, 0, 10);

        card.addView(counterText, countParams);

        TextView countLabel = createText(
                "TOTAL INTERACTIONS",
                12,
                Color.LTGRAY,
                false
        );

        card.addView(countLabel);

        // TAP BUTTON

        Button button = new Button(this);
        button.setText("＋   TAP TO INCREASE");
        button.setTextColor(Color.BLACK);
        button.setTextSize(14);
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setAllCaps(false);
        button.setBackground(createBackground(
                green,
                green,
                45
        ));

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        -1,
                        58
                );

        buttonParams.setMargins(0, 15, 0, 15);

        root.addView(button, buttonParams);

        button.setOnClickListener(v -> {

            tapCount++;

            updateCounter();

            v.performHapticFeedback(
                    android.view.HapticFeedbackConstants.KEYBOARD_TAP
            );

            ScaleAnimation scale = new ScaleAnimation(
                    0.95f, 1f,
                    0.95f, 1f,
                    ScaleAnimation.RELATIVE_TO_SELF, 0.5f,
                    ScaleAnimation.RELATIVE_TO_SELF, 0.5f
            );

            scale.setDuration(180);
            v.startAnimation(scale);
        });

        // RESET BUTTON

        Button resetButton = new Button(this);
        resetButton.setText("↻   RESET COUNTER");
        resetButton.setTextColor(Color.WHITE);
        resetButton.setTextSize(13);
        resetButton.setAllCaps(false);
        resetButton.setBackground(createBackground(
                Color.rgb(30, 43, 63),
                Color.rgb(80, 110, 140),
                45
        ));

        LinearLayout.LayoutParams resetParams =
                new LinearLayout.LayoutParams(
                        -1,
                        52
                );

        resetParams.setMargins(0, 5, 0, 25);

        root.addView(resetButton, resetParams);

        resetButton.setOnClickListener(v -> {

            tapCount = 0;
            updateCounter();

            Toast.makeText(
                    this,
                    "Counter Reset Successfully",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // STATUS CARD

        LinearLayout statusCard = new LinearLayout(this);
        statusCard.setOrientation(LinearLayout.VERTICAL);
        statusCard.setPadding(18, 18, 18, 18);
        statusCard.setGravity(Gravity.CENTER);

        statusCard.setBackground(createBackground(
                Color.rgb(20, 34, 50),
                Color.rgb(40, 90, 100),
                25
        ));

        TextView statusTitle = createText(
                "SYSTEM STATUS",
                13,
                green,
                true
        );

        statusText = createText(
                "● Application Running",
                14,
                Color.WHITE,
                false
        );

        statusCard.addView(statusTitle);
        statusCard.addView(statusText);

        LinearLayout.LayoutParams statusParams =
                new LinearLayout.LayoutParams(
                        -1,
                        -2
                );

        root.addView(statusCard, statusParams);

        // FOOTER

        TextView footer = createText(
                "Designed for a better experience",
                11,
                Color.GRAY,
                false
        );

        LinearLayout.LayoutParams footerParams =
                new LinearLayout.LayoutParams(
                        -1,
                        -2
                );

        footerParams.setMargins(0, 30, 0, 0);

        root.addView(footer, footerParams);

        setContentView(root);

        // ENTRANCE ANIMATION

        AlphaAnimation fade = new AlphaAnimation(0f, 1f);
        fade.setDuration(700);
        root.startAnimation(fade);
    }

    private void updateCounter() {

        if (counterText != null) {
            counterText.setText(String.valueOf(tapCount));
        }

        if (statusText != null) {
            statusText.setText(
                    "● Application Running | " + tapCount + " Taps"
            );
        }
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
