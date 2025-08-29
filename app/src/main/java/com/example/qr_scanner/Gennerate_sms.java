package com.example.qr_scanner;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qr_scanner.View.Show_qr;
import com.example.qr_scanner.databinding.ActivityGennerateSmsBinding;

public class Gennerate_sms extends AppCompatActivity {
    private ActivityGennerateSmsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGennerateSmsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.btnGenerate.setOnClickListener(v->generateQRCode());
        binding.viewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void generateQRCode() {
        String numberPhone = binding.edtSmsInput.getText().toString().trim();
        String message = binding.edtMessageInput.getText().toString().trim();

        if (numberPhone.isEmpty()) {
            binding.edtSmsInput.setError("Enter to number phone");
            return;
        }

        String qrData = "SMSTO:+84" + numberPhone + ":" + message;
        Intent intent = new Intent(this, Show_qr.class);
        String encodedData = Uri.encode(qrData); // đổi sang encodeData ko bị mất dấu +
        intent.putExtra("qr_data",encodedData);
        startActivity(intent);
    }
}