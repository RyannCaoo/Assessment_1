package edu.monash.assessment_1;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.content.*;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import edu.monash.assessment_1.provider.CategoryObjects;
import edu.monash.assessment_1.provider.CategoryViewModel;

public class NewEventCategory extends AppCompatActivity {
    EditText editTextCategoryId, editTextEventName, editTextEventCount, editTextEventLocation;
    Switch switchActive;
    private CategoryViewModel categoryViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_event_category);
        editTextCategoryId = findViewById(R.id.editTextCategoryId);
        editTextEventName = findViewById(R.id.editTextEventName);
        editTextEventCount = findViewById(R.id.editTextEventCount);
        switchActive = findViewById(R.id.switchActive);
        editTextEventLocation = findViewById(R.id.editTextEventLocation);
    }


    public StringBuilder generateCategoryId() {
        StringBuilder categoryId = new StringBuilder();
        Random random = new Random();
        char firstRandomChar = (char) ('a' + random.nextInt(26));
        char secondRandomChar = (char) ('a' + random.nextInt(26));
        // Format: C__ - ____
        categoryId.append("C");
        categoryId.append(Character.toUpperCase(firstRandomChar));
        categoryId.append(Character.toUpperCase(secondRandomChar));
        categoryId.append('-');
        categoryId.append(random.nextInt(9000) + 1000);
        return categoryId;
    }

    public void onButtonClickSaveCategory (View view) {
        String categoryId = generateCategoryId().toString();
        String categoryName = editTextEventName.getText().toString();
        String eventCountString = editTextEventCount.getText().toString();
        boolean isActive = switchActive.isChecked();
        String eventLocation = editTextEventLocation.getText().toString();

        if (categoryName.isEmpty() || eventCountString.isEmpty() || eventLocation.isEmpty()) {
            Toast.makeText(NewEventCategory.this, "Please fill all the blanks!", Toast.LENGTH_SHORT).show();
        } else if (eventNameValidation(categoryName)) {
            Toast.makeText(NewEventCategory.this, "Invalid event name!", Toast.LENGTH_SHORT).show();
        } else {
            if (!isPositiveTicketsAvailable(eventCountString)) {
                eventCountString = "0";
            }

            categoryViewModel = new ViewModelProvider(this).get(CategoryViewModel.class);
            CategoryObjects nCategory = new CategoryObjects(categoryId, categoryName, Integer.parseInt(eventCountString), isActive, eventLocation);
            categoryViewModel.insertCategory(nCategory);

            editTextCategoryId.setText(categoryId);
            Toast.makeText(this, "Category saved successfully: " + categoryId, Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, Dashboard.class));
        }
    }

    public boolean eventNameValidation(String eventName)
    {
        Pattern p = Pattern.compile("[^A-Za-z0-9 ]");
        Matcher m = p.matcher(eventName);
        return m.find();
    }

    public boolean isPositiveTicketsAvailable(String ticketsAvailable) {
        try {
            int tickets = Integer.parseInt(ticketsAvailable);
            return tickets >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}