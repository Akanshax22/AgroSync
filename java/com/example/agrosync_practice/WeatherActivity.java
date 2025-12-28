//package com.example.agrosync_practice;
//
//import android.annotation.SuppressLint;
//import android.os.AsyncTask;
//import android.os.Bundle;
//import android.util.Log;
//import android.view.View;
//import android.widget.TextView;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import org.json.JSONException;
//import org.json.JSONObject;
//
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.Locale;
//
//public class WeatherActivity extends AppCompatActivity {
//    String CITY = "Delhi";
//
//    String API = "92f3010122ffcae3e93f72627b8318f2";
//
//    TextView addressTxt, updated_atTxt, statusTxt, tempTxt, temp_minTxt, temp_maxTxt, sunriseTxt,
//            sunsetTxt, windTxt, pressureTxt, humidityTxt;
//
//    @SuppressLint("MissingInflatedId")
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_weather);
//
//        addressTxt = findViewById(R.id.address);
//        updated_atTxt = findViewById(R.id.updated_at);
//        statusTxt = findViewById(R.id.status);
//        tempTxt = findViewById(R.id.temp);
//        temp_minTxt = findViewById(R.id.temp_min);
//        temp_maxTxt = findViewById(R.id.temp_max);
//        sunriseTxt = findViewById(R.id.sunrise);
//        sunsetTxt = findViewById(R.id.sunset);
//        windTxt = findViewById(R.id.wind);
//        pressureTxt = findViewById(R.id.pressure);
//        humidityTxt = findViewById(R.id.humidity);
//
//        new weatherTask().execute();
//
//    }
//
//    class weatherTask extends AsyncTask<String, Void, String> {
//
//        @Override
//        protected void onPreExecute() {
//            super.onPreExecute();
//
//            /* Showing the ProgressBar, Making the main design GONE */
//            findViewById(R.id.loader).setVisibility(View.VISIBLE);
//            findViewById(R.id.mainContainer).setVisibility(View.GONE);
//            findViewById(R.id.errorText).setVisibility(View.GONE);
//        }
//
//        protected String doInBackground(String... args) {
//
//            System.out.println(HttpRequest.executeGet("https://api.openweathermap.org/data/2.5/weather?q=delhi&appid=92f3010122ffcae3e93f72627b8318f2"));
//            String response = HttpRequest.executeGet("https://api.openweathermap.org/data/2.5/weather?q="+ CITY +"&appid=92f3010122ffcae3e93f72627b8318f2");
//            return (response);
//        }
//
//        @Override
//        protected void onPostExecute(String result) {
//
//            super.onPostExecute(result);
//            if(result!=null){
//                try {
//                    JSONObject jsonObj = new JSONObject(result);
//
//                    JSONObject main = jsonObj.getJSONObject("main");
//                    JSONObject sys = jsonObj.getJSONObject("sys");
//                    JSONObject wind = jsonObj.getJSONObject("wind");
//                    JSONObject weather = jsonObj.getJSONArray("weather").getJSONObject(0);
//
//                    Long updatedAt = jsonObj.getLong("dt");
//                    String updatedAtText = "Updated at: " + new SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.ENGLISH).format(new Date(updatedAt * 1000));
//                    String temp = main.getString("temp") + "°C";
//                    String tempMin = "Min Temp: " + main.getString("temp_min") + "°C";
//                    String tempMax = "Max Temp: " + main.getString("temp_max") + "°C";
//                    String pressure = main.getString("pressure");
//                    String humidity = main.getString("humidity");
//
//                    Long sunrise = sys.getLong("sunrise");
//                    Long sunset = sys.getLong("sunset");
//                    String windSpeed = wind.getString("speed");
//                    String weatherDescription = weather.getString("description");
//
//                    String address = jsonObj.getString("name") + ", " + sys.getString("country");
//
//
//                    /* Populating extracted data into our views */
//                    addressTxt.setText(address);
//                    updated_atTxt.setText(updatedAtText);
//                    statusTxt.setText(weatherDescription.toUpperCase());
//                    tempTxt.setText(temp);
//                    temp_minTxt.setText(tempMin);
//                    temp_maxTxt.setText(tempMax);
//                    sunriseTxt.setText(new SimpleDateFormat("hh:mm a", Locale.ENGLISH).format(new Date(sunrise * 1000)));
//                    sunsetTxt.setText(new SimpleDateFormat("hh:mm a", Locale.ENGLISH).format(new Date(sunset * 1000)));
//                    windTxt.setText(windSpeed);
//                    pressureTxt.setText(pressure);
//                    humidityTxt.setText(humidity);
//
//                    /* Views populated, Hiding the loader, Showing the main design */
//                    findViewById(R.id.loader).setVisibility(View.GONE);
//                    findViewById(R.id.mainContainer).setVisibility(View.VISIBLE);
//
//
//                } catch (JSONException e) {
//                    findViewById(R.id.loader).setVisibility(View.GONE);
//                    findViewById(R.id.errorText).setVisibility(View.VISIBLE);
//                }
//            }else{
//                // Handle null response
//                Log.e("WeatherActivity", "Null response received from API");
//            }
//
//
//        }
//    }
//
//}

