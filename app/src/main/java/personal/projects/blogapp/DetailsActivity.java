package personal.projects.blogapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class DetailsActivity extends AppCompatActivity {

    private ImageView backButton;
    private TextView textMain;
    private TextView textAuthor;
    private TextView textProfession;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blog_details);

        backButton = findViewById(R.id.backButton);
        textMain = findViewById(R.id.textMain);
        textAuthor = findViewById(R.id.textAuthorName);
        textProfession = findViewById(R.id.textAuthorProfession);

        Intent intent = getIntent();

        textMain.setText(intent.getStringExtra("EXTRA_PROFILE_MESSAGE"));
        textAuthor.setText(intent.getStringExtra("EXTRA_PROFILE_NAME"));
        textProfession.setText(intent.getStringExtra("EXTRA_PROFESSION"));

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //finish is also nice, but I intend to add more functionalities in the future
                DetailsActivity.this.returnToPreviousActivity();
            }
        });

    }

    public void returnToPreviousActivity() {
        finish();
    }

}
