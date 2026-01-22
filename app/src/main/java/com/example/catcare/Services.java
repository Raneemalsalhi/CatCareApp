package com.example.catcare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Services extends AppCompatActivity {
    Button haircutB,bathB,nailCB,ecleanB;
    Database database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services);
        database = new Database(this);
        database.insertInitialServices();
        ImageButton arrowB = findViewById(R.id.arrowBtnS3);
        arrowB.setOnClickListener(v -> {
            Intent in = new Intent(Services.this, Homepage.class);
            startActivity(in);
        });
        haircutB = findViewById(R.id.haircutB);
        bathB = findViewById(R.id.showerB);
        nailCB = findViewById(R.id.nailCutB);
        ecleanB = findViewById(R.id.EarCleanB);
        haircutB.setOnClickListener(v -> {
            Toast.makeText(this, "Shower service selected", Toast.LENGTH_SHORT).show();
        });
        bathB.setOnClickListener(v -> {
            Toast.makeText(this, "Haircut service selected", Toast.LENGTH_SHORT).show();
        });
        nailCB.setOnClickListener(v -> {
            Toast.makeText(this, "Nail cutting service selected", Toast.LENGTH_SHORT).show();
        });
        ecleanB.setOnClickListener(v -> {
            Toast.makeText(this, "Ear and eye cleaning service selected", Toast.LENGTH_SHORT).show();
        });
    }
}