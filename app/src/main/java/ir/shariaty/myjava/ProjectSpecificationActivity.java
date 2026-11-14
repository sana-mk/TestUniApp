package ir.shariaty.myjava;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ViewFlipper;
import androidx.activity.OnBackPressedCallback;

public class ProjectSpecificationActivity extends BaseActivity {

    private ViewFlipper viewFlipper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_specification);

        viewFlipper = findViewById(R.id.viewFlipperProject);

        setupHeader(true, false, false);
        setHeaderTitle("فرم پروژه");
        setupBottomNav();

        setupStepNavigation();
        setupSingleSelectionCheckBoxes();
        setupMultilineScrolls();

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (viewFlipper != null && viewFlipper.getDisplayedChild() > 0) {
                    viewFlipper.showPrevious();
                } else {
                    finish();
                }
            }
        });
    }

    private void setupStepNavigation() {
        findViewById(R.id.btnNextStep0).setOnClickListener(v -> viewFlipper.setDisplayedChild(1));

        findViewById(R.id.btnPrevStep1).setOnClickListener(v -> viewFlipper.setDisplayedChild(0));
        findViewById(R.id.btnNextStep1).setOnClickListener(v -> viewFlipper.setDisplayedChild(2));

        findViewById(R.id.btnPrevStep2).setOnClickListener(v -> viewFlipper.setDisplayedChild(1));
        findViewById(R.id.btnNextStep2).setOnClickListener(v -> viewFlipper.setDisplayedChild(3));

        findViewById(R.id.btnPrevStep3).setOnClickListener(v -> viewFlipper.setDisplayedChild(2));
        findViewById(R.id.btnSubmitProject).setOnClickListener(v -> showSubmissionDialog());
    }

    private void setupSingleSelectionCheckBoxes() {
        bindExclusiveGroup(
                findViewById(R.id.cbContinuous),
                findViewById(R.id.cbNonContinuous),
                findViewById(R.id.cbAssoc)
        );

        bindExclusiveGroup(
                findViewById(R.id.cbSummer),
                findViewById(R.id.cbFirst),
                findViewById(R.id.cbSecond)
        );

        bindExclusiveGroup(
                findViewById(R.id.cbApplied),
                findViewById(R.id.cbConstruction),
                findViewById(R.id.cbResearch)
        );
    }

    private void bindExclusiveGroup(CheckBox... checkBoxes) {
        for (CheckBox current : checkBoxes) {
            if (current == null) continue;
            current.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    for (CheckBox other : checkBoxes) {
                        if (other != null && other != buttonView) {
                            other.setChecked(false);
                        }
                    }
                }
            });
        }
    }

    private void setupMultilineScrolls() {
        enableNestedScroll(findViewById(R.id.etProjectDescription));
        enableNestedScroll(findViewById(R.id.etMainAxis));
        enableNestedScroll(findViewById(R.id.etSubAxes));
        enableNestedScroll(findViewById(R.id.etRequirements));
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

    private void showSubmissionDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_project_notification);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }
        dialog.show();
    }
}