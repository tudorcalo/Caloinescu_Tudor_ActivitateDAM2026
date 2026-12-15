package com.example.bonus_seminar12;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Produs.class}, version = 1)
public abstract class ProdusDatabase extends RoomDatabase {
        public abstract ProdusDAO getProdusDAO();
}
