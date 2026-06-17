package com.example.healthyfoodtracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText editTextProduct, editTextCalories;
    private MaterialButton buttonAdd, buttonClearAll;
    private LinearLayout buttonProfile;
    private RecyclerView recyclerView;
    private TextView textViewTotal;

    private List<Product> productList = new ArrayList<>();
    private ProductAdapter adapter;
    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dataManager = new DataManager(this);

        editTextProduct = findViewById(R.id.editTextProduct);
        editTextCalories = findViewById(R.id.editTextCalories);
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonClearAll = findViewById(R.id.buttonClearAll);
        buttonProfile = findViewById(R.id.buttonProfile);
        recyclerView = findViewById(R.id.recyclerViewProducts);
        textViewTotal = findViewById(R.id.textViewTotal);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(productList);
        recyclerView.setAdapter(adapter);

        // ЗАГРУЖАЕМ СОХРАНЕННЫЙ СПИСОК (БЕЗ ПРИМЕРОВ)
        loadProductList();

        // Кнопка добавления продукта
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editTextProduct.getText().toString().trim();
                String caloriesStr = editTextCalories.getText().toString().trim();

                if (name.isEmpty() || caloriesStr.isEmpty()) {
                    if (name.isEmpty()) {
                        editTextProduct.setError("Введите название");
                    }
                    if (caloriesStr.isEmpty()) {
                        editTextCalories.setError("Введите калории");
                    }
                    return;
                }

                try {
                    int calories = Integer.parseInt(caloriesStr);
                    Product newProduct = new Product(name, calories);
                    productList.add(newProduct);

                    editTextProduct.setText("");
                    editTextCalories.setText("");
                    editTextProduct.clearFocus();

                    recyclerView.smoothScrollToPosition(productList.size() - 1);
                    updateUI();
                } catch (NumberFormatException e) {
                    editTextCalories.setError("Введите число");
                }
            }
        });

        // Кнопка очистки списка
        buttonClearAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (productList.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Список уже пуст", Toast.LENGTH_SHORT).show();
                    return;
                }

                new MaterialAlertDialogBuilder(MainActivity.this)
                        .setTitle("🗑️ Очистить список")
                        .setMessage("Вы уверены, что хотите удалить все продукты?")
                        .setIcon(android.R.drawable.ic_menu_delete)
                        .setPositiveButton("Очистить", (dialog, which) -> {
                            productList.clear();
                            updateUI();
                            Toast.makeText(MainActivity.this, "Все продукты удалены", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Отмена", null)
                        .show();
            }
        });

        // Кнопка перехода в профиль
        buttonProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProductList();
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });
    }

    // ===== МЕТОДЫ ДЛЯ СОХРАНЕНИЯ И ЗАГРУЗКИ =====

    private void saveProductList() {
        dataManager.saveProducts(productList);
    }

    // ЗАГРУЗКА СПИСКА БЕЗ ПРИМЕРОВ
    private void loadProductList() {
        List<Product> savedProducts = dataManager.loadProducts();
        if (!savedProducts.isEmpty()) {
            productList.clear();
            productList.addAll(savedProducts);
        }
        // ЕСЛИ СПИСОК ПУСТ — ОСТАВЛЯЕМ ПУСТЫМ
        updateUI();
    }

    private void updateUI() {
        adapter.notifyDataSetChanged();

        int total = 0;
        for (Product p : productList) {
            total += p.getCalories();
        }

        textViewTotal.setText(String.valueOf(total));
        saveProductList();
    }

    // ===== ЖИЗНЕННЫЙ ЦИКЛ АКТИВНОСТИ =====

    @Override
    protected void onPause() {
        super.onPause();
        saveProductList();
    }

    @Override
    protected void onStop() {
        super.onStop();
        saveProductList();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        saveProductList();
    }
}