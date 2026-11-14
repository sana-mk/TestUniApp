package ir.shariaty.myjava;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import ir.shariaty.myjava.api.ApiService;
import ir.shariaty.myjava.api.RetrofitClient;
import ir.shariaty.myjava.model.ProfileModels;
import ir.shariaty.myjava.utils.TokenManager;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileActivity extends BaseActivity {

    private ImageView imageProfile;
    private TextView textFullName, textUsername;
    private Button btnLogout;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        setupHeader(true, false, false);
        setupBottomNav(R.id.nav_account);

        imageProfile = findViewById(R.id.imageView_profile);
        textFullName = findViewById(R.id.textView_full_name);
        textUsername = findViewById(R.id.textView_username);
        btnLogout    = findViewById(R.id.button_logout);

        apiService = RetrofitClient.getInstance(this).getApiService();

        setupClicks();

        loadProfile();
        loadProfilePicture();
    }

    private void setupClicks() {
        findViewById(R.id.button_edit_profile).setOnClickListener(v ->
                Toast.makeText(this, "ویرایش ", Toast.LENGTH_SHORT).show());

        findViewById(R.id.textView_manage_password).setOnClickListener(v ->
                Toast.makeText(this, "مدیریت رمز عبور", Toast.LENGTH_SHORT).show());

        findViewById(R.id.textView_action_log).setOnClickListener(v ->
                Toast.makeText(this, "لاگ اقدامات", Toast.LENGTH_SHORT).show());

        btnLogout.setOnClickListener(v -> logout());
    }

    private void logout() {
        btnLogout.setEnabled(false);

        apiService.logOut().enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call,
                                   @NonNull Response<ResponseBody> response) {
                executeLocalLogout();
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
                executeLocalLogout();
            }
        });
    }

    private void executeLocalLogout() {
        new TokenManager(this).clearToken();

        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void loadProfile() {
        apiService.getCurrentUserProfile().enqueue(
                new Callback<>() {

                    @Override
                    public void onResponse(@NonNull Call<ProfileModels.ProfileApiResponse> call,
                                           @NonNull Response<ProfileModels.ProfileApiResponse> response) {

                        if (isFinishing() || isDestroyed()) return;

                        if (response.isSuccessful() && response.body() != null
                                && response.body().getResult() != null) {

                            ProfileModels.ProfileApiResponse.Result r = response.body().getResult();
                            String name = r.getName() != null ? r.getName() : "";
                            String surname = r.getSurname() != null ? r.getSurname() : "";
                            String fullName = (name + " " + surname).trim();

                            textFullName.setText(fullName.isEmpty() ? "-" : fullName);
                            textUsername.setText(r.getUserName() != null ? r.getUserName() : "-");
                        } else {
                            Toast.makeText(ProfileActivity.this,
                                    "خطا در دریافت اطلاعات کاربر", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<ProfileModels.ProfileApiResponse> call,
                                          @NonNull Throwable t) {
                        if (isFinishing() || isDestroyed()) return;
                        Toast.makeText(ProfileActivity.this, "خطای شبکه", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void loadProfilePicture() {
        apiService.getProfilePicture().enqueue(
                new Callback<>() {

                    @Override
                    public void onResponse(@NonNull Call<ProfileModels.ProfilePictureApiResponse> call,
                                           @NonNull Response<ProfileModels.ProfilePictureApiResponse> response) {

                        if (isFinishing() || isDestroyed()) return;

                        if (!response.isSuccessful() || response.body() == null
                                || response.body().getResult() == null) {
                            android.util.Log.w("PROFILE", "Picture response invalid, code=" + response.code());
                            return;   // عکس پیش‌ فرض میماند
                        }

                        String base64 = response.body().getResult().getProfilePicture();
                        if (base64 == null || base64.isEmpty()) {
                            return;   // کاربر عکس ندارد
                        }

                        if (base64.contains(",")) {
                            base64 = base64.split(",")[1];
                        }

                        try {
                            byte[] bytes = Base64.decode(base64, Base64.DEFAULT);
                            Bitmap bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                            if (bitmap != null) {
                                imageProfile.setImageBitmap(bitmap);
                            } else {
                                android.util.Log.w("PROFILE", "decode failed: not a valid image");
                            }
                        } catch (IllegalArgumentException e) {
                            android.util.Log.w("PROFILE", "Invalid base64", e);
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<ProfileModels.ProfilePictureApiResponse> call,
                                          @NonNull Throwable t) {
                        android.util.Log.e("PROFILE", "Picture request failed", t);
                    }
                });
    }
}