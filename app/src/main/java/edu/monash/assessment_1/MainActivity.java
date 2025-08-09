package edu.monash.assessment_1;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText editTextRegisterUsername, editTextRegisterPassword, editTextRegisterConfirmPassword;
    SharedPreferences sP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editTextRegisterUsername = findViewById(R.id.editTextRegisterUsername);
        editTextRegisterPassword = findViewById(R.id.editTextRegisterPassword);
        editTextRegisterConfirmPassword = findViewById(R.id.editTextRegisterConfirmPassword);

        sP = getSharedPreferences("USER-INFORMATION", Context.MODE_PRIVATE);
    }

    public void onButtonClickRegister(View view) {
        String username = editTextRegisterUsername.getText().toString();
        String password = editTextRegisterPassword.getText().toString();
        String passwordConfirm = editTextRegisterConfirmPassword.getText().toString();

        if (!password.equals(passwordConfirm)) {
            Toast.makeText(this, "Registration Failed! " +
                    "Password Confirm must be the same as Password.", Toast.LENGTH_SHORT).show();
        } else if (username.isEmpty() || password.isEmpty() || username.contains(" ")) {
            Toast.makeText(this, "Registration Failed! " +
                    "Invalid username or password. Please try again!", Toast.LENGTH_SHORT).show();
        } else {
            // Add key and value
            SharedPreferences.Editor editor = sP.edit();
            editor.putString("storedUsername", username);
            editor.putString("storedPassword", password);
            // Confirm changes
            editor.apply();

            Toast.makeText(this, "Registration Successfully!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LogIn.class);
            startActivity(intent);
        }
    }

    public void onButtonClickLogIn(View view) {
        Intent intent = new Intent(this, LogIn.class);
        startActivity(intent);
    }
}