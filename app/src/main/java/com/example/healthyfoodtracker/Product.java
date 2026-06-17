package com.example.healthyfoodtracker;
public class Product {
    private String name;
    private int calories;

    // Конструктор
    public Product(String name, int calories) {
        this.name = name;
        this.calories = calories;
    }

    // Геттеры (чтобы получать данные)
    public String getName() {
        return name;
    }

    public int getCalories() {
        return calories;
    }
}

