package com.example.agrosync_practice;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NextActivity extends AppCompatActivity {

    private EditText editTextEmail, editTextPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_next);

        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = editTextEmail.getText().toString().trim();
                String password = editTextPassword.getText().toString().trim();

                if (isValidEmail(email)) {
                    if (isValidPassword(password)) {
                        // For now, display a toast indicating successful login
                        Intent intent = new Intent(NextActivity.this, MenuActivity.class);
                        Toast.makeText(NextActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

                        startActivity(intent);
                        finish(); // Close the current activity
                    } else {
                        Toast.makeText(NextActivity.this, "Invalid Password", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(NextActivity.this, "Invalid Email Address or Password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Set up clickable "Forgot Password" link
        TextView textViewForgotPassword = findViewById(R.id.textViewForgotPassword);
        makeTextViewClickable(textViewForgotPassword, "Forgot Password?", new ClickableSpan() {
            @Override
            public void onClick(View widget) {
                // Handle the click, start the ForgotPasswordActivity
                Intent forgotPasswordIntent = new Intent(NextActivity.this, ForgotPasswordActivity.class);
                startActivity(forgotPasswordIntent);
            }
        });

        // Set up clickable "Sign Up" link
        TextView textViewSignup = findViewById(R.id.textViewSignup);
        makeTextViewClickable(textViewSignup, "Sign up here", new ClickableSpan() {
            @Override
            public void onClick(View widget) {
                // Handle the click, start the SignupActivity
                Intent signupIntent = new Intent(NextActivity.this, SignupActivity.class);
                startActivity(signupIntent);
            }
        });
    }

    private boolean isValidEmail(CharSequence target) {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(target).matches();
    }

    private boolean isValidPassword(String password) {
        return true;
    }

    private void makeTextViewClickable(TextView textView, String clickableText, ClickableSpan clickableSpan) {
        SpannableString spannableString = new SpannableString(textView.getText());
        int start = textView.getText().toString().indexOf(clickableText);
        int end = start + clickableText.length();

        spannableString.setSpan(clickableSpan, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
