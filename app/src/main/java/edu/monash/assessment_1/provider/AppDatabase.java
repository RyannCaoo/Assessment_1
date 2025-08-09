package edu.monash.assessment_1.provider;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {CategoryObjects.class, EventObjects.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public static final String APP_DATABASE = "app_database";
    private static final int NUMBER_OF_THREADS = 1;

    public abstract CategoryDAO categoryDAO();
    public abstract EventDAO eventDAO();

    private static volatile AppDatabase INSTANCE;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, APP_DATABASE)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
