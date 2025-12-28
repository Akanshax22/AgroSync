package com.example.agrosync_practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpRequest {
    public static String executeGet(String urlString) {
        HttpURLConnection urlConnection = null;
        try {
            URL url = new URL(urlString);
            urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setRequestMethod("GET");
            urlConnection.setConnectTimeout(15000); // Set timeout to 15 seconds
            urlConnection.setReadTimeout(15000);

            int responseCode = urlConnection.getResponseCode(); // Get the response code
            if (responseCode == HttpURLConnection.HTTP_OK) { // Check if response is successful
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
                StringBuilder stringBuilder = new StringBuilder();
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    stringBuilder.append(line).append("\n");
                }
                bufferedReader.close();
                return stringBuilder.toString();
            } else {
                System.out.println("HTTP error code: " + responseCode); // Print HTTP error code
                return null; // Return null if response is not OK
            }
        } catch (IOException e) {
            e.printStackTrace(); // Print the full stack trace of the exception
            return null; // Return null on exception
        } finally {
            if (urlConnection != null) {
                urlConnection.disconnect(); // Ensure the connection is closed
            }
        }
    }
}


