package com.example.healthyfoodtracker;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Product> productList;

    // Конструктор, принимающий список
    public ProductAdapter(List<Product> productList) {
        this.productList = productList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Создаем один элемент списка из XML-разметки (создадим её в Шаге 5)
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Берем продукт из списка по позиции
        Product product = productList.get(position);
        // Вставляем данные в TextView
        holder.textViewName.setText(product.getName());
        holder.textViewCalories.setText(product.getCalories() + " ");
    }

    @Override
    public int getItemCount() {
        return productList.size(); // Сколько всего элементов
    }

    // Внутренний класс, который хранит ссылки на виджеты в одном элементе списка
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textViewName, textViewCalories;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewName = itemView.findViewById(R.id.item_name);
            textViewCalories = itemView.findViewById(R.id.item_calories);
        }
    }
}
