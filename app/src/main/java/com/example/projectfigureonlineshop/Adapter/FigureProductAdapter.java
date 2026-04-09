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

import com.example.projectfigureonlineshop.Activity.DetailActivity;
import com.example.projectfigureonlineshop.Model.FigureProductModel;
import com.example.projectfigureonlineshop.Model.MangaProductModel;
import com.example.projectfigureonlineshop.R;

import java.util.ArrayList;
import java.util.List;

public class FigureProductAdapter extends RecyclerView.Adapter<FigureProductAdapter.ViewHolder>{
    private List<FigureProductModel> list;
    private Context context;

    public FigureProductAdapter(List<FigureProductModel> list, Context context){
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public FigureProductAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_best_seller, parent, false);
        return new FigureProductAdapter.ViewHolder(view);
    }


    private boolean isFavorite;

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FigureProductModel item = list.get(position);

        holder.imgProduct.setImageResource(item.getImage());
        holder.txtName.setText(item.getName());
        holder.txtPrice.setText("฿" + item.getPrice());
        holder.txtRating.setText(""+item.getRating());

        // Click img
        holder.imgProduct.setOnClickListener(v -> {
            Toast.makeText(context, item.getName(), Toast.LENGTH_SHORT).show();

            Intent i = new Intent(context, DetailActivity.class);

            i.putIntegerArrayListExtra(
                    "images",
                    new ArrayList<>(item.getImages())
            );
            i.putExtra("title", item.getName());   // ใช้ title
            i.putExtra("price", item.getPrice());
            i.putExtra("type",item.getType());
            i.putExtra("rating", item.getRating());
            i.putExtra("desc", item.getDescription());

            context.startActivity(i);
        });

        //  set icon
        holder.btnFav.setImageResource(
                item.isFavorite() ? R.drawable.icon_fav_red2 : R.drawable.ic_fav_outline
        );

        holder.btnFav.setOnClickListener(v -> {

            //  toggle
            item.setFavorite(!item.isFavorite());

            //  animation
            holder.btnFav.animate()
                    .scaleX(1.3f)
                    .scaleY(1.3f)
                    .setDuration(150)
                    .withEndAction(() -> {
                        holder.btnFav.setScaleX(1f);
                        holder.btnFav.setScaleY(1f);
                    });

            notifyItemChanged(position);
        });
    }



    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView txtName, txtPrice, txtRating;
        ImageView btnFav;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            btnFav = itemView.findViewById(R.id.btnFav);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            txtName = itemView.findViewById(R.id.txtName);
            txtPrice = itemView.findViewById(R.id.txtPrice);
            txtRating = itemView.findViewById(R.id.txtRating);
        }
    }
}

