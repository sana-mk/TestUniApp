package ir.shariaty.myjava.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SettingsManager {

    private static final String PREF_NAME = "AppSettings";
    private static final String KEY_DARK_MODE = "DARK_MODE";
    private static final String KEY_FONT_LEVEL = "FONT_LEVEL";

    // سطح‌ های فونت: 0 تا 4
    public static final int FONT_DEFAULT = 2;
    public static final float[] FONT_SCALES = {0.8f, 0.9f, 1.0f, 1.15f, 1.3f};

    private final SharedPreferences prefs;

    public SettingsManager(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // ---------- تم ----------
    public boolean isDarkMode() {
        return prefs.getBoolean(KEY_DARK_MODE, false);
    }

    public void setDarkMode(boolean enabled) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply();
    }

    // ---------- فونت ----------
    public int getFontLevel() {
        return prefs.getInt(KEY_FONT_LEVEL, FONT_DEFAULT);
    }

    public void setFontLevel(int level) {
        prefs.edit().putInt(KEY_FONT_LEVEL, level).apply();
    }

    public float getFontScale() {
        int level = getFontLevel();
        if (level < 0 || level >= FONT_SCALES.length) {
            level = FONT_DEFAULT;
        }
        return FONT_SCALES[level];
    }

    public void resetToDefaults() {
        prefs.edit()
                .putBoolean(KEY_DARK_MODE, false)
                .putInt(KEY_FONT_LEVEL, FONT_DEFAULT)
                .apply();
    }
}