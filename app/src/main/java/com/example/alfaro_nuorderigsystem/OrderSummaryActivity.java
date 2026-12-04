package com.example.alfaro_nuorderigsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    TextView txtOrderDetails, txtTotalPrice, txtCustomer;
    Button btnShareOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        txtOrderDetails = findViewById(R.id.txtOrderDetails);
        txtTotalPrice = findViewById(R.id.txtTotalPrice);
        txtCustomer = findViewById(R.id.txtCustomer);
        btnShareOrder = findViewById(R.id.btnShareOrder);

        // Get data passed from Dashboard_Activity
        Intent intent = getIntent();
        String username = intent.getStringExtra("username");
        String order = intent.getStringExtra("order");
        int total = intent.getIntExtra("total", 0);

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        if (order == null) {
            order = "";
        }

        // Display on screen
        txtOrderDetails.setText(order.trim());
        txtTotalPrice.setText("Price: ₱" + total + ".00");
        txtCustomer.setText("Customer: " + username);

        // Prepare receipt text for sharing
        String finalUsername = username;
        String finalOrder = order;
        btnShareOrder.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT,
                    "     YOUR RECEIPT\n " +
                            "NU ORDERING SYSTEM\n" +
                            "------------------------------------\n" +
                            "Customer: " + finalUsername + "\n\n" +
                            finalOrder +
                            "------------------------------------\n" +
                            "TOTAL PRICE: ₱" + total + ".00\n" +
                            "------------------------------------\n" +
                            "Thank you for ordering!"
            );
            startActivity(Intent.createChooser(share, "Share Your Order"));
        });
    }
}