//package com.example.agrosync_practice;
//
//import android.annotation.SuppressLint;
//import android.os.AsyncTask;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//import android.widget.EditText;
//import android.widget.TextView;
//import androidx.appcompat.app.AppCompatActivity;
//import org.json.JSONException;
//import org.json.JSONObject;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.Locale;
//
//public class WeatherActivity extends AppCompatActivity {
//    EditText cityInput;
//    Button submitCity;
//
//    TextView addressTxt, updated_atTxt, statusTxt, tempTxt, temp_minTxt, temp_maxTxt, sunriseTxt,
//            sunsetTxt, windTxt, pressureTxt, humidityTxt;
//
//    @SuppressLint("MissingInflatedId")
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_weather);
//
//        cityInput = findViewById(R.id.cityInput);
//        submitCity = findViewById(R.id.submitCity);
//
//        addressTxt = findViewById(R.id.address);
//        updated_atTxt = findViewById(R.id.updated_at);
//        statusTxt = findViewById(R.id.status);
//        tempTxt = findViewById(R.id.temp);
//        temp_minTxt = findViewById(R.id.temp_min);
//        temp_maxTxt = findViewById(R.id.temp_max);
//        sunriseTxt = findViewById(R.id.sunrise);
//        sunsetTxt = findViewById(R.id.sunset);
//        windTxt = findViewById(R.id.wind);
//        pressureTxt = findViewById(R.id.pressure);
//        humidityTxt = findViewById(R.id.humidity);
//
//        submitCity.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                new weatherTask().execute(cityInput.getText().toString());
//            }
//        });
//    }
//
//    class weatherTask extends AsyncTask<String, Void, String> {
//        @Override
//        protected void onPreExecute() {
//            super.onPreExecute();
//            findViewById(R.id.loader).setVisibility(View.VISIBLE);
//            findViewById(R.id.mainContainer).setVisibility(View.GONE);
//            findViewById(R.id.errorText).setVisibility(View.GONE);
//        }
//
//        @Override
//        protected String doInBackground(String... args) {
//            String city = args[0];
//            return HttpRequest.executeGet("https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=92f3010122ffcae3e93f72627b8318f2");
//        }
//
//        @Override
//        protected void onPostExecute(String result) {
//            super.onPostExecute(result);
//            try {
//                JSONObject jsonObj = new JSONObject(result);
//
//                JSONObject main = jsonObj.getJSONObject("main");
//                JSONObject sys = jsonObj.getJSONObject("sys");
//                JSONObject wind = jsonObj.getJSONObject("wind");
//                JSONObject weather = jsonObj.getJSONArray("weather").getJSONObject(0);
//
//                Long updatedAt = jsonObj.getLong("dt");
//                String updatedAtText = "Updated at: " + new SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.ENGLISH).format(new Date(updatedAt * 1000));
//                String temp = main.getString("temp") + "°C";
//                String tempMin = "Min Temp: " + main.getString("temp_min") + "°C";
//                String tempMax = "Max Temp: " + main.getString("temp_max") + "°C";
//                String pressure = main.getString("pressure");
//                String humidity = main.getString("humidity");
//
//                Long sunrise = sys.getLong("sunrise");
//                Long sunset = sys.getLong("sunset");
//                String windSpeed = wind.getString("speed");
//                String weatherDescription = weather.getString("description");
//
//                String address = jsonObj.getString("name") + ", " + sys.getString("country");
//
//                addressTxt.setText(address);
//                updated_atTxt.setText(updatedAtText);
//                statusTxt.setText(weatherDescription.toUpperCase());
//                tempTxt.setText(temp);
//                temp_minTxt.setText(tempMin);
//                temp_maxTxt.setText(tempMax);
//                sunriseTxt.setText(new SimpleDateFormat("hh:mm a", Locale.ENGLISH).format(new Date(sunrise * 1000)));
//                sunsetTxt.setText(new SimpleDateFormat("hh:mm a", Locale.ENGLISH).format(new Date(sunset * 1000)));
//                windTxt.setText(windSpeed);
//                pressureTxt.setText(pressure);
//                humidityTxt.setText(humidity);
//
//                findViewById(R.id.loader).setVisibility(View.GONE);
//                findViewById(R.id.mainContainer).setVisibility(View.VISIBLE);
//            } catch (JSONException e) {
//                findViewById(R.id.errorText).setVisibility(View.VISIBLE);
//                findViewById(R.id.loader).setVisibility(View.GONE);
//            }
//        }
//    }
//}

