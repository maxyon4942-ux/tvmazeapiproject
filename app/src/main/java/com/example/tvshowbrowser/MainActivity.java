package com.example.tvshowbrowser;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    String lastSearchPhrase;
List<Show> lastSearchList;
EditText txtShow;
Button btnSearch;
TextView txtResult;
LinearLayout resultLayout;
Button btnTest;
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
        btnTest = findViewById(R.id.btnTest);

        resultLayout = findViewById(R.id.layoutResult);

        lastSearchList = new ArrayList<>();

        btnTest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtResult.setText("Yay works");
            }
        });

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s = txtShow.getText().toString();
                if(txtShow.getText().toString().isEmpty()) {
                    txtResult.setText("Wprowadź nazwę serialu.");
                    return;
                }

                lastSearchPhrase = s;
                btnSearch.setEnabled(false);
                txtResult.setText("");
                new Thread(() -> {
                    try {
                        TVmazeClient c = new TVmazeClient();
                        JSONArray data = c.getShowData(s);

                        if(data == null) {
                            System.out.println("Connection failed");
                            gettingDataFailed();
                            return;
                        }
                        System.out.println("Connection succesful");

                        if(data.length() <= 0) {
                            gettingDataFailed("Nie znaleziono żadnego serialu.");
                            return;
                        }
                        List<JSONObject> l = new ArrayList<>();

                        for(int i = 0; i < data.length(); i++) {
                            l.add(data.getJSONObject(i));
                        }

                        List<Show> searchedList = Show.parseList(l);
                        if(searchedList == null) gettingDataFailed();
                        lastSearchList = searchedList;

                        runOnUiThread(() -> {
                            txtResult.setText("Pomyślnie wyszukano seriale.");
                            resultLayout.removeAllViews();
                            for(Show show : searchedList) {
                                resultLayout.addView(show.renderSearch(MainActivity.this));
                            }
                            btnSearch.setEnabled(true);
                        });

                    } catch(Exception e) {
                        e.printStackTrace();
                        runOnUiThread(() -> {
                            txtResult.setText("Błąd: " + e.getMessage());
                            btnSearch.setEnabled(true);
                        });
                    }
                }).start();
            }
        });
    }

    private void gettingDataFailed(String message) {
        runOnUiThread(() -> {
            txtResult.setText(message);
            btnSearch.setEnabled(true);
        });
    }

    private void gettingDataFailed() {
        runOnUiThread(() -> {
            txtResult.setText("Wyszukiwanie nie powiodło się.");
            btnSearch.setEnabled(true);
        });
    }
}