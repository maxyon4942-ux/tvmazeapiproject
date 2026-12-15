package com.example.tvshowbrowser;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    String lastSearchPhrase;
    List<Show> lastSearchList;
EditText txtShow;
Button btnSearch;
TextView txtResult;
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
        txtShow = findViewById(R.id.txtShow);
        txtResult = findViewById(R.id.txtResult);
        btnSearch = findViewById(R.id.btnSearch);

        lastSearchList = new ArrayList<>();

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s = txtShow.getText().toString();
                lastSearchPhrase = s;
                btnSearch.setEnabled(false);
                new Thread(() -> {
                    try {
                        TVmazeClient c = new TVmazeClient();
                        JSONArray data = c.getShowData(s);

                        if(data != null) {
                            System.out.println("Connection succesful");
                            runOnUiThread(() -> {
                                btnSearch.setEnabled(true);
                            });
                        } else {
                            System.out.println("Connection failed");

                            runOnUiThread(() -> {
                                txtResult.setText("Connection failed");
                                btnSearch.setEnabled(true);
                            });
                            return;
                        }

                        if(data.length() <= 0) return;
                        List<JSONObject> l = new ArrayList<>();

                        for(int i = 0; i < data.length(); i++) {
                            l.add(data.getJSONObject(i));
                        }

                        List<Show> searchedList = Show.parseList(l);
                        lastSearchList = searchedList;

                    } catch(Exception e) {
                        e.printStackTrace();
                        btnSearch.setEnabled(true);
                    }
                }).start();
            }
        });
    }
}