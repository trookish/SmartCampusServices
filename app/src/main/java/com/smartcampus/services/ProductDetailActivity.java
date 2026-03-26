package com.smartcampus.services;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        TextView txtName = findViewById(R.id.txtDetailName);
        TextView txtDescription = findViewById(R.id.txtDetailDescription);
        TextView txtPrice = findViewById(R.id.txtDetailPrice);

        String name = getIntent().getStringExtra("product_name");
        String description = getIntent().getStringExtra("product_description");
        double price = getIntent().getDoubleExtra("product_price", 0);

        txtName.setText(name);
        txtDescription.setText(description);
        txtPrice.setText(String.format("Price: SAR %.2f", price));
    }
}