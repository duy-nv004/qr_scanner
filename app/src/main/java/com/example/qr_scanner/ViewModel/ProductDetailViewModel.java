package com.example.qr_scanner.ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ProductDetailViewModel extends ViewModel {
    private final MutableLiveData<String> name = new MutableLiveData<>();
    private final MutableLiveData<String> price = new MutableLiveData<>();
    private final MutableLiveData<String> description = new MutableLiveData<>();
    private final MutableLiveData<String> image = new MutableLiveData<>();
    private final MutableLiveData<String> category = new MutableLiveData<>();

    public void setProductData(String name, String price, String description, String image, String category) {
        this.name.setValue(name);
        this.price.setValue(price);
        this.description.setValue(description);
        this.image.setValue(image);
        this.category.setValue(category);
    }

    public LiveData<String> getName() {
        return name;
    }

    public LiveData<String> getPrice() {
        return price;
    }

    public LiveData<String> getDescription() {
        return description;
    }

    public LiveData<String> getImage() {
        return image;
    }

    public LiveData<String> getCategory() {
        return category;
    }
}
