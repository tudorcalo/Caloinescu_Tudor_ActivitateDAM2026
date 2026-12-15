package com.example.bonus_seminar11;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {User.class}, version = 3)
public abstract class UserDatabase extends RoomDatabase {
    public abstract UserDAO getUserDAO();
}
