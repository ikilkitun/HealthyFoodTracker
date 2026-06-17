package com.example.healthyfoodtracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ProfileActivity extends AppCompatActivity {

    private TextInputEditText editTextName, editTextAge, editTextHeight, editTextWeight;
    private MaterialButton buttonSaveProfile, buttonBackToMain, buttonLogout;
    private TextView textViewProfileData;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        editTextName = findViewById(R.id.editTextName);
        editTextAge = findViewById(R.id.editTextAge);
        editTextHeight = findViewById(R.id.editTextHeight);
        editTextWeight = findViewById(R.id.editTextWeight);
        buttonSaveProfile = findViewById(R.id.buttonSaveProfile);
        buttonBackToMain = findViewById(R.id.buttonBackToMain);
        buttonLogout = findViewById(R.id.buttonLogout);
        textViewProfileData = findViewById(R.id.textViewProfileData);

        sharedPreferences = getSharedPreferences("UserProfile", MODE_PRIVATE);

        loadProfileData();

        buttonSaveProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProfileData();
            }
        });

        buttonBackToMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Кнопка выхода
        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logout();
            }
        });
    }

    private void saveProfileData() {
        String name = editTextName.getText().toString().trim();
        String age = editTextAge.getText().toString().trim();
        String height = editTextHeight.getText().toString().trim();
        String weight = editTextWeight.getText().toString().trim();

        if (name.isEmpty() || age.isEmpty() || height.isEmpty() || weight.isEmpty()) {
            if (name.isEmpty()) editTextName.setError("Введите имя");
            if (age.isEmpty()) editTextAge.setError("Введите возраст");
            if (height.isEmpty()) editTextHeight.setError("Введите рост");
            if (weight.isEmpty()) editTextWeight.setError("Введите вес");
            return;
        }

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("name", name);
        editor.putString("age", age);
        editor.putString("height", height);
        editor.putString("weight", weight);
        editor.apply();

        displayProfileData(name, age, height, weight);
        textViewProfileData.setText("✅ Данные сохранены!");
        textViewProfileData.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
    }

    private void loadProfileData() {
        String name = sharedPreferences.getString("name", "");
        String age = sharedPreferences.getString("age", "");
        String height = sharedPreferences.getString("height", "");
        String weight = sharedPreferences.getString("weight", "");

        if (!name.isEmpty() && !age.isEmpty() && !height.isEmpty() && !weight.isEmpty()) {
            editTextName.setText(name);
            editTextAge.setText(age);
            editTextHeight.setText(height);
            editTextWeight.setText(weight);
            displayProfileData(name, age, height, weight);
        } else {
            textViewProfileData.setText("📌 Заполните данные и нажмите 'Сохранить'");
            textViewProfileData.setTextColor(getResources().getColor(android.R.color.darker_gray));
        }
    }

    private void displayProfileData(String name, String age, String height, String weight) {
        String data = "👤 Имя: " + name + "\n" +
                "🎂 Возраст: " + age + " лет\n" +
                "📏 Рост: " + height + " см\n" +
                "⚖️ Вес: " + weight + " кг";
        textViewProfileData.setText(data);
        textViewProfileData.setTextColor(getResources().getColor(android.R.color.black));
    }

    private void logout() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("isLoggedIn", false);
        editor.apply();

        Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}