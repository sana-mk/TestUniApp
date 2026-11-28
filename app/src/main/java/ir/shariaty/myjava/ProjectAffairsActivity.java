package ir.shariaty.myjava;

import android.content.Intent;
import android.os.Bundle;

public class ProjectAffairsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_project_affairs);

        setupHeader(false, true, true);
        setHeaderBackground(R.color.primary_dark);
        setupBottomNav(R.id.nav_home);

        findViewById(R.id.btnInitialRequest).setOnClickListener(v ->
                startActivity(new Intent(ProjectAffairsActivity.this, FirstRequestActivity.class)));

        findViewById(R.id.btnProjectForm).setOnClickListener(v ->
                startActivity(new Intent(ProjectAffairsActivity.this, CompleteProjectActivity.class)));
    }
}