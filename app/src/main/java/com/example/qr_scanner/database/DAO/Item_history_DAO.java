package com.example.qr_scanner.database.DAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.qr_scanner.Model.Item_history;

import java.util.List;

@Dao
public interface Item_history_DAO {
    @Query("select * from Item_history order by id desc")
    List<Item_history> getAllHistory();

    @Query("select * from Item_history where id = :id")
    Item_history getHistoryById(int id);

    @Insert
    long insertHistory(Item_history item_history);
    @Delete
    void deleteHistory(Item_history item_history);
}
