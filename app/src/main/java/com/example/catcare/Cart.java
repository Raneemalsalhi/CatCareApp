package com.example.catcare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.database.Cursor;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Locale;

import androidx.appcompat.app.AppCompatActivity;
public class Cart extends AppCompatActivity {
    Database database;
    LinearLayout cartContainer;
    TextView tvTotal;
    Button clearCartB;
    String userEmail;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        userEmail = getIntent().getStringExtra("email");
        database = new Database(this);
        cartContainer = findViewById(R.id.cartList);
        tvTotal = findViewById(R.id.totalPrice);
        clearCartB = findViewById(R.id.cleaCartBtn);
        ImageButton arrowBtn = findViewById(R.id.arrowBtn2);
        arrowBtn.setOnClickListener(v ->{
            Intent in = new Intent(Cart.this,Products.class);
            in.putExtra("email", userEmail);
            startActivity(in);
        });
        loadCartItems();
        clearCartB.setOnClickListener(v -> {
            clearCart();
            loadCartItems();
        });
    }
    @SuppressLint("SetTextI18n")
    private void loadCartItems() {
        cartContainer.removeAllViews();
        double total = 0.0;
        try {
            Cursor cursor = database.cartItems(userEmail);
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    int cartId = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                    String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                    double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                    int quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));
                    double STotal = price * quantity;
                    total += STotal;
                    LinearLayout layoutItem = new LinearLayout(this);
                    layoutItem.setOrientation(LinearLayout.VERTICAL);
                    layoutItem.setBackgroundColor(0xFFC7B199);
                    layoutItem.setPadding(20, 20, 20, 20);
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );
                    params.setMargins(0, 0, 0, 16);
                    layoutItem.setLayoutParams(params);
                    TextView TextN = new TextView(this);
                    TextN.setText(name);
                    TextN.setTextSize(18);
                    TextN.setTextColor(0xFF85705A);
                    TextN.setTypeface(null, android.graphics.Typeface.BOLD);
                    TextN.setPadding(0, 0, 0, 8);
                    TextView TextD = new TextView(this);
                    TextD.setText("Quantity: " + quantity + "\n" +
                            String.format(Locale.US, "%.2f OMR × %d = %.2f OMR", price, quantity, STotal));
                    TextD.setTextSize(16);
                    TextD.setTextColor(0xFF85705A);
                    TextD.setPadding(0, 0, 0, 12);
                    Button removeBtn = new Button(this);
                    removeBtn.setText("REMOVE");
                    removeBtn.setBackgroundColor(0xFF85705A);
                    removeBtn.setTextColor(0xFFFFFFFF);
                    removeBtn.setPadding(16, 12, 16, 12);
                    removeBtn.setOnClickListener(v -> {
                        database.removeFromCart(userEmail,cartId);
                        Toast.makeText(this, "Item Removed", Toast.LENGTH_SHORT).show();
                        loadCartItems();
                    });
                    layoutItem.addView(TextN);
                    layoutItem.addView(TextD);
                    layoutItem.addView(removeBtn);
                    cartContainer.addView(layoutItem);
                } while (cursor.moveToNext());
            } else {
                TextView empText = new TextView(this);
                empText.setText("Cart Is Empty");
                empText.setTextSize(20);
                empText.setTextColor(0xFF85705A);
                empText.setPadding(20, 50, 20, 50);
                empText.setGravity(android.view.Gravity.CENTER);
                cartContainer.addView(empText);
            }
            if (cursor != null) cursor.close();
        } catch (Exception e) {
            Toast.makeText(this, "Error loading cart: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
        tvTotal.setText(String.format(Locale.US, "Total: %.2f OMR", total));
    }
    private void clearCart(){
        SQLiteDatabase db = database.getWritableDatabase();
        db.delete("cart", "user_email = ?",new String[]{userEmail});
        db.close();
        Toast.makeText(this, "Cart Is Clear", Toast.LENGTH_SHORT).show();
    }
}