package com.ptithcm.loginsharereference;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText username, password;
    CheckBox rememberMe;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        init();
//        checkLogin();
        this.btnLogin.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String user = username.getText().toString();
                        String pass = password.getText().toString();
                        if (user.equals("admin") && pass.equals("admin")) {

                            if (rememberMe.isChecked()) {
                                SharedPreferences sharedPreferences = getSharedPreferences("Login_check", MODE_PRIVATE);
                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                editor.putString("login", "true");
                                editor.apply();
                                editor.commit();
                            }
                            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                            startActivity(intent);
                        } else {
                            Toast.makeText(MainActivity.this, "Login failed", Toast.LENGTH_SHORT).show();
                        }
                    }
                }

        );


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void init() {
        this.username = findViewById(R.id.username_input);
        this.password = findViewById(R.id.password_input);
        this.rememberMe = findViewById(R.id.remember_me);
        this.btnLogin = findViewById(R.id.login_button);
    }

    private void checkLogin() {
        SharedPreferences sharedPreferences = getSharedPreferences("Login_check", MODE_PRIVATE);
        String login = sharedPreferences.getString("login", "");
        if (login.equals("true")) {
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
        }
    }
}