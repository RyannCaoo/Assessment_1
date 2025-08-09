package edu.monash.assessment_1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.content.SharedPreferences;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class LogIn extends AppCompatActivity {

    EditText editTextLogInUsername, editTextLogInPassword;
    SharedPreferences sP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);
        editTextLogInUsername = findViewById(R.id.editTextLogInUsername);
        editTextLogInPassword = findViewById(R.id.editTextLogInPassword);
        // Retrieve data from sharedPreferences in MainActivity
        sP = getSharedPreferences("USER-INFORMATION", Context.MODE_PRIVATE);
        editTextLogInUsername.setText(sP.getString("storedUsername", "defaultValue"));
    }

    public void onButtonClickLogIn(View view) {
        String username = editTextLogInUsername.getText().toString();
        String password = editTextLogInPassword.getText().toString();
        String storedUsername = sP.getString("storedUsername", "");
        String storedPassword = sP.getString("storedPassword", "");
        if (username.equals(storedUsername) && (password.equals(storedPassword))){
            Toast.makeText(this, "Log in successfully!", Toast.LENGTH_SHORT).show();
            // Continue to Dashboard if successfully log in
            Intent intent = new Intent(this, Dashboard.class);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Incorrect username or password. Please try again!", Toast.LENGTH_SHORT).show();
        }
    }

    public void onButtonClickRegister(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}