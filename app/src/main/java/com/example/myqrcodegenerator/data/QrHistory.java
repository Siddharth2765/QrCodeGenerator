package com.example.myqrcodegenerator.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "qr_history")
public class QrHistory {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String content;
    public long timestamp;
    public String color; // Hex string
    public String logoPath; // Path to logo image if any
    
    public QrHistory(String content, long timestamp, String color, String logoPath) {
        this.content = content;
        this.timestamp = timestamp;
        this.color = color;
        this.logoPath = logoPath;
    }
}
