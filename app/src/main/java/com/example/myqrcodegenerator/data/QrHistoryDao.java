package com.example.myqrcodegenerator.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface QrHistoryDao {
    @Query("SELECT * FROM qr_history ORDER BY timestamp DESC")
    LiveData<List<QrHistory>> getAll();

    @Insert
    void insert(QrHistory qrHistory);

    @Delete
    void delete(QrHistory qrHistory);

    @Query("DELETE FROM qr_history")
    void deleteAll();
}
