package com.example.qr_scanner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qr_scanner.View.Show_qr;
import com.example.qr_scanner.databinding.ActivityGenerateTextBinding;

public class Generate_text extends AppCompatActivity {
    private ActivityGenerateTextBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGenerateTextBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = binding.edtInput.getText().toString().trim();
                if (!text.isEmpty()) {
                    Intent intent = new Intent(Generate_text.this, Show_qr.class);
                    intent.putExtra("qr_data", text);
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