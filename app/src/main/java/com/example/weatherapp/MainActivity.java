package com.example.weatherapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
	
	EditText cityInput;
	Button getWeatherBtn;
	TextView weatherOutput;
	
	String API_KEY = "YOUR_KEY_HERE";
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		
		cityInput = findViewById(R.id.cityInput);
		getWeatherBtn = findViewById(R.id.getWeatherBtn);
		weatherOutput = findViewById(R.id.weatherOutput);

		getWeatherBtn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				
				String city = cityInput.getText().toString().trim();
				
				if (city.isEmpty()) {
					Toast.makeText(MainActivity.this,
							"Please enter city name",
							Toast.LENGTH_SHORT).show();
				} else {
					getWeather(city);
				}
			}
		});
	}
	
	private void getWeather(String city) {
		
		String url = "https://api.openweathermap.org/data/2.5/weather?q="
				+ city + "&units=metric&appid=" + API_KEY;
		
		RequestQueue queue = Volley.newRequestQueue(this);
		
		StringRequest request = new StringRequest(Request.Method.GET, url,
				
				new Response.Listener<String>() {
					@Override
					public void onResponse(String response) {
						showWeather(response);
					}
				},
				
				new Response.ErrorListener() {
					@Override
					public void onErrorResponse(VolleyError error) {
						weatherOutput.setText("City not found or internet error");
					}
				});
		
		queue.add(request);
	}
	
	private void showWeather(String response) {
		
		try {
			JSONObject jsonObject = new JSONObject(response);
			
			JSONObject main = jsonObject.getJSONObject("main");
			double temp = main.getDouble("temp");
			
			JSONArray weatherArray = jsonObject.getJSONArray("weather");
			JSONObject weather = weatherArray.getJSONObject(0);
			String description = weather.getString("description");
			
			String result =
					"🌡 Temperature: " + temp + " °C\n\n" +
							"☁ Condition: " + description;
			
			weatherOutput.setText(result);
			
		} catch (JSONException e) {
			e.printStackTrace();
			weatherOutput.setText("Error reading weather data");
		}
	}
}
