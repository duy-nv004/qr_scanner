package com.example.qr_scanner.Fragment;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.qr_scanner.Adapter.Adapter_item_generate;
import com.example.qr_scanner.Generate_text;
import com.example.qr_scanner.Generate_wifi;
import com.example.qr_scanner.Gennerate_contact;
import com.example.qr_scanner.Gennerate_email;
import com.example.qr_scanner.Gennerate_sms;
import com.example.qr_scanner.Model.Item_generate;
import com.example.qr_scanner.R;
import com.example.qr_scanner.ViewModel.GenerateViewModel;
import com.example.qr_scanner.databinding.FragmentGenerateBinding;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class FragmentGenerate extends Fragment {
    private FragmentGenerateBinding binding;
    List<Item_generate> itemGenerateList;
    GenerateViewModel viewModel;
    Adapter_item_generate adapterItemGenerate;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentGenerateBinding.inflate(inflater,container,false);
        viewModel = new ViewModelProvider(this).get(GenerateViewModel.class);

        int spanCount = getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE ? 5 : 3;
        binding.rclView.setLayoutManager(new GridLayoutManager(requireContext(), spanCount));

        adapterItemGenerate = new Adapter_item_generate(getContext(), new ArrayList<>(), item -> {
            Intent intent;
            if (item.getText().equals("Text")) {
                intent = new Intent(getContext(), Generate_text.class);
            } else if (item.getText().equals("Wi-Fi")) {
                intent = new Intent(getContext(), Generate_wifi.class);
            } else if (item.getText().equals("Contact")) {
                intent = new Intent(getContext(), Gennerate_contact.class);
            }else if (item.getText().equals("Email")) {
                intent = new Intent(getContext(), Gennerate_email.class);
            }else if (item.getText().equals("SMS")) {
                intent = new Intent(getContext(), Gennerate_sms.class);
            }else {
                return;
            }
            startActivity(intent);
        });
        binding.rclView.setAdapter(adapterItemGenerate);
        binding.viewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragmentHome = new FragmentHome();
                FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
                fragmentManager.beginTransaction()
                        .replace(R.id.fragmentLayout, fragmentHome) // fragment_container là ID của FrameLayout chứa fragment
                        .addToBackStack(null)
                        .commit();
                BottomNavigationView bottomNav = getActivity().findViewById(R.id.btn_nav);
                if (bottomNav != null) {
                    bottomNav.getMenu().setGroupCheckable(0, true, false);
                    for (int i = 0; i < bottomNav.getMenu().size(); i++) {
                        bottomNav.getMenu().getItem(i).setChecked(false);
                    }
                    bottomNav.getMenu().setGroupCheckable(0, true, true);
                }
            }
        });

        // Observe data
        viewModel.itemGenerateList.observe(getViewLifecycleOwner(), items -> {
            adapterItemGenerate.setData(items);
        });

        return binding.getRoot();
    }
}