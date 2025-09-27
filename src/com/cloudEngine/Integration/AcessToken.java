package com.cloudEngine.Integration;


import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;


import org.json.JSONObject;

public class AcessToken {



    public static String fetchAccessToken(String CLIENT_ID,String CLIENT_SECRET,String REDIRECT_URI,String AUTHORIZATION_CODE) throws Exception {
        String url = "https://api.dropboxapi.com/oauth2/token";

        String urlParameters = "code=" + URLEncoder.encode(AUTHORIZATION_CODE, "UTF-8") +
                "&grant_type=authorization_code" +
                "&client_id=" + URLEncoder.encode(CLIENT_ID, "UTF-8") +
                "&client_secret=" + URLEncoder.encode(CLIENT_SECRET, "UTF-8") +
                "&redirect_uri=" + URLEncoder.encode(REDIRECT_URI, "UTF-8");

        byte[] postData = urlParameters.getBytes("UTF-8");

        // Make HTTP POST request
        URL obj = new URL(url);
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
        con.setRequestMethod("POST");
        con.setDoOutput(true);
        con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

        try (DataOutputStream wr = new DataOutputStream(con.getOutputStream())) {
            wr.write(postData);
        }

        int responseCode = con.getResponseCode();
//        System.out.println("Response Code: " + responseCode);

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
        br.close();

        String responseBody = response.toString();
        System.out.println(responseBody);
        
        JSONObject jsonObject = new JSONObject(responseBody);

        String accessToken = jsonObject.getString("access_token");     
        
        return accessToken;
        
            
      

           

    }
    
    
    
   


}
