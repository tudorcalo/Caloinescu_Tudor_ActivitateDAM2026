package com.example.bonus_seminar12;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Produse")
public class Produs {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String category;
    private double price;
    private int stock;

    public Produs(String title, String category, double price, int stock) {
        this.title = title;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Produs{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                '}';
    }
}
