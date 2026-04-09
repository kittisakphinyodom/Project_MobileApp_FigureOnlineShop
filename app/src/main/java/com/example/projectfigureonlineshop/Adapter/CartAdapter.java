package com.example.projectfigureonlineshop.Adapter;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectfigureonlineshop.Activity.CartActivity;
import com.example.projectfigureonlineshop.Helper.CartManager;
import com.example.projectfigureonlineshop.Model.CartModel;
import com.example.projectfigureonlineshop.R;

import java.util.List;
public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private List<CartModel> list;
    private Context context;



    public CartAdapter(List<CartModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        CartModel item = list.get(position);
        holder.imgProduct.setImageResource(item.getImage());
        holder.txtName.setText(item.getName());
        holder.txtPrice.setText("฿" + item.getPrice());
        holder.txtQuantity.setText(String.valueOf(item.getQuantity()));

        double total = item.getPrice() * item.getQuantity();
        holder.txtTotal.setText("Total: ฿" + String.format("%,.0f", total));

        //ปุ่มลบสินค้า
        holder.btnDelete.setOnClickListener(v -> {

            new android.app.AlertDialog.Builder(holder.itemView.getContext())
                    .setTitle("Delete Item")
                    .setMessage("Are you sure?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        int pos = holder.getAdapterPosition();
                        if (pos != RecyclerView.NO_POSITION) {
                            list.remove(pos);
                            CartManager.saveCart(holder.itemView.getContext());
                            notifyItemRemoved(pos);

                            if (holder.itemView.getContext() instanceof CartActivity) {
                                ((CartActivity) holder.itemView.getContext()).updateTotal();
                            }

                        }

                    })
                    .setNegativeButton("Cancel", null)
                    .show();

        });


        //ปุ่มเพิ่ม
        holder.btnPlus.setOnClickListener(v -> {
            item.setQuantity(item.getQuantity() + 1);
            CartManager.saveCart(context);
            notifyItemChanged(position);

            ((CartActivity) context).updateTotal(); //  เรียกอัปเดต
        });

        //ปุ่มลด
        holder.btnMinus.setOnClickListener(v -> {
            if (item.getQuantity() > 1) {
                item.setQuantity(item.getQuantity() - 1);
                CartManager.saveCart(context);
                notifyItemChanged(position);

                ((CartActivity) context).updateTotal();
            }
        });


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtPrice, txtQuantity,txtTotal;
        ImageView btnPlus, btnMinus,imgProduct,btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            txtName = itemView.findViewById(R.id.txtName);
            btnDelete = itemView.findViewById(R.id.btnDelete);

            txtPrice = itemView.findViewById(R.id.txtPrice);
            txtQuantity = itemView.findViewById(R.id.txtQuantity);
            txtTotal = itemView.findViewById(R.id.txtTotal);

            btnPlus = itemView.findViewById(R.id.btnPlus);
            btnMinus = itemView.findViewById(R.id.btnMinus);
        }
    }
}

