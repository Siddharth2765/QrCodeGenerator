package com.example.myqrcodegenerator.ui;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.myqrcodegenerator.data.AppDatabase;
import com.example.myqrcodegenerator.data.QrHistory;
import com.example.myqrcodegenerator.data.QrHistoryDao;

import java.util.List;

public class QrViewModel extends AndroidViewModel {

    private final QrHistoryDao qrHistoryDao;
    private final LiveData<List<QrHistory>> allHistory;

    public QrViewModel(@NonNull Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        qrHistoryDao = db.qrHistoryDao();
        allHistory = qrHistoryDao.getAll();
    }

    public LiveData<List<QrHistory>> getAllHistory() {
        return allHistory;
    }

    public void insert(QrHistory qrHistory) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            qrHistoryDao.insert(qrHistory);
        });
    }
}
