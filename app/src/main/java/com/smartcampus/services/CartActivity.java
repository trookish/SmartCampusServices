package com.smartcampus.services;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private CartManager cartManager;
    private ListView listViewCart;
    private TextView txtTotal;
    private Button btnClearCart;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartManager = CartManager.getInstance();
        listViewCart = findViewById(R.id.listViewCart);
        txtTotal = findViewById(R.id.txtTotalAmount);
        btnClearCart = findViewById(R.id.btnClearCart);

        loadCartItems();

        listViewCart.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                cartManager.removeItem(position);
                loadCartItems();
                Toast.makeText(CartActivity.this, "Item removed", Toast.LENGTH_SHORT).show();
            }
        });

        btnClearCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cartManager.clearCart();
                loadCartItems();
                Toast.makeText(CartActivity.this, "Cart cleared", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadCartItems() {
        List<Product> cartItems = cartManager.getCartItems();

        if (cartItems != null && !cartItems.isEmpty()) {
            List<String> itemNames = new ArrayList<>();

            for (Product item : cartItems) {
                itemNames.add(item.name + " - SAR " + String.format("%.2f", item.price));
            }

            adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, itemNames);
            listViewCart.setAdapter(adapter);

            double total = cartManager.getTotal();
            txtTotal.setText(String.format("Total Amount: SAR %.2f", total));
        } else {
            listViewCart.setAdapter(null);
            txtTotal.setText("Cart is empty");
        }
    }
}