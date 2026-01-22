package com.example.catcare;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;

import androidx.appcompat.app.AppCompatActivity;

public class Homepage extends AppCompatActivity {
    private Database database;
    private TextView TempCat, PulseCat;
    private RequestQueue RQ;
    private static final String ESP32URL = "http://192.168.1.43/data"; //ESP32 IP


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

        String userEmail = getIntent().getStringExtra("email");

        Button refB = findViewById(R.id.btnRefresh);
        LinearLayout productL = findViewById(R.id.l1);
        TextView logOut = findViewById(R.id.log_out);
        LinearLayout servicesL = findViewById(R.id.l2);
        LinearLayout chatBotL = findViewById(R.id.l3);

        database = new Database(this);

        RQ = Volley.newRequestQueue(this);

        fetchCData();
        refB.setOnClickListener(v -> fetchCData());

        productL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Homepage.this,Products.class);
                intent.putExtra("email", userEmail);
                startActivity(intent);
            }
        });

        servicesL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Homepage.this,Services.class);
                intent.putExtra("email", userEmail);
                startActivity(intent);
            }
        });

        chatBotL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Homepage.this,ChatBot.class);
                intent.putExtra("email", userEmail);
                startActivity(intent);
            }
        });


        logOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Homepage.this, "Logged out successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Homepage.this,LogIn.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });

    }
    private void fetchCData() {
        TempCat = findViewById(R.id.catTemp);
        PulseCat = findViewById(R.id.catPulse);
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, ESP32URL, null,
                response -> {
                    try {
                        double tempC = response.getDouble("temperature");
                        int pulseC = response.getInt("pulse");

                        int cPulse = convertCPulse(pulseC);

                        TempCat.setText("Temperature: " + tempC + "°C");
                        PulseCat.setText("Pulse: " + cPulse + " bpm");

                        saveSCollar(tempC, cPulse);

                        // Alert
                        if(tempC > 39) {
                            Toast.makeText(this, "Warning: Cat Temperature High!!", Toast.LENGTH_LONG).show();
                        }
                        if(cPulse < 50 || cPulse > 150) {
                            Toast.makeText(this, "Warning: Cat Pulse Abnormal!!", Toast.LENGTH_LONG).show();
                        }

                    } catch (JSONException Je) {
                        Je.printStackTrace();
                        Toast.makeText(this, "Error!!", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Connection Error!!", Toast.LENGTH_SHORT).show()
        );
        RQ.add(request);
    }

    private int convertCPulse(int rawCValue) {
        return cMap(rawCValue, 0, 4095, 40, 180);
    }

    private int cMap(int x, int in_min, int in_max, int out_min, int out_max) {
        return (x - in_min) * (out_max - out_min) / (in_max - in_min) + out_min;
    }

    private void saveSCollar(double temp, int pulse) {
        SQLiteDatabase db = database.getWritableDatabase();
        String user_Email = getIntent().getStringExtra("email");

        ContentValues values = new ContentValues();
        values.put("userEmail", user_Email);
        values.put("Temperature", temp);
        values.put("HPulse", pulse);
        values.put("timestamp", System.currentTimeMillis());

        db.insert("Smart_Collar", null, values);
    }
}