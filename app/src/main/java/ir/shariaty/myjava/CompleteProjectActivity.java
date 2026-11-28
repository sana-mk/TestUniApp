package ir.shariaty.myjava;

import android.os.Bundle;

public class CompleteProjectActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complete_project);

        setupHeader(true, true, true);
        setHeaderBackground(R.color.primary_dark);
        setupBottomNav(R.id.nav_home);
    }
}