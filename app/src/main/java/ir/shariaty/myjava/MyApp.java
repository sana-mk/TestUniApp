package ir.shariaty.myjava;

import android.app.Application;
import androidx.appcompat.app.AppCompatDelegate;
import ir.shariaty.myjava.utils.SettingsManager;

public class MyApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        boolean dark = new SettingsManager(this).isDarkMode();
        if (dark) {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
            );
        } else {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
            );
        }
    }
}