package com.example.catcare;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.catcare.databinding.ActivityLogInBinding;
public class LogIn extends AppCompatActivity {
    ActivityLogInBinding binding;
    Database database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLogInBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        database = new Database(this);

        binding.LogInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = binding.LogInEmail.getText().toString();
                String password = binding.LogInPassword.getText().toString();

                if (email.isEmpty() || password.isEmpty())
                    Toast.makeText(LogIn.this, "All fields are mandatory", Toast.LENGTH_SHORT).show();
                else {
                    Boolean check_Credentials = database.check_Email_Password(email, password);

                    if (check_Credentials == true){
                        Toast.makeText(LogIn.this, "LogIn Successfully", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(getApplicationContext(), Homepage.class);
                        intent.putExtra("email", email);
                        startActivity(intent);
                    } else {
                        Toast.makeText(LogIn.this, "LogIn Failed. Try again", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        binding.SignUpText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LogIn.this, Signup.class);
                startActivity(intent);
            }
        });
    }
}