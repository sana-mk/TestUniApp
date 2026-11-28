package ir.shariaty.myjava;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.activity.OnBackPressedCallback;
import android.content.Intent;

public class HomeActivity extends BaseActivity {

    private static final long MENU_ANIM_DURATION = 220L;

    private LinearLayout sectionConferences;
    private LinearLayout sectionAnnouncements;
    private LinearLayout layoutSideMenu;
    private View viewMenuBackdrop;
    private boolean isMenuOpen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        setupHeader(false, true, true);
        setHeaderBackground(R.color.primary_dark);
        setupBottomNav(R.id.nav_home);

        bindViews();
        initSideMenuPosition();
        setupMenuInteractions();

        findViewById(R.id.btnProjectAffairs).setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ProjectAffairsActivity.class)));

        setSectionsVisibility(true, true);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (isMenuOpen) {
                    closeSideMenu();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    private void bindViews() {
        sectionConferences = findViewById(R.id.sectionConferences);
        sectionAnnouncements = findViewById(R.id.sectionAnnouncements);
        layoutSideMenu = findViewById(R.id.layoutSideMenu);
        viewMenuBackdrop = findViewById(R.id.viewMenuBackdrop);
    }

    private void initSideMenuPosition() {
        if (layoutSideMenu == null) return;
        layoutSideMenu.post(() -> {
            if (!isMenuOpen) {
                layoutSideMenu.setTranslationX(layoutSideMenu.getWidth());
            }
        });
    }

    private void setupMenuInteractions() {
        findViewById(R.id.btnCloseMenu).setOnClickListener(v -> closeSideMenu());
        viewMenuBackdrop.setOnClickListener(v -> closeSideMenu());

        findViewById(R.id.itemMenuHome).setOnClickListener(v -> {});
        findViewById(R.id.itemMenuPastConferences).setOnClickListener(v -> {});
        findViewById(R.id.itemMenuPastAnnouncements).setOnClickListener(v -> {});
    }

    @Override
    protected void onHeaderMenuClicked() {
        if (isMenuOpen) {
            closeSideMenu();
        } else {
            openSideMenu();
        }
    }

    public void setSectionsVisibility(boolean showConferences, boolean showAnnouncements) {
        if (sectionConferences != null) {
            sectionConferences.setVisibility(showConferences ? View.VISIBLE : View.GONE);
        }
        if (sectionAnnouncements != null) {
            sectionAnnouncements.setVisibility(showAnnouncements ? View.VISIBLE : View.GONE);
        }
    }

    private void openSideMenu() {
        if (layoutSideMenu == null || viewMenuBackdrop == null) return;
        isMenuOpen = true;

        viewMenuBackdrop.setVisibility(View.VISIBLE);
        viewMenuBackdrop.animate()
                .alpha(1f)
                .setDuration(MENU_ANIM_DURATION)
                .start();

        int menuWidth = layoutSideMenu.getWidth();
        if (menuWidth == 0) {
            layoutSideMenu.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
            menuWidth = layoutSideMenu.getMeasuredWidth();
        }

        layoutSideMenu.setVisibility(View.VISIBLE);
        layoutSideMenu.setTranslationX(menuWidth);
        layoutSideMenu.animate()
                .translationX(0f)
                .setDuration(MENU_ANIM_DURATION)
                .withEndAction(null)
                .start();
    }

    private void closeSideMenu() {
        if (layoutSideMenu == null || viewMenuBackdrop == null) return;
        isMenuOpen = false;

        viewMenuBackdrop.animate()
                .alpha(0f)
                .setDuration(MENU_ANIM_DURATION)
                .withEndAction(() -> viewMenuBackdrop.setVisibility(View.GONE))
                .start();

        layoutSideMenu.animate()
                .translationX(layoutSideMenu.getWidth())
                .setDuration(MENU_ANIM_DURATION)
                .withEndAction(() -> layoutSideMenu.setVisibility(View.GONE))
                .start();
    }
}