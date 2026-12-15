package com.example.bonus_seminar11;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface UserDAO {

    @Insert
    void insertUser(User user);

    @Query("SELECT * FROM Users")
    List<User> getAllUsers();

    @Update
    void update(User user);

    @Delete
    void delete (User user);
}
