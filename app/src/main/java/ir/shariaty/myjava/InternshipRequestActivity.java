package ir.shariaty.myjava;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.ViewFlipper;
import androidx.activity.OnBackPressedCallback;

public class InternshipRequestActivity extends BaseActivity {

    private ViewFlipper viewFlipper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_internship_request1);

        viewFlipper = findViewById(R.id.viewFlipperInternship);

        setupBottomNav();
        setupHeader(v -> handleBackNavigation());
        setHeaderTitle("فرم درخواست کارآموزی");

        findViewById(R.id.button_next_step1).setOnClickListener(v -> {
            viewFlipper.setDisplayedChild(1);
        });

        findViewById(R.id.button_previous).setOnClickListener(v -> {
            viewFlipper.setDisplayedChild(0);
        });

        findViewById(R.id.button_next_step2).setOnClickListener(v ->
                Toast.makeText(this, "مرحله بعد", Toast.LENGTH_SHORT).show());

        enableNestedScroll(findViewById(R.id.editText_address));
        enableNestedScroll(findViewById(R.id.editText_workplace_address));

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                handleBackNavigation();
            }
        });
    }

    private void handleBackNavigation() {
        if (viewFlipper != null && viewFlipper.getDisplayedChild() > 0) {
            viewFlipper.showPrevious();
        } else {
            finish();
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private void enableNestedScroll(EditText editText) {
        if (editText == null) return;
        editText.setOnTouchListener((v, event) -> {
            v.getParent().requestDisallowInterceptTouchEvent(true);
            int action = event.getAction() & MotionEvent.ACTION_MASK;
            if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                v.getParent().requestDisallowInterceptTouchEvent(false);
            }
            return false;
        });
    }
}