package com.example.tvshowbrowser;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ShowDisplayActivity extends AppCompatActivity {
TextView textView;
ScrollView scrollView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_display);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        scrollView = findViewById(R.id.layoutFullResult);
        try {
            Intent intent = getIntent();
            Show s = (Show)intent.getSerializableExtra("show");
            if(s == null) {
                //Teksts informujacy o bledzie ze wczytaniem filmu
                return;
            }
            scrollView.removeAllViews();
            scrollView.addView(s.renderFull(ShowDisplayActivity.this));
        } catch (Exception ex) {
            textView.setText(ex.getMessage());
        }
    }
}