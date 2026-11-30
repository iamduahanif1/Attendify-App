package com.example.attendify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SessionManager session = new SessionManager(this);
        DatabaseHelper db = new DatabaseHelper(this);

        User user = db.getUser(session.getUserId());
        if (user != null) {
            ((TextView) findViewById(R.id.tvWelcome)).setText("Welcome, " + user.getName() + "!");
        }

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            session.logout();
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
