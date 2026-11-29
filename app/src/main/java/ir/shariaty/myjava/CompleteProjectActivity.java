package ir.shariaty.myjava;

import android.content.Intent;
import android.os.Bundle;

public class CompleteProjectActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complete_project);

        setupHeader(false, true, true);
        setHeaderBackground(R.color.primary_dark);
        setupBottomNav(R.id.nav_home);


        findViewById(R.id.btnComplete).setOnClickListener(v ->
                startActivity(new Intent(CompleteProjectActivity.this, ProjectSpecificationActivity.class)));
    }
}