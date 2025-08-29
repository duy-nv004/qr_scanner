package com.example.qr_scanner;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import com.bumptech.glide.Glide;
//import com.example.qr_scanner.databinding.ActivityProductDetailBinding;
//
//public class ProductDetailActivity extends AppCompatActivity {
//    private ActivityProductDetailBinding binding;
////    private ImageView productImage;
////    private TextView productName, productPrice, productDescription, productCategory;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        binding = ActivityProductDetailBinding.inflate(getLayoutInflater());
//        setContentView(binding.getRoot());
//
////        productImage = findViewById(R.id.imv_img);
////        productName = findViewById(R.id.tv_title);
////        productPrice = findViewById(R.id.tv_price);
////        productDescription = findViewById(R.id.tv_decsription);
////        productCategory = findViewById(R.id.tv_category);
//
//        // Lấy dữ liệu từ Intent
//        Intent intent = getIntent();
//        String title = intent.getStringExtra("name");
//        String price = intent.getStringExtra("price");
//        String description = intent.getStringExtra("description");
//        String image = intent.getStringExtra("image");
//        String category = intent.getStringExtra("category");
//
//        // Hiển thị dữ liệu
//        binding.tvTitle.setText(title);
//        binding.tvPrice.setText("Giá: " + price + "đ");
//        binding.tvDecsription.setText(description);
//        binding.tvCategory.setText("Danh mục: " + category);
//
//        // Load ảnh bằng Glide
//        Glide.with(this).load(image).into(binding.imvImg);
//    }
//}
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.example.qr_scanner.ViewModel.ProductDetailViewModel;
import com.example.qr_scanner.databinding.ActivityProductDetailBinding;

public class ProductDetailActivity extends AppCompatActivity {
    private ActivityProductDetailBinding binding;
    private ProductDetailViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProductDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        // Khởi tạo ViewModel
        viewModel = new ViewModelProvider(this).get(ProductDetailViewModel.class);

        // Lấy dữ liệu từ Intent
        Intent intent = getIntent();
        String title = intent.getStringExtra("name");
        String price = intent.getStringExtra("price");
        String description = intent.getStringExtra("description");
        String image = intent.getStringExtra("image");
        String category = intent.getStringExtra("category");

        viewModel.setProductData(title, price, description, image, category);

        // Quan sát và hiển thị dữ liệu
        viewModel.getName().observe(this, name -> binding.tvTitle.setText(name));
        viewModel.getPrice().observe(this, priceText -> binding.tvPrice.setText("Giá: " + priceText + "đ"));
        viewModel.getDescription().observe(this, desc -> binding.tvDecsription.setText(desc));
        viewModel.getCategory().observe(this, cat -> binding.tvCategory.setText("Danh mục: " + cat));
        viewModel.getImage().observe(this, img -> Glide.with(this).load(img).into(binding.imvImg));

        binding.viewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}

