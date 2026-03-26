package com.smartcampus.services;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class ProductsActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listViewProducts;
    private Spinner spinnerCategory;
    private TextView txtCartTotal;
    private Button btnViewCart;
    private List<Product> currentProducts;
    private CartManager cartManager;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);

        dbHelper = new DatabaseHelper(this);
        cartManager = CartManager.getInstance();
        listViewProducts = findViewById(R.id.listViewProducts);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        txtCartTotal = findViewById(R.id.txtCartTotal);
        btnViewCart = findViewById(R.id.btnViewCart);

        setupCategorySpinner();
        loadProducts("All");
        updateCartTotal();

        listViewProducts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Product product = currentProducts.get(position);
                Intent intent = new Intent(ProductsActivity.this, ProductDetailActivity.class);
                intent.putExtra("product_id", product.id);
                intent.putExtra("product_name", product.name);
                intent.putExtra("product_description", product.description);
                intent.putExtra("product_price", product.price);
                startActivity(intent);
            }
        });

        btnViewCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ProductsActivity.this, CartActivity.class));
            }
        });
    }

    private void setupCategorySpinner() {
        String[] categories = {"All", "Electronics", "Stationery", "Accessories"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String category = parent.getItemAtPosition(position).toString();
                loadProducts(category);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadProducts(String category) {
        if (category.equals("All")) {
            currentProducts = dbHelper.getAllProducts();
        } else {
            currentProducts = dbHelper.getProductsByCategory(category);
        }

        adapter = new ProductAdapter(this, currentProducts, new ProductAdapter.OnAddToCartListener() {
            @Override
            public void onAddToCart(Product product) {
                cartManager.addItem(product);
                updateCartTotal();
                Toast.makeText(ProductsActivity.this,
                        product.name + " added to cart", Toast.LENGTH_SHORT).show();
            }
        });
        listViewProducts.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartTotal();
    }

    private void updateCartTotal() {
        double total = cartManager.getTotal();
        int itemCount = cartManager.getItemCount();
        txtCartTotal.setText(String.format("Cart: %d items - SAR %.2f", itemCount, total));
    }
}