package com.example.qr_scanner.Model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Item_history {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String data;
    private String date;

    public Item_history(String data, String date) {
        this.data = data;
        this.date = date;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