package com.example.agrosync_practice;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONException;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WeatherActivity extends AppCompatActivity {
    EditText cityInput;
    Button submitCity;

    TextView addressTxt, updated_atTxt, statusTxt, tempTxt, temp_minTxt, temp_maxTxt, sunriseTxt,
            sunsetTxt, windTxt, pressureTxt, humidityTxt;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        cityInput = findViewById(R.id.cityInput);
        submitCity = findViewById(R.id.submitCity);

        addressTxt = findViewById(R.id.address);
        updated_atTxt = findViewById(R.id.updated_at);
        statusTxt = findViewById(R.id.status);
        tempTxt = findViewById(R.id.temp);
        temp_minTxt = findViewById(R.id.temp_min);
        temp_maxTxt = findViewById(R.id.temp_max);
        sunriseTxt = findViewById(R.id.sunrise);
        sunsetTxt = findViewById(R.id.sunset);
        windTxt = findViewById(R.id.wind);
        pressureTxt = findViewById(R.id.pressure);
        humidityTxt = findViewById(R.id.humidity);

        submitCity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new weatherTask().execute(cityInput.getText().toString());
            }
        });
    }

    class weatherTask extends AsyncTask<String, Void, String> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            findViewById(R.id.loader).setVisibility(View.VISIBLE);
            findViewById(R.id.mainContainer).setVisibility(View.GONE);
            findViewById(R.id.errorText).setVisibility(View.GONE);
        }

        @Override
        protected String doInBackground(String... args) {
            String city = args[0];
            return HttpRequest.executeGet("https://api.openweathermap.org/data/2.5/weather?q=" + city + "&units=metric&appid=92f3010122ffcae3e93f72627b8318f2");
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            try {
                JSONObject jsonObj = new JSONObject(result);

                JSONObject main = jsonObj.getJSONObject("main");
                JSONObject sys = jsonObj.getJSONObject("sys");
                JSONObject wind = jsonObj.getJSONObject("wind");
                JSONObject weather = jsonObj.getJSONArray("weather").getJSONObject(0);

                Long updatedAt = jsonObj.getLong("dt");
                String updatedAtText = "Updated at: " + new SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.ENGLISH).format(new Date(updatedAt * 1000));
                String temp = String.format(Locale.ENGLISH, "%.2f°C", main.getDouble("temp"));
                String tempMin = String.format(Locale.ENGLISH, "Min Temp: %.2f°C", main.getDouble("temp_min"));
                String tempMax = String.format(Locale.ENGLISH, "Max Temp: %.2f°C", main.getDouble("temp_max"));
                String pressure = String.format(Locale.ENGLISH, "%d hPa", main.getInt("pressure"));
                String humidity = String.format(Locale.ENGLISH, "%d%%", main.getInt("humidity"));

                Long sunrise = sys.getLong("sunrise");
                Long sunset = sys.getLong("sunset");
                String windSpeed = wind.getString("speed") + " m/s";
                String weatherDescription = weather.getString("description");

                String address = jsonObj.getString("name") + ", " + sys.getString("country");

                addressTxt.setText(address);
                updated_atTxt.setText(updatedAtText);
                statusTxt.setText(weatherDescription.toUpperCase());
                tempTxt.setText(temp);
                temp_minTxt.setText(tempMin);
                temp_maxTxt.setText(tempMax);
                sunriseTxt.setText(new SimpleDateFormat("hh:mm a", Locale.ENGLISH).format(new Date(sunrise * 1000)));
                sunsetTxt.setText(new SimpleDateFormat("hh:mm a", Locale.ENGLISH).format(new Date(sunset * 1000)));
                windTxt.setText(windSpeed);
                pressureTxt.setText(pressure);
                humidityTxt.setText(humidity);

                findViewById(R.id.loader).setVisibility(View.GONE);
                findViewById(R.id.mainContainer).setVisibility(View.VISIBLE);
            } catch (JSONException e) {
                findViewById(R.id.errorText).setVisibility(View.VISIBLE);
                findViewById(R.id.loader).setVisibility(View.GONE);
            }
        }
    }
}


