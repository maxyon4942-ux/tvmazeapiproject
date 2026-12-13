package com.example.tvshowbrowser;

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
            s.summary = show.getString("summary");
            parsed.add(s);
        }
        return parsed;
    }
}
