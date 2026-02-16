package com.example.odkrywanie;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import android.widget.Switch;

public class MainActivity extends AppCompatActivity {

    EditText etPassword;
    Switch swShow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPassword = findViewById(R.id.etPassword);
        swShow = findViewById(R.id.swShow);

        swShow.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                etPassword.setTransformationMethod(
                        HideReturnsTransformationMethod.getInstance());
            } else {
                etPassword.setTransformationMethod(
                        PasswordTransformationMethod.getInstance());
            }
        });
    }
}
