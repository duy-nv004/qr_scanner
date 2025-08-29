package com.example.qr_scanner.ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.qr_scanner.Model.Item_generate;
import com.example.qr_scanner.R;

import java.util.ArrayList;
import java.util.List;

public class GenerateViewModel extends ViewModel {
    private final MutableLiveData<List<Item_generate>> _itemGenerateList = new MutableLiveData<>();
    public LiveData<List<Item_generate>> itemGenerateList = _itemGenerateList;

    public GenerateViewModel() {
        loadItems();
    }

    private void loadItems() {
        List<Item_generate> list = new ArrayList<>();
        list.add(new Item_generate(R.drawable.generate_textqr,"Text"));
        list.add(new Item_generate(R.drawable.generate_wifiqr,"Wi-Fi"));
        list.add(new Item_generate(R.drawable.gennerate_contactqr,"Contact"));
        list.add(new Item_generate(R.drawable.gennerate_emailqr,"Email"));
        list.add(new Item_generate(R.drawable.gennerate_smsqr,"SMS"));
        _itemGenerateList.setValue(list);
    }
}

