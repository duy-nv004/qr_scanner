package com.example.qr_scanner.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.qr_scanner.Model.Item_history;
import com.example.qr_scanner.database.DAO.Item_history_DAO;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Item_history.class},version = 1)
public abstract class History_database extends RoomDatabase{
    public abstract Item_history_DAO itemHistoryDao();
    public static History_database INSTANCE;
    public static final int NUMBER_OF_THREADS=4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);
    public static History_database getDatabase(final Context context){
        if (INSTANCE == null) {
            synchronized (History_database.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    History_database.class, "Item_history")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
