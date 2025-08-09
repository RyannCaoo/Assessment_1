package edu.monash.assessment_1.provider;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface EventDAO {
    @Query("select * from event")
    LiveData<List<EventObjects>> getAllEvents();

    @Insert
    void addEvent(EventObjects event);

    @Query("delete from event where eventName=:name")
    void deleteEvent(String name);

    @Query("delete from event")
    void deleteAllEvents();
}
