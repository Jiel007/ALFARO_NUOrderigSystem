package com.example.alfaro_nuorderigsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Dashboard_Activity extends AppCompatActivity {

    CheckBox rbBurger, rbFries, rbIcedTea, rbChicken, rbPizza, rbBurrito, rbRamen, rbBubbleTea, rbGinBilog;
    Button btnViewOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.txtWelcome);

        String username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtWelcome.setText(" Welcome, " + username + "! ");

        rbBurger = findViewById(R.id.rbBurger);
        rbFries = findViewById(R.id.rbFries);
        rbIcedTea = findViewById(R.id.rbIcedTea);
        rbChicken = findViewById(R.id.rbChicken);
        rbPizza = findViewById(R.id.rbPizza);
        rbBurrito = findViewById(R.id.rbBurrito);
        rbRamen = findViewById(R.id.rbRamen);
        rbBubbleTea = findViewById(R.id.rbBubbleTea);
        rbGinBilog = findViewById(R.id.rbGinBilog);

        btnViewOrder = findViewById(R.id.btnViewOrder);

        String finalUsername = username;
        btnViewOrder.setOnClickListener(v -> {

            int total = 0;
            StringBuilder order = new StringBuilder();

            if (rbBurger.isChecked()) {
                total += 105;
                order.append("\uD83C\uDF54 Burger \n");
            }

            if (rbFries.isChecked()) {
                total += 50;
                order.append("\uD83C\uDF5F Fries \n");
            }

            if (rbIcedTea.isChecked()) {
                total += 35;
                order.append("\uD83E\uDD64 Iced Tea \n");
            }

            if (rbChicken.isChecked()) {
                total += 50;
                order.append("\uD83C\uDF57 Fried Chicken \n");
            }

            if (rbPizza.isChecked()) {
                total += 200;
                order.append("\uD83C\uDF55 Pizza \n");
            }

            if (rbBurrito.isChecked()) {
                total += 105;
                order.append("\uD83C\uDF2F Burrito \n");
            }

            if (rbRamen.isChecked()) {
                total += 215;
                order.append("\uD83C\uDF5C Ramen \n");
            }

            if (rbBubbleTea.isChecked()) {
                total += 95;
                order.append("\uD83E\uDDCB Bubble Tea \n");
            }

            if (rbGinBilog.isChecked()) {
                total += 105;
                order.append("\uD83C\uDF78 Gin Bilog \n");
            }

            if (order.length() == 0) {
                Toast.makeText(
                        Dashboard_Activity.this,
                        "Please select at least one product first!",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Intent intent = new Intent(Dashboard_Activity.this, OrderSummaryActivity.class);
                intent.putExtra("username", finalUsername);
                intent.putExtra("order", order.toString());
                intent.putExtra("total", total);
                startActivity(intent);
            }

        });
    }
}