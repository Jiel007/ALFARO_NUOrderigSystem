package com.example.alfaro_nuorderigsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Dashboard_Activity extends AppCompatActivity {

    CheckBox rbBurger, rbFries, rbIcedTea, rbChicken, rbPizza, rbBurrito, rbRamen, rbBubbleTea;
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

        btnViewOrder = findViewById(R.id.btnViewOrder);

        String finalUsername = username;
        btnViewOrder.setOnClickListener(v -> {

            int total = 0;
            String order = "";

            if (rbBurger.isChecked()) {
                total += 35;
                order += "\uD83C\uDF54 Burger - ₱105.00\n";
            }

            if (rbFries.isChecked()) {
                total += 20;
                order += "\uD83C\uDF5F Fries - ₱50.00\n";
            }

            if (rbIcedTea.isChecked()) {
                total += 35;
                order += "\uD83E\uDD64 Iced Tea - ₱35.00\n";
            }

            if (rbChicken.isChecked()) {
                total += 35;
                order += "\uD83C\uDF57 Fried Chicken- ₱50.00\n";
            }

            if (rbPizza.isChecked()) {
                total += 35;
                order += "\uD83C\uDF55 Pizza- ₱200.00\n";
            }

            if (rbBurrito.isChecked()) {
                total += 35;
                order += "\uD83C\uDF2F Burrito - ₱105.00\n";
            }

            if (rbRamen.isChecked()) {
                total += 35;
                order += "\uD83C\uDF5C Ramen - ₱215.00\n";
            }

            if (rbBubbleTea.isChecked()) {
                total += 35;
                order += "\uD83E\uDDCB Bubble Tea - ₱95.00\n";
            }

            if (total == 0) {

                Toast.makeText(
                        Dashboard_Activity.this,
                        "Please select at least one product first!",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Intent share = new Intent(Intent.ACTION_SEND);

                share.setType("text/plain");

                share.putExtra(Intent.EXTRA_TEXT,
                        "   YOUR RECEIPT\n " +
                                "NU ORDERING SYSTEM\n" +
                                "------------------------------------\n" +
                                "Customer: " + finalUsername + "\n\n" +
                                order +
                                "------------------------------------\n" +
                                "TOTAL PRICE: ₱" + total + ".00\n" +
                                "------------------------------------\n" +
                                "Thank you for ordering!"
                );

                startActivity(
                        Intent.createChooser(share, "Share Your Order")
                );

            }

        });
    }
}