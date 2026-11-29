
package com.example.personalizatortekstu;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.ColorUtils;

public class MainActivity extends AppCompatActivity {

    private ImageView bgImage;
    private TextView tvText, tvAlphaLabel, tvAlphaLayout;
    private LinearLayout panel;
    private SwitchCompat switchNight;
    private SeekBar seekAlpha, seekAlphaL;

    private Button btnChangeText, btnChangeColor, btnChangeBg;

    private int[] images = {
            R.drawable.tlo1,
            R.drawable.tlo2,
            R.drawable.tlo3
    };

    private int[] colors = {
            R.color.text_color,
            R.color.text_opt2,
            R.color.text_opt3
    };

    private String[] texts;

    private int[] styles = {
            Typeface.NORMAL,
            Typeface.BOLD,
            Typeface.ITALIC,
            Typeface.BOLD_ITALIC
    };

    private int imageIndex = 0;
    private int textIndex = 0;
    private int colorIndex = 0;
    private int styleIndex = 0;

    private int textAlphaPercent = 100;
    private int panelAlphaPercent = 100;

    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bgImage = findViewById(R.id.bgImage);
        tvText = findViewById(R.id.tvText);
        panel = findViewById(R.id.panel);

        btnChangeText = findViewById(R.id.btnChangeText);
        btnChangeColor = findViewById(R.id.btnChangeColor);
        btnChangeBg = findViewById(R.id.btnChangeBg);

        switchNight = findViewById(R.id.switchNight);

        seekAlpha = findViewById(R.id.seekAlpha);
        seekAlphaL = findViewById(R.id.seekAlphaL);

        tvAlphaLabel = findViewById(R.id.tvAlphaLabel);
        tvAlphaLayout = findViewById(R.id.tvAlphaLayout);

        // Pobranie napisów
        texts = getResources().getStringArray(R.array.texts);

        preferences = getSharedPreferences(
                "Ustawienia",
                MODE_PRIVATE
        );

        colorIndex = preferences.getInt("colorIndex", 0);

        bgImage.setImageResource(images[imageIndex]);

        tvText.setText(texts[textIndex]);
        tvText.setTypeface(null, Typeface.NORMAL);

        applyTextColor();
        applyPanelAlpha(100);

        int currentNightMode =
                getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK;

        switchNight.setChecked(
                currentNightMode == Configuration.UI_MODE_NIGHT_YES
        );

        btnChangeText.setOnClickListener(v -> {

            textIndex = (textIndex + 1) % texts.length;

            styleIndex = (styleIndex + 1) % styles.length;

            tvText.setText(texts[textIndex]);

            tvText.setTypeface(null, styles[styleIndex]);
        });

        btnChangeColor.setOnClickListener(v -> {

            colorIndex = (colorIndex + 1) % colors.length;

            preferences.edit()
                    .putInt("colorIndex", colorIndex)
                    .apply();

            applyTextColor();
        });

        btnChangeBg.setOnClickListener(v -> {

            imageIndex = (imageIndex + 1) % images.length;

            bgImage.setImageResource(images[imageIndex]);
        });

        switchNight.setOnCheckedChangeListener((buttonView, isChecked) -> {

            int mode;

              if (isChecked) {
                mode = AppCompatDelegate.MODE_NIGHT_YES;
              } else {
                mode = AppCompatDelegate.MODE_NIGHT_NO;
              }

            AppCompatDelegate.setDefaultNightMode(mode);
        });

        seekAlpha.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        textAlphaPercent = progress;

                        applyTextColor();

                        tvAlphaLabel.setText(
                                "Przezroczystość tekstu: "
                                + progress + "%"
                        );
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                }
        );

        seekAlphaL.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        panelAlphaPercent = progress;

                        applyPanelAlpha(progress);

                        tvAlphaLayout.setText(
                                "Przezroczystość tła panelu: "
                                + progress + "%"
                        );
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                }
        );
    }

    private void applyTextColor() {

        int color = getColor(colors[colorIndex]);

        int alpha = textAlphaPercent * 255 / 100;

        int finalColor = ColorUtils.setAlphaComponent(
                color,
                alpha
        );

        tvText.setTextColor(finalColor);
    }

    private void applyPanelAlpha(int progress) {

        int color = getColor(R.color.card_bg);

        int originalAlpha = Color.alpha(color);

        int newAlpha = originalAlpha * progress / 100;

        int finalColor = ColorUtils.setAlphaComponent(
                color,
                newAlpha
        );

        panel.setBackgroundColor(finalColor);
    }
}
