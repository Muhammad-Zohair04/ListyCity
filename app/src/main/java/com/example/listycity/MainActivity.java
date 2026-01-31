package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    Button addCityBtn;
    Button removeCityBtn;
    Button confirmBtn;
    EditText etCity;

    int selectedPos = -1;

    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);

        removeCityBtn = findViewById(R.id.remove_city);
        confirmBtn = findViewById(R.id.confirm_button);
        etCity = findViewById(R.id.etCity);

        String[] cities = {"Santorini", "New York", "Kuala Lumpur", "St. Moritz", "Monaco"};
        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);

        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedPos = position;
            String selectedCity = dataList.get(position);
            Toast.makeText(this, "Selected: " + selectedCity, Toast.LENGTH_SHORT).show();
        });


        removeCityBtn.setOnClickListener(v -> {
            if (selectedPos == -1) {
                Toast.makeText(this, "Please select a city", Toast.LENGTH_SHORT).show();
                return;
            }
            dataList.remove(selectedPos);
            selectedPos = -1;
            cityAdapter.notifyDataSetChanged();
        });

        confirmBtn.setOnClickListener(v -> {
            String city = etCity.getText().toString().trim();
            if (city.isEmpty()) {
                Toast.makeText(this, "Enter a city name", Toast.LENGTH_SHORT).show();
                return;
            }
            dataList.add(city);
            cityAdapter.notifyDataSetChanged();
            etCity.setText("");
        });


    }
}