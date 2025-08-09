package edu.monash.assessment_1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GestureDetectorCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.w3c.dom.Text;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import edu.monash.assessment_1.provider.CategoryObjects;
import edu.monash.assessment_1.provider.CategoryViewModel;
import edu.monash.assessment_1.provider.EventObjects;
import edu.monash.assessment_1.provider.EventViewModel;

public class Dashboard extends AppCompatActivity {
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    ArrayList<CategoryObjects> listCategories = new ArrayList<>();
    MyCategoryRecyclerAdapter categoryRecyclerAdapter = new MyCategoryRecyclerAdapter();
    EditText editTextNewEventId, editTextNewEventName, editTextNewCategoryId, editTextTicketAvailable;
    TextView textViewGesture;
    Switch switchNewActive;
    FloatingActionButton fab;
    private CategoryViewModel categoryViewModel;
    private EventViewModel eventViewModel;
    private GestureDetectorCompat mDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.drawer_layout);
        editTextNewEventId = findViewById(R.id.editTextNewEventId);
        editTextNewEventName = findViewById(R.id.editTextNewEventName);
        editTextNewCategoryId = findViewById(R.id.editTextNewCategoryId);
        editTextTicketAvailable = findViewById(R.id.editTextTicketAvailable);
        switchNewActive = findViewById(R.id.switchNewActive);
        fab = findViewById(R.id.floatingActionButton);

        Toolbar myToolbar = findViewById(R.id.toolbar);
        setSupportActionBar(myToolbar);
        getSupportActionBar().setTitle("Assessment_3");
        drawerLayout = findViewById(R.id.drawerlayout);
        navigationView = findViewById(R.id.nav_view);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, myToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(new MyNavigationHandler());

        categoryViewModel = new ViewModelProvider(this).get(CategoryViewModel.class);
        categoryViewModel.getAllCategories().observe(this, newData -> {
            listCategories.clear();
            listCategories.addAll(newData);
            categoryRecyclerAdapter.notifyDataSetChanged();
        });

        textViewGesture = findViewById(R.id.textViewGesture);
        CustomGestureDetector customGestureDetector = new Dashboard.CustomGestureDetector();
        mDetector = new GestureDetectorCompat(this, customGestureDetector);
        mDetector.setOnDoubleTapListener(customGestureDetector);

        View touchpad = findViewById(R.id.touchPad);
        touchpad.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                mDetector.onTouchEvent(event);
                return true;
            }
        });
    }

    public void onFABClick(View view) {
        saveNewEvent();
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

    public boolean checkCategoryExistence(String categoryId) {
        for (CategoryObjects category : listCategories) {
            if (category.getCategoryId().equals(categoryId)) {
                CategoryObjects newCategory = category;
                newCategory.setEventCount(category.getEventCount()+1);
                categoryViewModel = new ViewModelProvider(this).get(CategoryViewModel.class);
                categoryViewModel.deleteCategory(category.getCategoryName());
                categoryViewModel.insertCategory(newCategory);
                return true;
            }
        }
        return false;
    }

    public StringBuilder generateEventId() {
        StringBuilder newEventId = new StringBuilder();
        Random random = new Random();
        char firstRandomChar = (char) ('a' + random.nextInt(26));
        char secondRandomChar = (char) ('a' + random.nextInt(26));
        // Format: E__ - _____
        newEventId.append("E");
        newEventId.append(Character.toUpperCase(firstRandomChar));
        newEventId.append(Character.toUpperCase(secondRandomChar));
        newEventId.append('-');
        newEventId.append(random.nextInt(90000) + 10000);
        return newEventId;
    }

    public void makeSnackbar(String msg) {
        Snackbar.make(drawerLayout, msg, Snackbar.LENGTH_LONG).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.refreshButton) {
            onRefreshButtonClick();
        } else if (itemId == R.id.options_menu_clear_form) {
            clearEventForm();
        } else if (itemId == R.id.options_menu_delete_categories) {
            deleteAllCategories();
            makeSnackbar("All categories are deleted!");
        } else if (itemId == R.id.options_menu_delete_events) {
            deleteAllEvents();
            makeSnackbar("All events are deleted!");
        }
        return super.onOptionsItemSelected(item);
    }

    public void clearEventForm() {
        editTextNewEventId.setText("");
        editTextNewEventName.setText("");
        editTextNewCategoryId.setText("");
        editTextTicketAvailable.setText("");
        switchNewActive.setChecked(false);
    }

    public void deleteAllCategories() {
        categoryViewModel = new ViewModelProvider(this).get(CategoryViewModel.class);
        categoryViewModel.deleteAllCategories();
    }

    public void deleteAllEvents() {
        eventViewModel = new ViewModelProvider(this).get(EventViewModel.class);
        eventViewModel.deleteAllEvents();
    }

    class MyNavigationHandler implements NavigationView.OnNavigationItemSelectedListener {
        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
            int itemId = menuItem.getItemId();
            if (itemId == R.id.nav_menu_view_categories) {
                goToListCategory();
            } else if (itemId == R.id.nav_menu_add_category) {
                goToNewEventCategory();
            } else if (itemId == R.id.nav_menu_view_events) {
                goToListEvent();
            } else if (itemId == R.id.nav_menu_log_out) {
                goToLogIn();
            }
            drawerLayout.closeDrawers();
            return true;
        }
    }

    public void goToListCategory() {
        startActivity(new Intent(this, ListCategoryActivity.class));
    }

    public void goToNewEventCategory() {
        startActivity(new Intent(this, NewEventCategory.class));
    }

    public void goToListEvent() {
        startActivity(new Intent(this, ListEventActivity.class));
    }

    public void goToLogIn() {
        finish();
        startActivity(new Intent(this, LogIn.class));
    }

    public void onRefreshButtonClick() {
        getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new FragmentListCategory()).commit();
    }


    class CustomGestureDetector extends GestureDetector.SimpleOnGestureListener{

        @Override
        public void onLongPress(@NonNull MotionEvent e) {
            textViewGesture.setText("onLongPress");
            clearEventForm();
            super.onLongPress(e);
        }

        @Override
        public boolean onDoubleTap(@NonNull MotionEvent e) {
            saveNewEvent();
            textViewGesture.setText("onDoubleTap");
            return super.onDoubleTap(e);
        }
    }

    public void saveNewEvent() {
        String newEventId = generateEventId().toString();
        String newEventName = editTextNewEventName.getText().toString();
        String newCategoryId = editTextNewCategoryId.getText().toString();
        String ticketAvailableString = editTextTicketAvailable.getText().toString();
        boolean eventIsActive = switchNewActive.isChecked();

        if (newEventName.isEmpty() || newCategoryId.isEmpty() || ticketAvailableString.isEmpty()) {
            Toast.makeText(Dashboard.this, "Please fill all the blanks!", Toast.LENGTH_SHORT).show();
        } else if (eventNameValidation(newEventName)) {
            Toast.makeText(Dashboard.this, "Invalid event name!", Toast.LENGTH_SHORT).show();
        } else if (!checkCategoryExistence(newCategoryId)) {
            Toast.makeText(Dashboard.this, "Category does not exist!", Toast.LENGTH_SHORT).show();
        } else {
            if (!isPositiveTicketsAvailable(ticketAvailableString)) {
                ticketAvailableString = "0";
            }

            eventViewModel = new ViewModelProvider(this).get(EventViewModel.class);
            EventObjects nEvent = new EventObjects(newEventId, newEventName, newCategoryId, Integer.parseInt(ticketAvailableString), eventIsActive);
            eventViewModel.insertEvent(nEvent);

            editTextNewEventId.setText(newEventId);
            Snackbar.make(drawerLayout, "Event saved: " + newEventId + " to " + newCategoryId, Snackbar.LENGTH_LONG).show();
        }
    }

}