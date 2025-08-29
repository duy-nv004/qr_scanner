package com.example.qr_scanner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qr_scanner.View.Show_qr;
import com.example.qr_scanner.databinding.ActivityGennerateEmailBinding;

public class Gennerate_email extends AppCompatActivity {
    private ActivityGennerateEmailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGennerateEmailBinding.inflate(getLayoutInflater());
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
        String toMail = binding.edtToEmailInput.getText().toString().trim();
        String sub = binding.edtSubInput.getText().toString().trim();
        String content = binding.edtContentInput.getText().toString().trim();

        if (toMail.isEmpty() || sub.isEmpty() || content.isEmpty()) {
            binding.edtToEmailInput.setError("Enter to mail");
            binding.edtSubInput.setError("Enter subject mail");
            binding.edtContentInput.setError("Enter content mail");
            return;
        }

        String qrData = "MATMSG:TO:" + toMail + ";SUB:" + sub + ";BODY:" + content + ";;";
        Intent intent = new Intent(this, Show_qr.class);
        intent.putExtra("qr_data",qrData);
        startActivity(intent);
    }
}