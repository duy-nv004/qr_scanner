package com.example.qr_scanner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qr_scanner.View.Show_qr;
import com.example.qr_scanner.databinding.ActivityGenerateWifiBinding;

public class Generate_wifi extends AppCompatActivity {
    private ActivityGenerateWifiBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGenerateWifiBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = binding.edtNetworkInput.getText().toString();
                String password = binding.edtPasswordInput.getText().toString();

                if (!name.isEmpty()) {
                    String qrData = "WIFI:S:" + name + ";T:WPA;P:" + password+";;";

                    Intent intent = new Intent(Generate_wifi.this, Show_qr.class);
                    intent.putExtra("qr_data", qrData);
                    startActivity(intent);
                }
            }
        });
        binding.viewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}