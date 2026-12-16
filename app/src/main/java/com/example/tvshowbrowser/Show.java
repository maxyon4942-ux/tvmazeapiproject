package com.example.tvshowbrowser;

import static android.view.View.TEXT_ALIGNMENT_CENTER;
import static android.widget.LinearLayout.HORIZONTAL;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Show {
    public String name;
    public String type;
    public String language;
    public String[] genres;
    public String[] image;
    public String summary;

    public Show() {
        this.name = "aaa";
        this.type = "typ";
        this.language = "polski";
        this.genres = new String[]{"aaa", "bbb"};
        this.image = new String[]{"https://i.imgur.com/DvpvklR.png", "https://i.imgur.com/DvpvklR.png"};
        summary = "opis";
    }

    public LinearLayout render(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 250));
        layout.setOrientation(HORIZONTAL);
        layout.setPadding(10, 10, 40, 10);

        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 3));
        if(this.image != null) {
            Picasso.get().load(this.image[0])
                    .placeholder(R.drawable.notloaded)
                    .error(R.drawable.notloaded)
                    .into(imageView);
        } else {
            imageView.setImageResource(R.drawable.notloaded);
        }

        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 5));
        textView.setTextSize(20);
        textView.setGravity(TEXT_ALIGNMENT_CENTER);
        textView.setText(this.name);

        Button button = new Button(context);
        button.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 2));
        button.setText(">");
        button.setTextSize(20);

        layout.addView(imageView);
        layout.addView(textView);
        layout.addView(button);
        return layout;
    }

    public static List<Show> parseList(List<JSONObject> list) throws JSONException {
        List<Show> parsed = new ArrayList<>();
        for(JSONObject j : list) {
            JSONObject show = j.optJSONObject("show");
            if(show == null) return null;
            Show s = new Show();
            s.name = show.optString("name");
            s.type = show.optString("type");
            s.language = show.optString("language");

            JSONArray gen = show.optJSONArray("genres");
            if(gen == null) {
                s.genres = null;
            } else {
                s.genres = new String[gen.length()];
                for(int i=0; i < gen.length(); i++) {
                    s.genres[i] = (String)gen.get(i);
                }
            }

            s.summary = show.optString("summary");

            JSONObject img = show.optJSONObject("image");
            if(img == null) {
                s.image = null;
            } else {
                s.image = new String[]{img.optString("medium"), img.optString("original")};
            }
            parsed.add(s);
        }
        return parsed;
    }
}
