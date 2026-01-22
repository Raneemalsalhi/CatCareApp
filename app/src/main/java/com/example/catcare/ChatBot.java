package com.example.catcare;
import android.content.Intent;
import android.os.Bundle;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;
import org.json.JSONObject;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public class ChatBot extends AppCompatActivity {
    private RecyclerView recyclerView;
    private EditText etMessage;
    private ImageButton sendBtn;
    private MessageAdapter adapter;
    private List<Message> messageList;
    private RequestQueue requestQueue;
    private static final String API_URL = "https://sparkly-unlyric-danelle.ngrok-free.dev/chat";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_bot);
        ImageButton arrowB = findViewById(R.id.arrowBtnChat);
        arrowB.setOnClickListener(v -> {
            Intent in = new Intent(ChatBot.this, Homepage.class);
            startActivity(in);
        });
        recyclerView = findViewById(R.id.recyclerChat);
        etMessage = findViewById(R.id.editMessage);
        sendBtn = findViewById(R.id.btnSend);
        messageList = new ArrayList<>();
        adapter = new MessageAdapter(messageList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        requestQueue = Volley.newRequestQueue(this);
        sendBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userMessage = etMessage.getText().toString().trim();
                if (userMessage.isEmpty()) {
                    Toast.makeText(ChatBot.this, "Write a message first", Toast.LENGTH_SHORT).show();
                    return;
                }
                messageList.add(new Message(userMessage, true));
                adapter.notifyItemInserted(messageList.size() - 1);
                recyclerView.scrollToPosition(messageList.size() - 1);
                sendMessageToServer(userMessage);
                etMessage.setText("");
            }
        });
    }
    private void sendMessageToServer(String userMessage) {
        JSONObject jsonBody = new JSONObject();
        try {
            jsonBody.put("message", userMessage);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, API_URL, jsonBody,
                response -> {
                    try {
                        String reply = response.getString("reply");
                        messageList.add(new Message(reply, false));
                        adapter.notifyItemInserted(messageList.size() - 1);
                        recyclerView.scrollToPosition(messageList.size() - 1);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Reading error", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Log.e("ChatBotError","Volley error"+ error.toString());
                    Toast.makeText(this, "Connection error", Toast.LENGTH_SHORT).show();
                });
        requestQueue.add(request);
    }
}
