package com.example.bonus_seminar12;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;


@Dao
public interface ProdusDAO {
    @Insert
        void insertUser(Produs produs);

        @Query("SELECT * FROM Produse")
        List<Produs> getAllProduse();

        @Query("SELECT * FROM Produse WHERE price >= :pretMin ORDER by price DESC")
        List<Produs> getProduseFiltrate(double pretMin);


        @Update
        void update(Produs produs);

        @Delete
        void delete (Produs produs);
}
