package ir.shariaty.myjava;

import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;


public abstract class BaseActivity extends AppCompatActivity {

//    protected void setupHeader(boolean showBack) {
//        View headerView = findViewById(R.id.headerView);
//        if (headerView == null) return;
//
//        View btnBack = headerView.findViewById(R.id.btnBack);
//        if (btnBack == null) return;
//
//        if (showBack) {
//            btnBack.setVisibility(View.VISIBLE);
//            btnBack.setOnClickListener(v ->
//                    getOnBackPressedDispatcher().onBackPressed()
//            );
//        } else {
//            btnBack.setVisibility(View.GONE);
//        }
//    }
//
//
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
                // اگر برای منو اکشن خاصی مد نظر است، اینجا بنویسید
                btnMenu.setOnClickListener(v -> {
                    Toast.makeText(this, "منو کلیک شد", Toast.LENGTH_SHORT).show();
                });
            } else {
                btnMenu.setVisibility(View.GONE);
            }
        }


        if (btnLogout != null) {
            if (showLogout) {
                btnLogout.setVisibility(View.VISIBLE);
                // btnLogout.setOnClickListener(v -> ...);
            } else {
                btnLogout.setVisibility(View.GONE);
            }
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
// Bottom Navigation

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
            }

            else if (id == R.id.nav_home) {

                navigateToHome();
                return true;

            }

            else if (id == R.id.nav_account) {

                navigateToAccount();
                return true;

            }

            else if (id == R.id.nav_settings) {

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
        // بعدا فعال شود زمانی که صفحه خانه ساخته شد
//        Intent intent = new Intent(this, HomeActivity.class);
//
//        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
//                | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//
//        startActivity(intent);

        Toast.makeText(this,
                "خانه",
                Toast.LENGTH_SHORT).show();
    }

    protected void navigateToAccount() {

        // بعدا فعال شود زمانی که صفحه پروفایل ساخته شد
//       Intent intent = new Intent(this, MainActivity.class);
//        startActivity(intent);

        Toast.makeText(this, "پروفایل", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, ProfileActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);

    }

    protected void navigateToSettings() {

        // بعدا فعال شود زمانی که صفحه تنظیمات ساخته شد
        // Intent intent = new Intent(this, SettingsActivity.class);
        // startActivity(intent);

        Toast.makeText(this,
                "تنظیمات",
                Toast.LENGTH_SHORT).show();
    }


    private boolean isCurrentActivity(int navItemId) {

//            if (navItemId == R.id.nav_home &&
//                    this instanceof HomeActivity) {
//                return true;
//            }


    if (navItemId == R.id.nav_account && this instanceof ProfileActivity) {
        return true;
    }
 /*
    if (navItemId == R.id.nav_settings &&
            this instanceof SettingsActivity) {
        return true;
    }
    */

        return false;
    }
}
