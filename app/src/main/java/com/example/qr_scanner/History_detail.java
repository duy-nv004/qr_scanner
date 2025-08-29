package com.example.qr_scanner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qr_scanner.View.Show_qr;
import com.example.qr_scanner.databinding.ActivityHistoryDetailBinding;

public class History_detail extends AppCompatActivity {
    private ActivityHistoryDetailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHistoryDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        String data_url = getIntent().getStringExtra("data");
        binding.tvShowQr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String qr_data = getIntent().getStringExtra("data");
                Intent intent = new Intent(History_detail.this, Show_qr.class);
                intent.putExtra("qr_data", qr_data);
                startActivity(intent);
            }
        });
        if(data_url.length()>45){
            data_url=data_url.substring(0,45)+ "...";
        }
        binding.tvDataUrl.setText(data_url);
        binding.tvDate.setText(getIntent().getStringExtra("date"));
        binding.viewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}