package personal.projects.blogapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputLayout;

public class SetupActivity extends AppCompatActivity {

    private TextInputLayout profileNameLayout;
    private TextInputLayout professionLayout;
    private TextInputLayout profileMessageLayout;
    private Button saveBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_signup);

        profileNameLayout = findViewById(R.id.profileFullNameLayout);
        professionLayout = findViewById(R.id.profileProfessionLayout);
        profileMessageLayout = findViewById(R.id.profileMessageLayout);
        saveBtn = findViewById(R.id.saveButton);

        saveBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                    SetupActivity.this.onSaveClick();
                    finish();
            }

        });

    }

    public void onSaveClick() {

        final String EXTRA_PROFILE_NAME = "extra_profile_name";
        final String EXTRA_PROFESSION = "extra_profession";
        final String EXTRA_PROFILE_MESSAGE = "extra_profile_message";

        Intent intent = new Intent(SetupActivity.this, DetailsActivity.class);


        if(profileNameLayout.getEditText() != null) {
            String profileName = profileNameLayout.getEditText().getText().toString();
            intent.putExtra(EXTRA_PROFILE_NAME, profileName);
        } else {
            profileNameLayout.setError("Please enter your full name");
        }

        if(professionLayout.getEditText() != null) {
            String profession = professionLayout.getEditText().getText().toString();
            intent.putExtra(EXTRA_PROFESSION, profession);
        } else {
            professionLayout.setError("Please enter your profession");
        }

        if(profileMessageLayout.getEditText() != null) {
            String profileMessage = profileMessageLayout.getEditText().getText().toString();
            intent.putExtra(EXTRA_PROFILE_MESSAGE, profileMessage);
        } else {
            profileMessageLayout.setError("Please enter your message");
        }

    }


}
