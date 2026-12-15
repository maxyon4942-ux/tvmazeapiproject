package com.example.tvshowbrowser;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Show {
    public String name;
    public String type;
    public String language;
    public String[] genres;
    public String[] image;
    public String summary;

    public static List<Show> parseList(List<JSONObject> list) throws JSONException {
        List<Show> parsed = new ArrayList<>();
        for(JSONObject j : list) {
            JSONObject show = j.getJSONObject("show");
            Show s = new Show();
            s.name = show.getString("name");
            s.type = show.getString("type");
            s.language = show.getString("language");

            JSONArray gen = show.getJSONArray("genres");
            s.genres = new String[gen.length()];
            for(int i=0; i < gen.length(); i++) {
                s.genres[i] = (String)gen.get(i);
            }

            s.summary = show.getString("summary");

            JSONObject img = show.getJSONObject("image");
            s.image = new String[]{img.getString("medium"), img.getString("original")};
            parsed.add(s);
        }
        return parsed;
    }
}
