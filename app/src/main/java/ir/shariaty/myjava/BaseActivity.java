package ir.shariaty.myjava;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Context;
import android.content.res.Configuration;
import ir.shariaty.myjava.utils.SettingsManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.Locale;

public abstract class BaseActivity extends AppCompatActivity {

    private int createdFontLevel;
    private static final long SIDE_MENU_ANIM_DURATION = 220L;
    private View layoutSideMenu;
    private View viewMenuBackdrop;
    private boolean isSideMenuOpen = false;
    private OnBackPressedCallback sideMenuBackCallback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyLayoutDirection(this);
        createdFontLevel = new SettingsManager(this).getFontLevel();

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        sideMenuBackCallback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (isSideMenuOpen) {
                    closeSideMenu();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        };
        getOnBackPressedDispatcher().addCallback(this, sideMenuBackCallback);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (new SettingsManager(this).getFontLevel() != createdFontLevel) {
            recreate();
        }
    }

    @Override
    public void setContentView(int layoutResID) {
        super.setContentView(layoutResID);
        applySystemBarInsets();
    }

    private void applySystemBarInsets() {
        View contentView = findViewById(android.R.id.content);
        if (contentView == null) return;

        ViewCompat.setOnApplyWindowInsetsListener(contentView, (v, windowInsets) -> {
            Insets insets = windowInsets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
            );
            v.setPadding(insets.left, insets.top, insets.right, insets.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
    }

    protected void setupHeader(View.OnClickListener backListener) {
        View headerView = findViewById(R.id.headerView);
        if (headerView == null) return;

        View btnBack = headerView.findViewById(R.id.btnBack);
        if (btnBack == null) return;

        btnBack.setVisibility(View.VISIBLE);
        btnBack.setOnClickListener(backListener);
    }

    protected void setupHeader(boolean showBack, boolean showMenu, boolean showLogout) {
        View headerView = findViewById(R.id.headerView);
        if (headerView == null) return;

        View btnBack   = headerView.findViewById(R.id.btnBack);
        View btnMenu   = headerView.findViewById(R.id.btnMenu);
        View btnLogout = headerView.findViewById(R.id.btnLogout);

        if (btnBack != null) {
            if (showBack) {
                btnBack.setVisibility(View.VISIBLE);
                btnBack.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
            } else {
                btnBack.setVisibility(View.GONE);
            }
        }

        if (btnMenu != null) {
            if (showMenu) {
                btnMenu.setVisibility(View.VISIBLE);
                btnMenu.setOnClickListener(v -> onHeaderMenuClicked());
                initSideMenu();
            } else {
                btnMenu.setVisibility(View.GONE);
            }
        }

        if (btnLogout != null) {
            if (showLogout) {
                btnLogout.setVisibility(View.VISIBLE);
                btnLogout.setOnClickListener(v -> onHeaderLogoutClicked());
            } else {
                btnLogout.setVisibility(View.GONE);
            }
        }
    }

    protected void setupHeaderSearch(boolean showSearch) {
        View headerView = findViewById(R.id.headerView);
        if (headerView == null) return;

        View cardSearch = headerView.findViewById(R.id.cardSearch);
        if (cardSearch != null) {
            cardSearch.setVisibility(showSearch ? View.VISIBLE : View.GONE);
        }
    }

    protected void onHeaderLogoutClicked() {
        new ir.shariaty.myjava.utils.TokenManager(this).clearToken();
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    protected void onHeaderMenuClicked() {
        if (layoutSideMenu == null || viewMenuBackdrop == null) {
            initSideMenu();
        }
        if (layoutSideMenu != null && viewMenuBackdrop != null) {
            if (isSideMenuOpen) {
                closeSideMenu();
            } else {
                openSideMenu();
            }
        } else {
            Toast.makeText(this, "منو کلیک شد", Toast.LENGTH_SHORT).show();
        }
    }

    protected void setHeaderBackground(int resId) {
        View headerView = findViewById(R.id.headerView);
        if (headerView != null) {
            headerView.setBackgroundResource(resId);
        }
    }

    protected void setHeaderTitle(String title) {
        View headerView = findViewById(R.id.headerView);
        if (headerView == null) return;

        TextView txtTitle = headerView.findViewById(R.id.txtHeaderTitle);
        if (txtTitle != null) {
            if (title != null && !title.isEmpty()) {
                txtTitle.setText(title);
                txtTitle.setVisibility(View.VISIBLE);
            } else {
                txtTitle.setVisibility(View.GONE);
            }
        }
    }

    protected static final int NO_SELECTED_ITEM = -1;

    protected void setupBottomNav(int selectedItemId) {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavView);
        if (bottomNav == null) {
            bottomNav = findViewById(R.id.bottomNav);
        }
        if (bottomNav == null) {
            return;
        }

        if (selectedItemId != NO_SELECTED_ITEM) {
            bottomNav.setSelectedItemId(selectedItemId);
        } else {
            for (int i = 0; i < bottomNav.getMenu().size(); i++) {
                bottomNav.getMenu().getItem(i).setChecked(false);
            }
        }

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == selectedItemId && isCurrentActivity(id)) {
                return true;
            } else if (id == R.id.nav_home) {
                navigateToHome();
                return true;
            } else if (id == R.id.nav_account) {
                navigateToAccount();
                return true;
            } else if (id == R.id.nav_settings) {
                navigateToSettings();
                return true;
            }
            return false;
        });
    }

    protected void setupBottomNav() {
        setupBottomNav(NO_SELECTED_ITEM);
    }

    protected void navigateToHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }

    protected void navigateToAccount() {
        Intent intent = new Intent(this, ProfileActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }

    protected void navigateToSettings() {
        Intent intent = new Intent(this, SettingsActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }

    private boolean isCurrentActivity(int navItemId) {
        if (navItemId == R.id.nav_home && this instanceof HomeActivity) {
            return true;
        }
        if (navItemId == R.id.nav_account && this instanceof ProfileActivity) {
            return true;
        }
        return navItemId == R.id.nav_settings && this instanceof SettingsActivity;
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        float scale = new SettingsManager(newBase).getFontScale();

        Configuration config = new Configuration(newBase.getResources().getConfiguration());
        config.fontScale = scale;

        if (AppCompatDelegate.getApplicationLocales().isEmpty()) {
            Locale faLocale = new Locale("fa");
            Locale.setDefault(faLocale);
            config.setLocale(faLocale);
            config.setLayoutDirection(faLocale);
        }

        super.attachBaseContext(newBase.createConfigurationContext(config));
    }

    private void applyLayoutDirection(Context context) {
        Locale currentLocale = getEffectiveLocale(context);
        boolean isPersian = currentLocale != null && "fa".equals(currentLocale.getLanguage());
        int direction = isPersian ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR;

        getWindow().getDecorView().setLayoutDirection(direction);
    }

    private Locale getEffectiveLocale(Context context) {
        LocaleListCompat appLocales = AppCompatDelegate.getApplicationLocales();
        if (!appLocales.isEmpty()) {
            return appLocales.get(0);
        }
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    protected void initSideMenu() {
        layoutSideMenu = findViewById(R.id.layoutSideMenu);
        viewMenuBackdrop = findViewById(R.id.viewMenuBackdrop);
        if (layoutSideMenu == null || viewMenuBackdrop == null) {
            return;
        }

        layoutSideMenu.post(() -> {
            if (!isSideMenuOpen) {
                layoutSideMenu.setTranslationX(getClosedMenuTranslationX(layoutSideMenu.getWidth()));
            }
        });

        View btnClose = findViewById(R.id.btnCloseMenu);
        if (btnClose != null) {
            btnClose.setOnClickListener(v -> closeSideMenu());
        }

        viewMenuBackdrop.setOnClickListener(v -> closeSideMenu());

        applySideMenuBackground();

        View itemHome = findViewById(R.id.itemMenuHome);
        if (itemHome != null) {
            itemHome.setOnClickListener(v -> {
                closeSideMenu();
                onSideMenuHomeClicked();
            });
        }

        View itemPastConferences = findViewById(R.id.itemMenuPastConferences);
        if (itemPastConferences != null) {
            itemPastConferences.setOnClickListener(v -> {
                closeSideMenu();
                onSideMenuPastConferencesClicked();
            });
        }

        View itemPastAnnouncements = findViewById(R.id.itemMenuPastAnnouncements);
        if (itemPastAnnouncements != null) {
            itemPastAnnouncements.setOnClickListener(v -> {
                closeSideMenu();
                onSideMenuPastAnnouncementsClicked();
            });
        }
    }

    protected void openSideMenu() {
        if (layoutSideMenu == null || viewMenuBackdrop == null) {
            initSideMenu();
        }
        if (layoutSideMenu == null || viewMenuBackdrop == null) {
            return;
        }

        isSideMenuOpen = true;
        if (sideMenuBackCallback != null) {
            sideMenuBackCallback.setEnabled(true);
        }

        viewMenuBackdrop.setVisibility(View.VISIBLE);
        viewMenuBackdrop.animate()
                .alpha(1f)
                .setDuration(SIDE_MENU_ANIM_DURATION)
                .start();

        int menuWidth = layoutSideMenu.getWidth();
        if (menuWidth == 0) {
            layoutSideMenu.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
            menuWidth = layoutSideMenu.getMeasuredWidth();
        }

        layoutSideMenu.setVisibility(View.VISIBLE);
        layoutSideMenu.setTranslationX(getClosedMenuTranslationX(menuWidth));
        layoutSideMenu.animate()
                .translationX(0f)
                .setDuration(SIDE_MENU_ANIM_DURATION)
                .withEndAction(null)
                .start();
    }

    protected void closeSideMenu() {
        if (layoutSideMenu == null || viewMenuBackdrop == null) {
            return;
        }

        isSideMenuOpen = false;

        int menuWidth = layoutSideMenu.getWidth();
        if (menuWidth == 0) {
            menuWidth = layoutSideMenu.getMeasuredWidth();
        }
        float closedTranslationX = getClosedMenuTranslationX(menuWidth);

        viewMenuBackdrop.animate()
                .alpha(0f)
                .setDuration(SIDE_MENU_ANIM_DURATION)
                .withEndAction(() -> viewMenuBackdrop.setVisibility(View.GONE))
                .start();

        layoutSideMenu.animate()
                .translationX(closedTranslationX)
                .setDuration(SIDE_MENU_ANIM_DURATION)
                .withEndAction(() -> layoutSideMenu.setVisibility(View.GONE))
                .start();
    }

    protected void onSideMenuHomeClicked() {
        if (!(this instanceof HomeActivity)) {
            navigateToHome();
        }
    }

    protected void onSideMenuPastConferencesClicked() { } //TODO

    protected void onSideMenuPastAnnouncementsClicked() { } //TODO

    private boolean isRtlLayout() {
        View decorView = getWindow() != null ? getWindow().getDecorView() : null;
        if (decorView != null) {
            return decorView.getLayoutDirection() == View.LAYOUT_DIRECTION_RTL;
        }
        return getResources().getConfiguration().getLayoutDirection() == View.LAYOUT_DIRECTION_RTL;
    }

    private float getClosedMenuTranslationX(int menuWidth) {
        return isRtlLayout() ? menuWidth : -menuWidth;
    }

    private void applySideMenuBackground() {
        if (layoutSideMenu == null) {
            return;
        }

        float radiusPx = 30f * getResources().getDisplayMetrics().density;
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.RECTANGLE);
        drawable.setColor(ContextCompat.getColor(this, R.color.white));

        if (isRtlLayout()) {
            drawable.setCornerRadii(new float[]{
                    radiusPx, radiusPx,
                    0f, 0f,
                    0f, 0f,
                    0f, 0f
            });
        } else {
            drawable.setCornerRadii(new float[]{
                    0f, 0f,
                    radiusPx, radiusPx,
                    0f, 0f,
                    0f, 0f
            });
        }

        layoutSideMenu.setBackground(drawable);
    }
}