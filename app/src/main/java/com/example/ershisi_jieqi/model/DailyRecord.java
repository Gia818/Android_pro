package com.example.ershisi_jieqi.model;

public class DailyRecord {
    private int id;
    private int userId;
    private String recordDate;
    private String diary;
    private boolean waterChecked;
    private boolean exerciseChecked;
    private boolean sleepChecked;
    private long updatedAt;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getRecordDate() { return recordDate; }
    public void setRecordDate(String recordDate) { this.recordDate = recordDate; }

    public String getDiary() { return diary; }
    public void setDiary(String diary) { this.diary = diary; }

    public boolean isWaterChecked() { return waterChecked; }
    public void setWaterChecked(boolean waterChecked) { this.waterChecked = waterChecked; }

    public boolean isExerciseChecked() { return exerciseChecked; }
    public void setExerciseChecked(boolean exerciseChecked) { this.exerciseChecked = exerciseChecked; }

    public boolean isSleepChecked() { return sleepChecked; }
    public void setSleepChecked(boolean sleepChecked) { this.sleepChecked = sleepChecked; }

    public long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(long updatedAt) { this.updatedAt = updatedAt; }
}
