package com.example.qr_scanner.ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.qr_scanner.Model.Product;
import com.example.qr_scanner.Repository.ApiService;
import com.example.qr_scanner.Retrofit.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeViewModel extends ViewModel {

    private final MutableLiveData<Product> productLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public LiveData<Product> getProductLiveData() {
        return productLiveData;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void fetchProductFromQRCode(String qrCode) {
        try {
            String[] parts = qrCode.split("/");
            int id = Integer.parseInt(parts[parts.length - 1]);

            ApiService apiService = ApiClient.getClient().create(ApiService.class);
            Call<Product> call = apiService.getProduct(id);
            call.enqueue(new Callback<Product>() {
                @Override
                public void onResponse(Call<Product> call, Response<Product> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        productLiveData.postValue(response.body());
                    } else {
                        errorMessage.postValue("Không tìm thấy sản phẩm.");
                    }
                }

                @Override
                public void onFailure(Call<Product> call, Throwable t) {
                    errorMessage.postValue("Lỗi: " + t.getMessage());
                }
            });
        } catch (Exception e) {
            errorMessage.postValue("QR Code không hợp lệ.");
        }
    }
}
