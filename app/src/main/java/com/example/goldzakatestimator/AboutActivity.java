package com.example.goldzakatestimator;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Set the specific Title Bar name for this screen
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("About Developer");
        }

        TextView tvGithubLink = findViewById(R.id.tvGithubLink);

        tvGithubLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String githubUrl = "https://github.com/AdibTyphoon/GoldZakatEstimatorr.git";
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(githubUrl));
                startActivity(browserIntent);
            }
        });
    }
}