package personal.projects.blogapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button logoutButton;

    private ProgressBar progressBar;

    private BlogPreferences preferences;

    private Button toDetailActivityButton;

    private Button toSetupActivityButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        logoutButton = findViewById(R.id.logoutButton);
        progressBar = findViewById(R.id.progressBarMain);
        preferences = new BlogPreferences(this);
        toDetailActivityButton = findViewById(R.id.toDetailsActivityButton);
        toSetupActivityButton = findViewById(R.id.toSetupActivityButton);

        toDetailActivityButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                MainActivity.this.startDetailScreen();
            }
        });

        toSetupActivityButton.setOnClickListener(new View.OnClickListener () {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SetupActivity.class);
                startActivity(intent);
                finish();
            }
        });

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MainActivity.this.onLogoutClick();
            }
        });
    }

    private void onLogoutClick() {
            Handler handler = new Handler();
            handler.postDelayed(() -> {
                startLoginActivity();
            }, 2000);

        progressBar.setVisibility(View.VISIBLE);
        logoutButton.setVisibility(View.INVISIBLE);
            }

    private void startLoginActivity() {
        preferences.setIsLoggedOut();

        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish();

    }

    private void startDetailScreen() {
        Intent intent = new Intent(this, DetailsActivity.class);
        startActivity(intent);
        finish();
    }
}