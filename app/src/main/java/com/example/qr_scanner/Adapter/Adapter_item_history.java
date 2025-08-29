package com.example.qr_scanner.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qr_scanner.Model.Item_generate;
import com.example.qr_scanner.Model.Item_history;
import com.example.qr_scanner.R;

import java.util.List;

public class Adapter_item_history extends RecyclerView.Adapter<Adapter_item_history.ItemViewHolder> {
    List<Item_history> itemHistoryList;
    IClickItemHistory iClickItemHistory;

    public Adapter_item_history(List<Item_history> itemHistoryList, IClickItemHistory iClickItemHistory) {
        this.itemHistoryList = itemHistoryList;
        this.iClickItemHistory = iClickItemHistory;
    }
    public void setData(List<Item_history> list) {
        this.itemHistoryList = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history,parent,false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Item_history itemHistory = itemHistoryList.get(position);
        if (itemHistory == null)
        {
            return;
        }
        String data_url = itemHistory.getData();
        if (data_url.length() > 20) {
            data_url = data_url.substring(0, 20) + "...";
        }
        holder.data.setText(data_url);

        holder.date.setText(itemHistory.getDate());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iClickItemHistory.onClickItemHistory(itemHistory);
            }
        });
    }

    @Override
    public int getItemCount() {
        if (itemHistoryList!=null)
        {
            return itemHistoryList.size();
        }
        return 0;
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder{
        TextView data,date;
        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            data=itemView.findViewById(R.id.tv_data_qr);
            date=itemView.findViewById(R.id.tv_date);
        }
    }
    public interface IClickItemHistory {
        void onClickItemHistory(Item_history item_history);
    }
}
