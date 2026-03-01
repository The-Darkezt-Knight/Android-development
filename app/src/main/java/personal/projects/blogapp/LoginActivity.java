package personal.projects.blogapp;

import static android.view.View.INVISIBLE;

import android.app.AlertDialog;
import android.app.AppComponentFactory;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout textUsernameLayout;
    private TextInputLayout textPasswordlayout;
    private Button loginButton;

    private ProgressBar progressBar;

    private BlogPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        preferences = new BlogPreferences(this);

        if(preferences.isLoggedIn()) {
            startMainActivity();
        }

        textUsernameLayout = findViewById(R.id.textUsernameLayout);
        textPasswordlayout = findViewById(R.id.textPasswordLayout);
        loginButton = findViewById(R.id.loginButton);
        progressBar = findViewById(R.id.progressBar);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoginActivity.this.onLoginClick();
            }
        });
    }

    private void onLoginClick() {
        String username = textUsernameLayout.getEditText().getText().toString();
        String password = textPasswordlayout.getEditText().getText().toString();

        ArrayList<String> errorFields = new ArrayList<>();

        if(username.trim().isEmpty()) {
            errorFields.add("username");
        } else {
            if(textUsernameLayout.isErrorEnabled()) {
                textUsernameLayout.setErrorEnabled(false);
            }
        }

        if(password.trim().isEmpty()) {
            errorFields.add("password");
        }else {
            if(textPasswordlayout.isErrorEnabled()) {
                textPasswordlayout.setErrorEnabled(false);
            }
        }

            if(!errorFields.isEmpty()) {
                for (String error: errorFields
                     ) {
                    if(error.equals("username")) {
                        textUsernameLayout.setError("Username cannot be empty");
                    }

                    if(error.equals("password")) {
                        textPasswordlayout.setError("Password cannot be empty");
                    }
                }
                return;
            }


        if(!username.equals("admin") || !password.equals("admin")) {
            showErrorDialog();

            username = "";
            password = "";

            textUsernameLayout.getEditText().setText(username);
            textPasswordlayout.getEditText().setText(password);

            return;
        }

        performLogin();
    }

    private void performLogin() {
        preferences.setIsLoggedIn();

        textUsernameLayout.setEnabled(false);
        textPasswordlayout.setEnabled(false);
        loginButton.setVisibility(View.INVISIBLE);
        progressBar.setVisibility(View.VISIBLE);

        showSuccessDialog();

        startMainActivity();
    }

    private void showErrorDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Login Failed")
                .setMessage("Username or password is not correct. Please try again.")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void showSuccessDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Login Successful")
                .setMessage("You have successfully logged in.")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void startMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
