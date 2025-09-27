package com.cloudEngine.Integration;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;


///Author :-  Ravi Teja ////
///Modefied on :-    //////

public class FetchTeamInfo {


  

    public static String  fetchTeamInfo( String ACCESS_TOKEN,String url) throws Exception {

        URL obj = new URL(url);
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Authorization", "Bearer " + ACCESS_TOKEN);
        int responseCode = con.getResponseCode();
        System.out.println("Response Code: " + responseCode);

        BufferedReader br;
        if (responseCode >= 200 && responseCode < 300) {
            br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
        } else {
            br = new BufferedReader(new InputStreamReader(con.getErrorStream(), "utf-8"));
        }

        StringBuilder response = new StringBuilder();
        String responseLine;

        while ((responseLine = br.readLine()) != null) {
            response.append(responseLine.trim());
        }

//        System.out.println("Response Body:");
//        System.out.println(response.toString());
		return response.toString();
    }
}
