package com.example.qr_scanner.ViewModel;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.qr_scanner.Model.Item_history;
import com.example.qr_scanner.database.History_database;

import java.util.List;

public class HistoryViewModel extends ViewModel {
    private final MutableLiveData<List<Item_history>> _historyList = new MutableLiveData<>();
    public LiveData<List<Item_history>> historyList = _historyList;

    public void loadHistory(Context context) {
        History_database.databaseWriteExecutor.execute(() -> {
            List<Item_history> list = History_database
                    .getDatabase(context)
                    .itemHistoryDao()
                    .getAllHistory();

            _historyList.postValue(list);
        });
    }
    public void deleteItem(Context context, Item_history item) {
        History_database.databaseWriteExecutor.execute(() -> {
            History_database
                    .getDatabase(context)
                    .itemHistoryDao()
                    .deleteHistory(item);

            // Sau khi xóa, load lại danh sách để cập nhật UI
            loadHistory(context);
        });
    }
}

