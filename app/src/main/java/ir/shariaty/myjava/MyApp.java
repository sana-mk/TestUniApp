package ir.shariaty.myjava;

import android.app.Application;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import ir.shariaty.myjava.utils.SettingsManager;
import java.util.Locale;

public class MyApp extends Application {

    public static final String DEFAULT_LANGUAGE = "fa";

    @Override
    public void onCreate() {
        super.onCreate();

        if (AppCompatDelegate.getApplicationLocales().isEmpty()) {
            Locale faLocale = new Locale(DEFAULT_LANGUAGE);
            Locale.setDefault(faLocale);
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags(DEFAULT_LANGUAGE)
            );
        }

        boolean dark = new SettingsManager(this).isDarkMode();
        AppCompatDelegate.setDefaultNightMode(
                dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );
    }
}