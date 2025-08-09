package edu.monash.assessment_1.provider;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;


import java.util.List;

public class EventViewModel extends AndroidViewModel {
    private AppRepository repository;
    private LiveData<List<EventObjects>> allEventsLiveData;

    public EventViewModel(@NonNull Application application) {
        super(application);
        repository = new AppRepository(application);
        allEventsLiveData = repository.getAllEvents();
    }

    public LiveData<List<EventObjects>> getAllEvents() {
        return allEventsLiveData;
    }

    public void insertEvent(EventObjects event) {
        repository.insertEvent(event);
    }

    public void deleteEvent(String name) {
        repository.deleteEvent(name);
    }

    public void deleteAllEvents() {
        repository.deleteAllEvents();
    }
}
