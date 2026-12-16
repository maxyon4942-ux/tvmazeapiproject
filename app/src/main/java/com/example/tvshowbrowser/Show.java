package com.example.tvshowbrowser;

import static android.view.View.TEXT_ALIGNMENT_CENTER;
import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Show implements Serializable {
    public String name;
    public String type;
    public String language;
    public String[] genres;
    public String[] image;
    public String summary;

    public LinearLayout renderFull(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        layout.setOrientation(VERTICAL);

        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 800));
        //add top margin 20

        if(this.image != null) {
            Picasso.get().load(this.image[1])
                    .placeholder(R.drawable.notloaded)
                    .error(R.drawable.notloaded)
                    .into(imageView);
        } else {
            imageView.setImageResource(R.drawable.notloaded);
        }

        TextView txtName = new TextView(context);
        txtName.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        txtName.setText(this.name);
        txtName.setTextSize(40);
        txtName.setGravity(TEXT_ALIGNMENT_CENTER);

        TextView t = new TextView(context);
        t.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        t.setText("Opis:");
        t.setTextSize(20);

        TextView txtDesc = new TextView(context);
        txtDesc.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        //add left and right margin 20
        txtDesc.setText(this.summary);

        layout.addView(imageView);
        layout.addView(txtName);
        layout.addView(t);
        layout.addView(txtDesc);
        return layout;
    }
    public LinearLayout renderSearch(Context context) {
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

        Button button = getButton(context);

        layout.addView(imageView);
        layout.addView(textView);
        layout.addView(button);
        return layout;
    }

    @NonNull
    private Button getButton(Context context) {
        Button button = new Button(context);
        button.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 2));
        button.setText(">");
        button.setTextSize(20);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, ShowDisplayActivity.class);
                intent.putExtra("show", Show.this);
                context.startActivity(intent);
            }
        });
        return button;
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
