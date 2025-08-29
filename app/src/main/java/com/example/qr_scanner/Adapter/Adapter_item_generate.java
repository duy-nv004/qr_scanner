package com.example.qr_scanner.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qr_scanner.Model.Item_generate;
import com.example.qr_scanner.R;

import java.util.List;

public class Adapter_item_generate extends RecyclerView.Adapter<Adapter_item_generate.ItemViewHolder> {
    Context context;

    List<Item_generate> itemGenerateList;

    IClickItemGenerate itemGenerate;

    public Adapter_item_generate(Context context, List<Item_generate> itemGenerateList, IClickItemGenerate itemGenerate) {
        this.context = context;
        this.itemGenerateList = itemGenerateList;
        this.itemGenerate = itemGenerate;
    }
    public void setData(List<Item_generate> newData) {
        this.itemGenerateList = newData;
        notifyDataSetChanged();
    }


    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_generate,parent,false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Item_generate item_generate = itemGenerateList.get(position);
        if (item_generate == null)
        {
            return;
        }
        holder.imageView.setImageResource(item_generate.getImg());
        holder.textView.setText(item_generate.getText());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                itemGenerate.onClickItemGennerate(item_generate);
            }
        });
    }

    @Override
    public int getItemCount() {
        if (itemGenerateList != null){
            return itemGenerateList.size();
        }
        return 0;
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        ImageView imageView;
        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            textView=itemView.findViewById(R.id.tv_generate_textqr);
            imageView=itemView.findViewById(R.id.img_generate_textqr);
        }
    }
    public interface IClickItemGenerate {
        void onClickItemGennerate(Item_generate itemGenerate);
    }
}
