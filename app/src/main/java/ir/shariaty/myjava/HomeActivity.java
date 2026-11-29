package ir.shariaty.myjava;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.content.Intent;

public class HomeActivity extends BaseActivity {
    private LinearLayout sectionConferences;
    private LinearLayout sectionAnnouncements;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        setupHeader(false, true, true);
        setHeaderBackground(R.color.primary_dark);
        setupBottomNav(R.id.nav_home);

        bindViews();

        findViewById(R.id.btnProjectAffairs).setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ProjectAffairsActivity.class)));

        setSectionsVisibility(true, true);
    }

    private void bindViews() {
        sectionConferences = findViewById(R.id.sectionConferences);
        sectionAnnouncements = findViewById(R.id.sectionAnnouncements);
    }

    public void setSectionsVisibility(boolean showConferences, boolean showAnnouncements) {
        if (sectionConferences != null) {
            sectionConferences.setVisibility(showConferences ? View.VISIBLE : View.GONE);
        }
        if (sectionAnnouncements != null) {
            sectionAnnouncements.setVisibility(showAnnouncements ? View.VISIBLE : View.GONE);
        }
    }
}