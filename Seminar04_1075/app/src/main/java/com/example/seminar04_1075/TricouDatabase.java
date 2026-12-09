package com.example.seminar04_1075;


import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Tricou.class}, version = 1)
public abstract class TricouDatabase extends RoomDatabase {
    public abstract TricouriDAO getTricouDAO();
}
