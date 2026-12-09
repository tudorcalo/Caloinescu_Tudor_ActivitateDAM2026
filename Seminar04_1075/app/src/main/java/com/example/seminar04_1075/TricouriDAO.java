package com.example.seminar04_1075;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TricouriDAO {

    @Insert
    void insertTricou(Tricou tricou);

    @Query("SELECT * FROM Tricouri")
    List<Tricou> getAllTricouri();

    @Update
    void update(Tricou tricou);

    @Delete
    void delete(Tricou tricou);
}
