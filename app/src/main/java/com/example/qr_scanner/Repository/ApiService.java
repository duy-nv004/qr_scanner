package com.example.qr_scanner.Repository;
import com.example.qr_scanner.Model.Product;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
public interface ApiService {
    @GET("products/{id}")
    Call<Product> getProduct(@Path("id") int productId);

}
