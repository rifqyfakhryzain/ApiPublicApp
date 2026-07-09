package com.rifqy.apipublicapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {


    private final String apiKey = "0d2dce9c87a4e68397a4e8ad09421789";
    private final String city = "Bandung";

    private final String url =
            "https://api.openweathermap.org/data/2.5/weather?q="
                    + city
                    + "&appid="
                    + apiKey
                    + "&units=metric&lang=id";

    private TextView txtCondition;
    private TextView txtTemp;
    private TextView txtCity;
    private TextView txtHumidity;
    private TextView txtWind;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        txtCondition = findViewById(R.id.txtCondition);
        txtTemp = findViewById(R.id.txtTemp);
        txtCity = findViewById(R.id.txtCity);
        txtHumidity = findViewById(R.id.txtHumidity);
        txtWind = findViewById(R.id.txtWind);

        Button btnGetWeather =
                findViewById(R.id.btnGetWeather);

        btnGetWeather.setOnClickListener(v -> getData());
    }

    private void getData() {

        RequestQueue requestQueue =
                Volley.newRequestQueue(this);

        JsonObjectRequest jsonObjectRequest =
                new JsonObjectRequest(
                        Request.Method.GET,
                        url,
                        null,

                        response -> {

                            try {

                                JSONObject mainObject =
                                        response.getJSONObject("main");

                                double temp =
                                        mainObject.getDouble("temp");

                                int humidity =
                                        mainObject.getInt("humidity");

                                JSONObject windObject =
                                        response.getJSONObject("wind");

                                double windSpeed =
                                        windObject.getDouble("speed");

                                JSONArray weatherArray =
                                        response.getJSONArray("weather");

                                JSONObject weatherObject =
                                        weatherArray.getJSONObject(0);

                                String description =
                                        weatherObject.getString("description");

                                txtCondition.setText(description);

                                txtTemp.setText(
                                        String.format("%.0f°", temp)
                                );

                                txtCity.setText(city);

                                txtHumidity.setText(
                                        humidity + "%"
                                );

                                txtWind.setText(
                                        windSpeed + " m/s"
                                );

                            } catch (JSONException e) {

                                Toast.makeText(
                                        MainActivity.this,
                                        "Gagal membaca data cuaca",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        },

                        error -> {

                            error.printStackTrace();

                            Toast.makeText(
                                    MainActivity.this,
                                    "Error : " + error.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                );

        requestQueue.add(jsonObjectRequest);
    }


}
