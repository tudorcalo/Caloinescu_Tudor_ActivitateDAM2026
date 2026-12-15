package com.example.bonus_seminar_12v2;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import javax.security.auth.callback.Callback;

@Dao
public interface CartiDAO {

    @Insert
    void insertCarte(Carte c);

    @Query("SELECT * FROM Carti")
    List<Carte> getAllBooks();

    @Query("SELECT * FROM Carti WHERE stoc > 0 order by stoc DESC")
    List<Carte> getInStockBooks();


//    @Query("SELECT * FROM Produse WHERE price > :pretMinim ORDER BY price DESC")
//    List<Produs> getProduseFiltrate(double pretMinim);

    @Update
    void update(Carte c);

    @Delete
    void delete (Carte c);
}
