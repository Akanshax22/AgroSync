package com.example.agrosync_practice;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText editTextRecoveryEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout._forgot_password);

        editTextRecoveryEmail = findViewById(R.id.editTextRecoveryEmail);
        Button btnRecoverPassword = findViewById(R.id.btnRecoverPassword);

        btnRecoverPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String recoveryEmail = editTextRecoveryEmail.getText().toString().trim();

                if (isValidEmail(recoveryEmail)) {
                    // Perform password recovery logic (e.g., send recovery email)
                    // For now, display a toast indicating recovery process initiated
                    Toast.makeText(ForgotPasswordActivity.this, "Password reset succesfully", Toast.LENGTH_SHORT).show();
                    // You might want to add logic here to send a recovery email or navigate to a new page
                    finish(); // Close the forgot password activity
                } else {
                    Toast.makeText(ForgotPasswordActivity.this, "Invalid Email Address", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private boolean isValidEmail(String target) {
        return !TextUtils.isEmpty(target) && android.util.Patterns.EMAIL_ADDRESS.matcher(target).matches();
    }
}
