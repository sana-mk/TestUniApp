package ir.shariaty.myjava;

import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.materialswitch.MaterialSwitch;
import androidx.core.os.LocaleListCompat;
import ir.shariaty.myjava.utils.SettingsManager;

public class SettingsActivity extends BaseActivity {

    private SettingsManager settings;
    private SeekBar seekFont;
    private MaterialSwitch switchTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        settings = new SettingsManager(this);

        setupBottomNav(R.id.nav_settings);
        setupHeader(true, false, false);
        setHeaderBackground(R.color.primary_dark);
        setHeaderTitle(getString(R.string.settings_title));

        seekFont = findViewById(R.id.seekBar_font_size);
        switchTheme = findViewById(R.id.switch_theme);

        seekFont.setProgress(settings.getFontLevel());
        switchTheme.setChecked(settings.isDarkMode());

        setupListeners();
    }

    private void setupListeners() {
        switchTheme.setOnCheckedChangeListener((button, isChecked) -> {
            if (isChecked == settings.isDarkMode()) return;
            settings.setDarkMode(isChecked);
            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES
                            : AppCompatDelegate.MODE_NIGHT_NO);
        });

        seekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) { }

            @Override
            public void onStartTrackingTouch(SeekBar bar) { }

            @Override
            public void onStopTrackingTouch(SeekBar bar) {
                int level = bar.getProgress();
                if (level == settings.getFontLevel()) return;
                settings.setFontLevel(level);
                recreate();
            }
        });

        findViewById(R.id.row_language).setOnClickListener(v -> showLanguageDialog());

        findViewById(R.id.button_reset).setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle(R.string.reset_confirm_title)
                        .setMessage(R.string.reset_confirm_message)
                        .setPositiveButton(R.string.yes, (d, w) -> resetSettings())
                        .setNegativeButton(R.string.cancel, null)
                        .show());
    }

    private void resetSettings() {
        boolean wasDark = settings.isDarkMode();
        settings.resetToDefaults();

        seekFont.setProgress(SettingsManager.FONT_DEFAULT);
        switchTheme.setChecked(false);

        Toast.makeText(this, R.string.settings_reset_done, Toast.LENGTH_SHORT).show();

        LocaleListCompat defaultLocale = LocaleListCompat.forLanguageTags(MyApp.DEFAULT_LANGUAGE);
        boolean localeChanged = !AppCompatDelegate.getApplicationLocales().toLanguageTags()
                .equals(defaultLocale.toLanguageTags());

        if (localeChanged) {
            AppCompatDelegate.setApplicationLocales(defaultLocale);
        }

        if (wasDark) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        } else if (!localeChanged) {
            recreate();
        }
    }

    private void showLanguageDialog() {
        String[] names = {"فارسی", "English"};
        String[] tags = {"fa", "en"};

        new AlertDialog.Builder(this)
                .setTitle(R.string.language)
                .setItems(names, (dialog, which) ->
                        AppCompatDelegate.setApplicationLocales(
                                LocaleListCompat.forLanguageTags(tags[which])))
                .show();
    }
}