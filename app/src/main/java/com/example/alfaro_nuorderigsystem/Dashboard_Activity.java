package com.example.alfaro_nuorderigsystem;

import android.os.Bundle;

import android.content.Intent;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Dashboard_Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        RadioGroup rgFood = findViewById(R.id.rgFood);
        Button btnViewOrder = findViewById(R.id.btnViewOrder);

        // Step 9: Receive and display username from MainActivity
        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtWelcome.setText("Welcome, " + username + "!");

        final String finalUsername = username;

        // Handle food selection and pass data to the Order Summary screen
        btnViewOrder.setOnClickListener(v -> {
            int selectedId = rgFood.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Please select a food item first.", Toast.LENGTH_SHORT).show();
                return;
            }

            String foodItem = "";
            String price = "";

            if (selectedId == R.id.rbBurger) {
                foodItem = "Burger";
                price = "P35.00";
            } else if (selectedId == R.id.rbFries) {
                foodItem = "Fries";
                price = "P20.00";
            } else if (selectedId == R.id.rbIcedTea) {
                foodItem = "Iced Tea";
                price = "P20.00";
            }

            // Pass order data to the 3rd screen (OrderSummaryActivity)
            Intent intent = new Intent(Dashboard_Activity.this, OrderSummaryActivity.class);
            intent.putExtra("username", finalUsername);
            intent.putExtra("food", foodItem);
            intent.putExtra("price", price);
            startActivity(intent);
        });
    }
}