package com.example.bonus_seminar_12v2;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Carti")
public class Carte {

    @PrimaryKey (autoGenerate = true)
    private int id;

    private String cod;
    private String titlu;
    private double pret;
    private int stoc;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public int getStoc() {
        return stoc;
    }

    public void setStoc(int stoc) {
        this.stoc = stoc;
    }

    public Carte( String cod, String titlu, double pret, int stoc) {
        this.cod = cod;
        this.titlu = titlu;
        this.pret = pret;
        this.stoc = stoc;
    }

    @Override
    public String toString() {
        return "Carte{" +
                "id=" + id +
                ", cod='" + cod + '\'' +
                ", titlu='" + titlu + '\'' +
                ", pret=" + pret +
                ", stoc=" + stoc +
                '}';
    }
}
