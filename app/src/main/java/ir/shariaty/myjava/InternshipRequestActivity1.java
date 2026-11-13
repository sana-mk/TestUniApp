package ir.shariaty.myjava;
import android.os.Bundle;
import android.widget.Toast;
import android.content.Intent;
import android.widget.EditText;
import android.view.MotionEvent;

public class InternshipRequestActivity1 extends BaseActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_internship_request1);

        setupBottomNav();
        setupHeader(true,false,false);
        setHeaderTitle("فرم درخواست کارآموزی");
        findViewById(R.id.button_next).setOnClickListener(v ->
                startActivity(new Intent(this, InternshipRequestActivity2.class)));


        EditText addressEditText = findViewById(R.id.editText_address);

        addressEditText.setOnTouchListener((v, event) -> {
            if (v.getId() == R.id.editText_address) {
                v.getParent().requestDisallowInterceptTouchEvent(true);

                if (event.getAction() == MotionEvent.ACTION_UP) {
                    v.getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            return false;
        });
    }
}
