package ir.shariaty.myjava;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ResetPasswordActivity extends BaseActivity {

    private EditText etSmsCode;
    private EditText etNewPassword;
    private EditText etConfirmPassword;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        setupHeader(true, false, false);

        etSmsCode = findViewById(R.id.et_sms_code);
        etNewPassword = findViewById(R.id.et_new_password);
        etConfirmPassword = findViewById(R.id.et_confirm_password);
        btnConfirm = findViewById(R.id.btn_confirm);

        btnConfirm.setOnClickListener(v -> handlePasswordReset());
    }

    private void handlePasswordReset() {
        String smsCode = etSmsCode.getText().toString().trim();
        String newPass = etNewPassword.getText().toString().trim();
        String confirmPass = etConfirmPassword.getText().toString().trim();

        if (smsCode.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
            Toast.makeText(this, "لطفاً همه فیلدها را پر کنید", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newPass.equals(confirmPass)) {
            Toast.makeText(this, "رمز عبور و تأییدیه با هم مطابقت ندارند!", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "رمز عبور با موفقیت تغییر کرد", Toast.LENGTH_LONG).show();
        finish();
    }
}