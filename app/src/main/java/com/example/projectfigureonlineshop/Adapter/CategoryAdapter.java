package com.example.projectfigureonlineshop.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectfigureonlineshop.Activity.FigureCategoryActivity;
import com.example.projectfigureonlineshop.Activity.MangaCategoryActivity;
import com.example.projectfigureonlineshop.Model.CategoryModel;
import com.example.projectfigureonlineshop.R;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {

    private List<CategoryModel> list;
    private Context context;

    public CategoryAdapter(List<CategoryModel> list, Context context){
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_category, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CategoryModel item = list.get(position);

        holder.imgCategory.setImageResource(item.getImage());
        holder.txtCategory.setText(item.getName());

        // 🔥 Click
        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, item.getName(), Toast.LENGTH_SHORT).show();
            String categoryName = item.getName();
            Intent i;
            //  ถ้าจะไปหน้าใหม่
            if (categoryName.equals("Figure")) {
                i = new Intent(context, FigureCategoryActivity.class);
            } else if (categoryName.equals("Manga")) {
                i = new Intent(context, MangaCategoryActivity.class);
            }else{
                Toast.makeText(context, "Coming Soon", Toast.LENGTH_SHORT).show();
                return;
            }
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCategory;
        TextView txtCategory;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCategory = itemView.findViewById(R.id.imgCategory);
            txtCategory = itemView.findViewById(R.id.txtCategory);
        }
    }
}

