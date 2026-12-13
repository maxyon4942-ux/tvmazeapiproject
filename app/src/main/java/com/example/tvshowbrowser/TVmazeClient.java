package com.example.tvshowbrowser;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.Console;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Scanner;

import javax.net.ssl.HttpsURLConnection;

public class TVmazeClient {
    public JSONArray getShowData(String showName) throws UnsupportedEncodingException {
        showName = URLEncoder.encode(showName, "UTF-8");
        String urlString = "https://api.tvmaze.com/search/shows?q=" + showName;

        try {
            //fetch response from api link
            HttpsURLConnection con = fetchApiResponse(urlString);
            if(con == null || con.getResponseCode() != 200) {
                System.out.println("Error: nie mozna polaczyc sie z API");
                return null;
            }

            String response = readApiResponse(con);

            return new JSONArray(response);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static HttpsURLConnection fetchApiResponse(String urlString) {
        try{
            URL url = new URL(urlString);
            HttpsURLConnection con = (HttpsURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            return con;
        } catch(Exception e) {
            e.printStackTrace();
        }

        //connection failed
        return null;
    }

    private static String readApiResponse(HttpsURLConnection apiCon) throws IOException {
        try{
            StringBuilder result = new StringBuilder();

            Scanner scanner = new Scanner(apiCon.getInputStream());

            while(scanner.hasNext()) {
                result.append(scanner.nextLine());
            }

            scanner.close();

            return result.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
