package ir.shariaty.myjava;

import android.os.Bundle;

public class FirstRequestActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_request);

        setupHeader(false, true, true);
        setHeaderBackground(R.color.primary_dark);
        setupBottomNav(R.id.nav_home);
    }
}