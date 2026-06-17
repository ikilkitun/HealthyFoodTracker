package com.example.healthyfoodtracker;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final String PREF_NAME = "FoodData";
    private static final String KEY_PRODUCTS = "products";
    private static final String KEY_TOTAL_CALORIES = "total_calories";

    private SharedPreferences sharedPreferences;
    private Gson gson;

    public DataManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    // Сохранение списка продуктов
    public void saveProducts(List<Product> productList) {
        String json = gson.toJson(productList);
        sharedPreferences.edit().putString(KEY_PRODUCTS, json).apply();
    }

    // Загрузка списка продуктов
    public List<Product> loadProducts() {
        String json = sharedPreferences.getString(KEY_PRODUCTS, "");
        if (json.isEmpty()) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<List<Product>>() {}.getType();
        return gson.fromJson(json, type);
    }

    // Сохранение общей суммы калорий (опционально)
    public void saveTotalCalories(int total) {
        sharedPreferences.edit().putInt(KEY_TOTAL_CALORIES, total).apply();
    }

    // Загрузка общей суммы калорий (опционально)
    public int loadTotalCalories() {
        return sharedPreferences.getInt(KEY_TOTAL_CALORIES, 0);
    }

    // Очистка всех данных
    public void clearAllData() {
        sharedPreferences.edit().clear().apply();
    }
}
