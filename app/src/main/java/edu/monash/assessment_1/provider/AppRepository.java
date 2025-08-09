package edu.monash.assessment_1.provider;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class AppRepository {
    private CategoryDAO categoryDAO;
    private EventDAO eventDAO;
    private LiveData<List<CategoryObjects>> allCategoriesLiveData;
    private LiveData<List<EventObjects>> allEventsLiveData;

    AppRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);

        categoryDAO = db.categoryDAO();
        allCategoriesLiveData = categoryDAO.getAllCategories();

        eventDAO = db.eventDAO();
        allEventsLiveData = eventDAO.getAllEvents();
    }

    LiveData<List<CategoryObjects>> getAllCategories() {
        return allCategoriesLiveData;
    }
    LiveData<List<EventObjects>> getAllEvents() {
        return allEventsLiveData;
    }

    void insertCategory(CategoryObjects category) {
        AppDatabase.databaseWriteExecutor.execute(() -> categoryDAO.addCategory(category));
    }

    void insertEvent(EventObjects event) {
        AppDatabase.databaseWriteExecutor.execute(() -> eventDAO.addEvent(event));
    }

    void deleteCategory(String name) {
        AppDatabase.databaseWriteExecutor.execute(() -> categoryDAO.deleteCategory(name));

    }
    void deleteEvent(String name) {
        AppDatabase.databaseWriteExecutor.execute(() -> eventDAO.deleteEvent(name));

    }
    void deleteAllCategories() {
        AppDatabase.databaseWriteExecutor.execute(() -> categoryDAO.deleteAllCategories());
    }

    void deleteAllEvents() {
        AppDatabase.databaseWriteExecutor.execute(() -> eventDAO.deleteAllEvents());
    }

}
