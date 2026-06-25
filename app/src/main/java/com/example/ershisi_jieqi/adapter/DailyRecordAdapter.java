package com.example.ershisi_jieqi.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ershisi_jieqi.R;
import com.example.ershisi_jieqi.model.DailyRecord;

import java.util.List;

public class DailyRecordAdapter extends RecyclerView.Adapter<DailyRecordAdapter.ViewHolder> {

    private List<DailyRecord> recordList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(DailyRecord record);
    }

    public DailyRecordAdapter(List<DailyRecord> recordList, OnItemClickListener listener) {
        this.recordList = recordList;
        this.listener = listener;
    }

    public void updateList(List<DailyRecord> newList) {
        this.recordList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_daily_record, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DailyRecord record = recordList.get(position);
        holder.tvDate.setText(record.getRecordDate());

        String diary = record.getDiary();
        if (TextUtils.isEmpty(diary)) {
            holder.tvSummary.setText("未填写日记");
        } else {
            holder.tvSummary.setText(diary);
        }

        holder.tvChecks.setText(buildChecksText(record));
        holder.itemView.setOnClickListener(v -> listener.onItemClick(record));
    }

    private String buildChecksText(DailyRecord record) {
        StringBuilder builder = new StringBuilder();
        builder.append(record.isWaterChecked() ? "喝水已完成" : "喝水未完成");
        builder.append("  |  ");
        builder.append(record.isExerciseChecked() ? "运动已完成" : "运动未完成");
        builder.append("  |  ");
        builder.append(record.isSleepChecked() ? "早睡已打卡" : "早睡未打卡");
        return builder.toString();
    }

    @Override
    public int getItemCount() {
        return recordList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvSummary, tvChecks;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tv_record_date);
            tvSummary = itemView.findViewById(R.id.tv_record_summary);
            tvChecks = itemView.findViewById(R.id.tv_record_checks);
        }
    }
}
