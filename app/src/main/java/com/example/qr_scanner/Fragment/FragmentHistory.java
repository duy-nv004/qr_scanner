package com.example.qr_scanner.Fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.qr_scanner.Adapter.Adapter_item_history;
import com.example.qr_scanner.History_detail;
import com.example.qr_scanner.R;
import com.example.qr_scanner.ViewModel.HistoryViewModel;
import com.example.qr_scanner.databinding.FragmentHistoryBinding;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

//public class FragmentHistory extends Fragment {
//    FragmentHistoryBinding binding;
//    List<Item_history> itemHistoryList = new ArrayList<>();
//    Adapter_item_history adapterItemHistory;
//
//    @Override
//    public View onCreateView(LayoutInflater inflater, ViewGroup container,
//                             Bundle savedInstanceState) {
//        binding = FragmentHistoryBinding.inflate(inflater, container, false);
//
//        binding.rclView.setLayoutManager(new LinearLayoutManager(getContext()));
//        adapterItemHistory= new Adapter_item_history(itemHistoryList, new Adapter_item_history.IClickItemHistory() {
//            @Override
//            public void onClickItemHistory(Item_history item_history) {
//                 Intent intent = new Intent(getContext(), History_detail.class);
//                intent.putExtra("date",item_history.getDate());
//                intent.putExtra("data",item_history.getData());
//                 startActivity(intent);
//            }
//        });
//        binding.rclView.setAdapter(adapterItemHistory);
//
//        // Gọi hàm load dữ liệu từ database
//        loadDataFromDatabase();
//
//        return binding.getRoot();
//    }
//
//    private void loadDataFromDatabase() {
//        History_database.databaseWriteExecutor.execute(() -> {
//            List<Item_history> historyList = History_database
//                    .getDatabase(requireContext())
//                    .itemHistoryDao()
//                    .getAllHistory();
//
//            // Cập nhật UI trên main thread
//            requireActivity().runOnUiThread(() -> {
//                itemHistoryList.clear();
//                itemHistoryList.addAll(historyList);
//                adapterItemHistory.notifyDataSetChanged();
//            });
//        });
//    }
//}
public class FragmentHistory extends Fragment {
    private FragmentHistoryBinding binding;
    private Adapter_item_history adapterItemHistory;
    private HistoryViewModel viewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHistoryBinding.inflate(inflater, container, false);

        // Khởi tạo ViewModel
        viewModel = new ViewModelProvider(this).get(HistoryViewModel.class);

        // Setup RecyclerView
        adapterItemHistory = new Adapter_item_history(new ArrayList<>(), item -> {
            Intent intent = new Intent(getContext(), History_detail.class);
            intent.putExtra("date", item.getDate());
            intent.putExtra("data", item.getData());
            startActivity(intent);
        });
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
        binding.rclView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rclView.setAdapter(adapterItemHistory);

        // Lắng nghe dữ liệu từ ViewModel
        viewModel.historyList.observe(getViewLifecycleOwner(), itemHistories -> {
            adapterItemHistory.setData(itemHistories);
        });
        
        // Gọi ViewModel load dữ liệu
        viewModel.loadHistory(requireContext());

        return binding.getRoot();
    }
}

