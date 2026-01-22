package com.example.catcare;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import android.database.Cursor;
import androidx.appcompat.app.AppCompatActivity;
public class Products extends AppCompatActivity {
    Database database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);
        String userEmail = getIntent().getStringExtra("email");
        database = new Database(this);
        database.insertInitialPro();
        ImageButton arrowB = findViewById(R.id.arrowBtn1);
        ImageButton cartB = findViewById(R.id.cartBtn);
        arrowB.setOnClickListener(v -> {
            Intent in = new Intent(Products.this, Homepage.class);
            startActivity(in);
        });
        cartB.setOnClickListener(v -> {
            Intent intent = new Intent(Products.this, Cart.class);
            intent.putExtra("email", userEmail);
            startActivity(intent);
        });
        Cursor cursor = database.AlProducts();
        if (cursor != null && cursor.moveToFirst()){
            // pro 1
            TextView name1 = findViewById(R.id.proName1);
            TextView price1 = findViewById(R.id.proPrice1);
            Button add1 = findViewById(R.id.btnAdd1);
            int id1 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String nameStr1 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            double priceD1 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
            name1.setText(nameStr1);
            price1.setText(priceD1 + " OMR");
            add1.setOnClickListener(v -> {
                database.addToCart(userEmail, id1,1);
                Toast.makeText(this, nameStr1 + " added to cart!", Toast.LENGTH_SHORT).show();
            });
            // pro 2
            if(cursor.moveToNext()){
                TextView name2 = findViewById(R.id.proName2);
                TextView price2 = findViewById(R.id.proPrice2);
                Button add2 = findViewById(R.id.btnAdd2);
                int id2 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String nameStr2 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double priceD2 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                name2.setText(nameStr2);
                price2.setText(priceD2 + " OMR");
                add2.setOnClickListener(v -> {
                    database.addToCart(userEmail,id2,1);
                    Toast.makeText(this, nameStr2 + " added to cart!", Toast.LENGTH_SHORT).show();
                });
            }
            // pro 3
            if(cursor.moveToNext()){
                TextView name3 = findViewById(R.id.proName3);
                TextView price3 = findViewById(R.id.proPrice3);
                Button add3 = findViewById(R.id.btnAdd3);
                int id3 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String nameStr3 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double priceD3 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                name3.setText(nameStr3);
                price3.setText(priceD3 + " OMR");
                add3.setOnClickListener(v -> {
                    database.addToCart(userEmail,id3,1);
                    Toast.makeText(this, nameStr3 + " added to cart!", Toast.LENGTH_SHORT).show();
                });
            }
            // pro 4
            if(cursor.moveToNext()){
                TextView name4 = findViewById(R.id.proName4);
                TextView price4 = findViewById(R.id.proPrice4);
                Button add4 = findViewById(R.id.btnAdd4);
                int id4 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String nameStr4 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double priceD4 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                name4.setText(nameStr4);
                price4.setText(priceD4 + " OMR");
                add4.setOnClickListener(v -> {
                    database.addToCart(userEmail,id4,1);
                    Toast.makeText(this, nameStr4 + " added to cart!", Toast.LENGTH_SHORT).show();
                });
            }
            // pro 5
            if(cursor.moveToNext()){
                TextView name5 = findViewById(R.id.proName5);
                TextView price5 = findViewById(R.id.proPrice5);
                Button add5 = findViewById(R.id.btnAdd5);
                int id5 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String nameStr5 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double priceD5 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                name5.setText(nameStr5);
                price5.setText(priceD5 + " OMR");
                add5.setOnClickListener(v -> {
                    database.addToCart(userEmail,id5,1);
                    Toast.makeText(this, nameStr5 + " added to cart!", Toast.LENGTH_SHORT).show();
                });
            }
            // pro 6
            if(cursor.moveToNext()){
                TextView name6 = findViewById(R.id.proName6);
                TextView price6 = findViewById(R.id.proPrice6);
                Button add6 = findViewById(R.id.btnAdd6);
                int id6 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String nameStr6 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double priceD6 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                name6.setText(nameStr6);
                price6.setText(priceD6 + " OMR");
                add6.setOnClickListener(v -> {
                    database.addToCart(userEmail,id6,1);
                    Toast.makeText(this, nameStr6 + " added to cart!", Toast.LENGTH_SHORT).show();
                });
            }
            // pro 7
            if(cursor.moveToNext()){
                TextView name7 = findViewById(R.id.proName7);
                TextView price7 = findViewById(R.id.proPrice7);
                Button add7 = findViewById(R.id.btnAdd7);
                int id7 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String nameStr7 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double priceD7 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                name7.setText(nameStr7);
                price7.setText(priceD7 + " OMR");
                add7.setOnClickListener(v -> {
                    database.addToCart(userEmail,id7,1);
                    Toast.makeText(this, nameStr7 + " added to cart!", Toast.LENGTH_SHORT).show();
                });
            }
            // pro 8
            if(cursor.moveToNext()){
                TextView name8 = findViewById(R.id.proName8);
                TextView price8 = findViewById(R.id.proPrice8);
                Button add8 = findViewById(R.id.btnAdd8);
                int id8 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String nameStr8 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double priceD8 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                name8.setText(nameStr8);
                price8.setText(priceD8 + " OMR");
                add8.setOnClickListener(v -> {
                    database.addToCart(userEmail,id8,1);
                    Toast.makeText(this, nameStr8 + " added to cart!", Toast.LENGTH_SHORT).show();
                });
            }
            // pro 9
            if(cursor.moveToNext()){
                TextView name9 = findViewById(R.id.proName9);
                TextView price9 = findViewById(R.id.proPrice9);
                Button add9 = findViewById(R.id.btnAdd9);
                int id9 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String nameStr9 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double priceD9 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                name9.setText(nameStr9);
                price9.setText(priceD9 + " OMR");
                add9.setOnClickListener(v -> {
                    database.addToCart(userEmail,id9,1);
                    Toast.makeText(this, nameStr9 + " added to cart!", Toast.LENGTH_SHORT).show();
                });
            }
            // pro 10
            if(cursor.moveToNext()){
                TextView name10 = findViewById(R.id.proName10);
                TextView price10 = findViewById(R.id.proPrice10);
                Button add10 = findViewById(R.id.btnAdd10);
                int id10 = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String nameStr10 = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double priceD10 = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                name10.setText(nameStr10);
                price10.setText(priceD10 + " OMR");
                add10.setOnClickListener(v -> {
                    database.addToCart(userEmail,id10,1);
                    Toast.makeText(this, nameStr10 + " added to cart!", Toast.LENGTH_SHORT).show();
                });
            }
            cursor.close();
        }
    }
}