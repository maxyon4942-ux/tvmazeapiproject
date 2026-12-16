package com.example.tvshowbrowser;

import static android.view.View.TEXT_ALIGNMENT_CENTER;
import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Parcelable;
import android.text.Html;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.text.HtmlCompat;

import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Show implements Serializable {
    public String name;
    public String type;
    public String language;
    public String[] genres;
    public String[] image;
    public String summary;
    public double averageRating;

    public LinearLayout renderFull(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        layout.setOrientation(VERTICAL);

        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams imgParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 800);
        imgParams.setMargins(0, 20, 0, 0);
        imageView.setLayoutParams(imgParams);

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
        txtName.setGravity(Gravity.CENTER);

        TextView t = new TextView(context);
        LinearLayout.LayoutParams tparams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tparams.setMargins(50, 0, 50, 0);
        t.setLayoutParams(tparams);
        t.setText(Html.fromHtml("<b>Opis:</b>", HtmlCompat.FROM_HTML_MODE_LEGACY));
        t.setTextSize(25);

        TextView txtDesc = new TextView(context);
        LinearLayout.LayoutParams descParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        descParams.setMargins(50, 0, 50, 0);
        txtDesc.setLayoutParams(descParams);
        txtDesc.setTextSize(18);
        if(Objects.equals(this.summary, "null")) {
            txtDesc.setText("Ten serial nie posiada opisu.");
            txtDesc.setGravity(Gravity.CENTER);
        } else {
            txtDesc.setText(Html.fromHtml(this.summary, HtmlCompat.FROM_HTML_MODE_LEGACY));
        }

        TextView txtRating = new TextView(context);
        txtRating.setLayoutParams(tparams);
        if(Double.isNaN(this.averageRating)) {
            txtRating.setText(Html.fromHtml("<b>Ocena:</b> Brak ocen",HtmlCompat.FROM_HTML_MODE_LEGACY));
        } else {
            txtRating.setText(Html.fromHtml("<b>Ocena:</b> " + this.averageRating, HtmlCompat.FROM_HTML_MODE_LEGACY));
        }
        txtRating.setTextSize(25);

        TextView txtType = new TextView(context);
        txtType.setLayoutParams(tparams);
        txtType.setText(Html.fromHtml("<b>Typ:</b> " + this.type, HtmlCompat.FROM_HTML_MODE_LEGACY));
        txtType.setTextSize(25);

        TextView txtGenres = new TextView(context);
        txtGenres.setLayoutParams(tparams);
        if(String.join(", ", this.genres).isEmpty()){
            txtGenres.setText(Html.fromHtml("<b>Gatunki:</b> Brak podanych gatunków", HtmlCompat.FROM_HTML_MODE_LEGACY));
        } else {
            txtGenres.setText(Html.fromHtml("<b>Gatunki:</b> " + String.join(", ", this.genres), HtmlCompat.FROM_HTML_MODE_LEGACY));
        }
        txtGenres.setTextSize(25);

        TextView txtLanguage = new TextView(context);
        txtLanguage.setLayoutParams(tparams);
        txtLanguage.setText(Html.fromHtml("<b>Język:</b> " + this.language, HtmlCompat.FROM_HTML_MODE_LEGACY));
        txtLanguage.setTextSize(25);

        layout.addView(imageView);
        layout.addView(txtName);
        layout.addView(t);
        layout.addView(txtDesc);
        layout.addView(txtRating);
        layout.addView(txtType);
        layout.addView(txtGenres);
        layout.addView(txtLanguage);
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
        textView.setTypeface(null ,Typeface.BOLD);
        textView.setGravity(Gravity.CENTER);
        textView.setText(this.name);

        Button button = new Button(context);
        button.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 2));
        button.setText(">");
        button.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00000000")));
        button.setTextColor(ColorStateList.valueOf(Color.parseColor("#2563EB")));
        button.setTextSize(40);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, ShowDisplayActivity.class);
                intent.putExtra("show", Show.this);
                context.startActivity(intent);
            }
        });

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

            JSONObject rating = show.optJSONObject("rating");
            if(rating == null) {
                s.averageRating = (Double)null;
            } else {
                s.averageRating = rating.optDouble("average");
            }

            parsed.add(s);
        }
        return parsed;
    }
}
