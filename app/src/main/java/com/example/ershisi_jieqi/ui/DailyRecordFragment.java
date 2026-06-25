package com.example.ershisi_jieqi.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ershisi_jieqi.R;
import com.example.ershisi_jieqi.adapter.DailyRecordAdapter;
import com.example.ershisi_jieqi.data.PreferenceManager;
import com.example.ershisi_jieqi.data.SolarTermDbHelper;
import com.example.ershisi_jieqi.model.DailyRecord;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class DailyRecordFragment extends Fragment {

    private TextView tvRecordDate, btnPickDate, btnSaveRecord, tvEmptyRecords;
    private EditText etDiary;
    private CheckBox cbWater, cbExercise, cbSleep;
    private RecyclerView rvDailyRecords;
    private DailyRecordAdapter adapter;
    private SolarTermDbHelper dbHelper;
    private int userId;
    private String currentDate;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_daily_record, container, false);
        dbHelper = new SolarTermDbHelper(getContext());
        userId = PreferenceManager.getInstance(getContext()).getCurrentUserId();

        initViews(view);
        currentDate = dateFormat.format(Calendar.getInstance().getTime());
        rvDailyRecords.setLayoutManager(new LinearLayoutManager(getContext()));

        btnPickDate.setOnClickListener(v -> showDatePicker());
        tvRecordDate.setOnClickListener(v -> showDatePicker());
        btnSaveRecord.setOnClickListener(v -> saveRecord());

        loadRecord(currentDate);
        loadRecentRecords();
        return view;
    }

    private void initViews(View view) {
        tvRecordDate = view.findViewById(R.id.tv_record_date);
        btnPickDate = view.findViewById(R.id.btn_pick_date);
        btnSaveRecord = view.findViewById(R.id.btn_save_record);
        tvEmptyRecords = view.findViewById(R.id.tv_empty_records);
        etDiary = view.findViewById(R.id.et_diary);
        cbWater = view.findViewById(R.id.cb_water);
        cbExercise = view.findViewById(R.id.cb_exercise);
        cbSleep = view.findViewById(R.id.cb_sleep);
        rvDailyRecords = view.findViewById(R.id.rv_daily_records);
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        try {
            calendar.setTime(dateFormat.parse(currentDate));
        } catch (ParseException ignored) {
        }

        DatePickerDialog dialog = new DatePickerDialog(
                requireContext(),
                (view, year, month, dayOfMonth) -> {
                    Calendar selected = Calendar.getInstance();
                    selected.set(year, month, dayOfMonth);
                    loadRecord(dateFormat.format(selected.getTime()));
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        dialog.show();
    }

    private void loadRecord(String recordDate) {
        currentDate = recordDate;
        tvRecordDate.setText(recordDate);

        DailyRecord record = dbHelper.getDailyRecord(userId, recordDate);
        if (record == null) {
            etDiary.setText("");
            cbWater.setChecked(false);
            cbExercise.setChecked(false);
            cbSleep.setChecked(false);
            return;
        }

        etDiary.setText(record.getDiary());
        cbWater.setChecked(record.isWaterChecked());
        cbExercise.setChecked(record.isExerciseChecked());
        cbSleep.setChecked(record.isSleepChecked());
    }

    private void saveRecord() {
        String diary = etDiary.getText().toString().trim();
        boolean hasCheck = cbWater.isChecked() || cbExercise.isChecked() || cbSleep.isChecked();
        if (TextUtils.isEmpty(diary) && !hasCheck) {
            Toast.makeText(getContext(), "请先写日记或完成至少一项打卡", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean success = dbHelper.saveDailyRecord(
                userId,
                currentDate,
                diary,
                cbWater.isChecked(),
                cbExercise.isChecked(),
                cbSleep.isChecked()
        );

        if (success) {
            Toast.makeText(getContext(), "记录已保存", Toast.LENGTH_SHORT).show();
            loadRecentRecords();
        } else {
            Toast.makeText(getContext(), "保存失败，请稍后重试", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadRecentRecords() {
        List<DailyRecord> records = dbHelper.getDailyRecordsByUser(userId);
        tvEmptyRecords.setVisibility(records.isEmpty() ? View.VISIBLE : View.GONE);
        rvDailyRecords.setVisibility(records.isEmpty() ? View.GONE : View.VISIBLE);

        if (adapter == null) {
            adapter = new DailyRecordAdapter(new ArrayList<>(records), record -> {
                loadRecord(record.getRecordDate());
                showRecordDialog(record);
            });
            rvDailyRecords.setAdapter(adapter);
        } else {
            adapter.updateList(records);
        }
    }

    private void showRecordDialog(DailyRecord record) {
        String message = buildDialogMessage(record);
        new AlertDialog.Builder(requireContext())
                .setTitle(record.getRecordDate())
                .setMessage(message)
                .setPositiveButton("打开编辑", null)
                .show();
    }

    private String buildDialogMessage(DailyRecord record) {
        StringBuilder builder = new StringBuilder();
        builder.append(TextUtils.isEmpty(record.getDiary()) ? "未填写日记" : record.getDiary());
        builder.append("\n\n");
        builder.append(record.isWaterChecked() ? "已打卡：喝水\n" : "未打卡：喝水\n");
        builder.append(record.isExerciseChecked() ? "已打卡：运动\n" : "未打卡：运动\n");
        builder.append(record.isSleepChecked() ? "已打卡：早睡" : "未打卡：早睡");
        return builder.toString();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (dbHelper != null) {
            loadRecentRecords();
        }
    }
}
