//
package com.example.qr_scanner.View;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.example.qr_scanner.ViewModel.ShowQrViewModel;
import com.example.qr_scanner.databinding.ActivityShowQrBinding;

import java.io.File;

public class Show_qr extends AppCompatActivity {
    private ActivityShowQrBinding binding;
    private ShowQrViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityShowQrBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this, new ViewModelProvider.AndroidViewModelFactory(getApplication()))
                .get(ShowQrViewModel.class);

        // Nhận dữ liệu từ Intent và khởi tạo QR
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("qr_data")) {
            String qrData = intent.getStringExtra("qr_data");
            viewModel.generateQrUrl(qrData);
        }

        // Load QR vào ImageView
        viewModel.qrUrl.observe(this, url -> Glide.with(this).load(url).into(binding.qrCodeImage));

        // Hiển thị Toast
        viewModel.toastMessage.observe(this, msg -> Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());

        // Xử lý button
        binding.viewBack.setOnClickListener(view -> {
            startActivity(new Intent(Show_qr.this, HomeActivity.class));
        });

        binding.viewShareQr.setOnClickListener(view -> shareFullScreen());

        binding.viewSaveQr.setOnClickListener(v -> {
            Bitmap bitmap = viewModel.getBitmapFromView(binding.main);
            viewModel.saveQrImageToGallery(bitmap);
        });
    }

    private void shareFullScreen() {
        Bitmap bitmap = viewModel.getBitmapFromView(binding.main);
        File file = viewModel.saveBitmapToCache(bitmap);

        if (file != null) {
            Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".provider", file);
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("image/png");
            shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(Intent.createChooser(shareIntent, "Chia sẻ giao diện QR"));
        } else {
            Toast.makeText(this, "Không thể lưu ảnh để chia sẻ", Toast.LENGTH_SHORT).show();
        }
    }
}
