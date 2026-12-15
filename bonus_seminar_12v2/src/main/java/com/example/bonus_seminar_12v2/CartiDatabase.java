package com.example.bonus_seminar_12v2;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Carte.class}, version = 1)
public abstract class CartiDatabase extends RoomDatabase {
    public abstract CartiDAO getCartiDAO();
}
