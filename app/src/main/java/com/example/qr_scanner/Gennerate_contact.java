package com.example.qr_scanner;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qr_scanner.View.Show_qr;
import com.example.qr_scanner.databinding.ActivityGennerateContactBinding;

public class Gennerate_contact extends AppCompatActivity {
    ActivityGennerateContactBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGennerateContactBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.viewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        binding.btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nameConact = binding.edtContactInput.getText().toString().trim();
                String phone = binding.edtPhoneInput.getText().toString().trim();

                if (nameConact.isEmpty() || phone.isEmpty()) {
                    binding.edtContactInput.setError("Enter to name");
                    binding.edtPhoneInput.setError("Enter number phone");
                    return;
                }

                String qrData = "tel:+84" + phone + ";name:" + nameConact +";;";
                Intent intent = new Intent(Gennerate_contact.this, Show_qr.class);
                String encodedData = Uri.encode(qrData); // đổi sang encodeData ko bị mất dấu +
                intent.putExtra("qr_data",encodedData);
                startActivity(intent);
            }
        });
    }

}