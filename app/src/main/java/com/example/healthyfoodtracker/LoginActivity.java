package com.example.healthyfoodtracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText editTextEmail, editTextPassword, editTextConfirmPassword;
    private TextInputLayout layoutConfirmPassword;
    private MaterialButton buttonLogin, buttonToggleMode, buttonGuest;
    private TextView textViewTitle;

    private SharedPreferences sharedPreferences;
    private boolean isLoginMode = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Инициализация элементов
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextConfirmPassword = findViewById(R.id.editTextConfirmPassword);
        layoutConfirmPassword = findViewById(R.id.layoutConfirmPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        buttonToggleMode = findViewById(R.id.buttonToggleMode);
        buttonGuest = findViewById(R.id.buttonGuest);
        textViewTitle = findViewById(R.id.textViewTitle);

        // SharedPreferences для сохранения данных
        sharedPreferences = getSharedPreferences("UserProfile", MODE_PRIVATE);

        // Проверка: если пользователь уже залогинен, сразу переходим в главное меню
        if (sharedPreferences.getBoolean("isLoggedIn", false)) {
            startMainActivity();
            finish();
        }

        // Кнопка Войти/Зарегистрироваться
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isLoginMode) {
                    loginUser();
                } else {
                    registerUser();
                }
            }
        });

        // Кнопка переключения режима
        buttonToggleMode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleMode();
            }
        });

        // Кнопка гостевого входа
        buttonGuest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guestLogin();
            }
        });
    }

    private void loginUser() {
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            if (email.isEmpty()) editTextEmail.setError("Введите email");
            if (password.isEmpty()) editTextPassword.setError("Введите пароль");
            return;
        }

        // Проверка сохраненных данных
        String savedEmail = sharedPreferences.getString("email", "");
        String savedPassword = sharedPreferences.getString("password", "");

        if (email.equals(savedEmail) && password.equals(savedPassword)) {
            // Вход успешен
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("isLoggedIn", true);
            editor.apply();

            startMainActivity();
            finish();
        } else {
            editTextEmail.setError("Неверный email или пароль");
            editTextEmail.setText("");
            editTextPassword.setText("");
        }
    }

    private void registerUser() {
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();
        String confirmPassword = editTextConfirmPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            if (email.isEmpty()) editTextEmail.setError("Введите email");
            if (password.isEmpty()) editTextPassword.setError("Введите пароль");
            if (confirmPassword.isEmpty()) editTextConfirmPassword.setError("Подтвердите пароль");
            return;
        }

        if (!password.equals(confirmPassword)) {
            editTextConfirmPassword.setError("Пароли не совпадают");
            return;
        }

        if (password.length() < 6) {
            editTextPassword.setError("Пароль должен быть не менее 6 символов");
            return;
        }

        // Сохраняем данные пользователя
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("email", email);
        editor.putString("password", password);
        editor.putBoolean("isLoggedIn", true);
        editor.putBoolean("isRegistered", true);
        editor.apply();

        // Сохраняем имя пользователя (берем из email)
        String name = email.split("@")[0];
        editor.putString("name", name);
        editor.apply();

        startMainActivity();
        finish();
    }

    private void guestLogin() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("isLoggedIn", true);
        editor.putBoolean("isGuest", true);
        editor.putString("name", "Гость");
        editor.apply();

        startMainActivity();
        finish();
    }

    private void toggleMode() {
        isLoginMode = !isLoginMode;

        if (isLoginMode) {
            textViewTitle.setText("🔑 Вход");
            buttonLogin.setText("ВОЙТИ");
            buttonToggleMode.setText("Нет аккаунта? Зарегистрироваться");
            layoutConfirmPassword.setVisibility(View.GONE);
            editTextPassword.setText("");
            editTextConfirmPassword.setText("");
        } else {
            textViewTitle.setText("📝 Регистрация");
            buttonLogin.setText("ЗАРЕГИСТРИРОВАТЬСЯ");
            buttonToggleMode.setText("Уже есть аккаунт? Войти");
            layoutConfirmPassword.setVisibility(View.VISIBLE);
            editTextPassword.setText("");
            editTextConfirmPassword.setText("");
        }

        editTextEmail.setText("");
        editTextEmail.clearFocus();
        editTextPassword.clearFocus();
        editTextConfirmPassword.clearFocus();
    }

    private void startMainActivity() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}