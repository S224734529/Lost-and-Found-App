package com.example.lostfoundapp;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class AdvertListActivity extends AppCompatActivity {

    ListView listViewAdverts;
    Spinner spinnerFilter;
    DatabaseHelper databaseHelper;
    AdvertAdapter advertAdapter;
    ArrayList<Advert> advertList;

    String[] filterCategories = {"All", "Electronics", "Pets", "Wallets", "Keys", "Documents", "Other"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_advert_list);

        listViewAdverts = findViewById(R.id.listViewAdverts);
        spinnerFilter = findViewById(R.id.spinnerFilter);
        databaseHelper = new DatabaseHelper(this);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                filterCategories
        );
        spinnerFilter.setAdapter(spinnerAdapter);

        loadAdverts("All");

        spinnerFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                loadAdverts(filterCategories[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });
    }

    private void loadAdverts(String category) {
        advertList = databaseHelper.getAdvertsByCategory(category);
        advertAdapter = new AdvertAdapter(this, advertList);
        listViewAdverts.setAdapter(advertAdapter);
    }
    @Override
    protected void onResume() {
        super.onResume();
        loadAdverts(spinnerFilter.getSelectedItem().toString());
    }
}