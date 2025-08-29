//package com.example.qr_scanner.Repository;
//
//import com.example.qr_scanner.Model.Product;
//import com.example.qr_scanner.Retrofit.ApiClient;
//import com.example.qr_scanner.Repository.ApiService;
//
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//public class ProductRepository {
//
//    public interface ProductCallback {
//        void onSuccess(Product product);
//        void onFailure(String error);
//    }
//
//    public void fetchProduct(String qrCode, ProductCallback callback) {
//        if (!qrCode.startsWith("https://fakestoreapi.com/products/")) {
//            callback.onFailure("QR Code không hợp lệ.");
//            return;
//        }
//
//        try {
//            int id = Integer.parseInt(qrCode.replace("https://fakestoreapi.com/products/", ""));
//            ApiService api = ApiClient.getClient().create(ApiService.class);
//            api.getProduct(id).enqueue(new Callback<Product>() {
//                @Override
//                public void onResponse(Call<Product> call, Response<Product> response) {
//                    if (response.isSuccessful() && response.body() != null) {
//                        callback.onSuccess(response.body());
//                    } else {
//                        callback.onFailure("Không tìm thấy sản phẩm.");
//                    }
//                }
//
//                @Override
//                public void onFailure(Call<Product> call, Throwable t) {
//                    callback.onFailure("Lỗi gọi API: " + t.getMessage());
//                }
//            });
//        } catch (Exception e) {
//            callback.onFailure("ID không hợp lệ.");
//        }
//    }
//}
