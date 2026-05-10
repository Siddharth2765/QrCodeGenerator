package com.example.myqrcodegenerator.ui;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myqrcodegenerator.R;
import com.example.myqrcodegenerator.data.QrHistory;
import com.example.myqrcodegenerator.logic.QrGeneratorManager;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private List<QrHistory> historyList = new ArrayList<>();

    public void setHistoryList(List<QrHistory> historyList) {
        this.historyList = historyList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_qr_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        QrHistory history = historyList.get(position);
        holder.tvContent.setText(history.content);
        holder.tvDate.setText(DateFormat.getDateTimeInstance().format(new Date(history.timestamp)));

        int color = Color.BLACK;
        try {
            color = Color.parseColor(history.color);
        } catch (Exception ignored) {}

        Drawable drawable = QrGeneratorManager.generateQrDrawable(holder.itemView.getContext(), history.content, color, null);
        holder.ivQr.setImageDrawable(drawable);
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivQr;
        TextView tvContent;
        TextView tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivQr = itemView.findViewById(R.id.iv_history_qr);
            tvContent = itemView.findViewById(R.id.tv_history_content);
            tvDate = itemView.findViewById(R.id.tv_history_date);
        }
    }
}
