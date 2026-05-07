package com.example.lostfoundapp;

import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class AdvertDetailActivity extends AppCompatActivity {

    ImageView detailImage;
    TextView txtPostType, txtName, txtPhone, txtDescription, txtDate;
    TextView txtLocation, txtCategory, txtCreatedAt;
    Button btnRemove;

    DatabaseHelper databaseHelper;
    Advert advert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_advert_detail);

        detailImage = findViewById(R.id.detailImage);
        txtPostType = findViewById(R.id.txtPostType);
        txtName = findViewById(R.id.txtName);
        txtPhone = findViewById(R.id.txtPhone);
        txtDescription = findViewById(R.id.txtDescription);
        txtDate = findViewById(R.id.txtDate);
        txtLocation = findViewById(R.id.txtLocation);
        txtCategory = findViewById(R.id.txtCategory);
        txtCreatedAt = findViewById(R.id.txtCreatedAt);
        btnRemove = findViewById(R.id.btnRemove);

        databaseHelper = new DatabaseHelper(this);

        int advertId = getIntent().getIntExtra("advert_id", -1);

        if (advertId != -1) {
            advert = databaseHelper.getAdvertById(advertId);
            displayAdvert();
        }

        btnRemove.setOnClickListener(v -> {
            boolean deleted = databaseHelper.deleteAdvert(advert.getId());

            if (deleted) {
                Toast.makeText(this, "Advert removed", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to remove advert", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayAdvert() {
        if (advert == null) {
            Toast.makeText(this, "Advert not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        detailImage.setImageURI(Uri.parse(advert.getImageUri()));
        txtPostType.setText(advert.getPostType());
        txtName.setText("Name: " + advert.getName());
        txtPhone.setText("Phone: " + advert.getPhone());
        txtDescription.setText("Description: " + advert.getDescription());
        txtDate.setText("Date: " + advert.getDate());
        txtLocation.setText("Location: " + advert.getLocation());
        txtCategory.setText("Category: " + advert.getCategory());
        txtCreatedAt.setText("Posted: " + advert.getCreatedAt());
    }
}