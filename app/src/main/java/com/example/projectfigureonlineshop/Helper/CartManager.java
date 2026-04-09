package com.example.projectfigureonlineshop.Helper;
import android.content.Context;
import android.content.SharedPreferences;

import com.example.projectfigureonlineshop.Model.CartModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
public class CartManager {

    public static List<CartModel> cartList = new ArrayList<>();

    //  เพิ่มสินค้า
    public static void addToCart(CartModel item) {

        // เช็คว่ามีแล้วไหม
        for (CartModel cart : cartList) {
            if (cart.getName().equals(item.getName())) {
                cart.setQuantity(cart.getQuantity() + 1);
                return;
            }
        }

        cartList.add(item);
    }

    //  คำนวณราคารวม
    public static double getSubtotal() {
        if (cartList == null) return 0;

        double total = 0;
        for (CartModel item : cartList) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }


    public static double getDeliveryFee() {
        return 60; // ค่าส่ง60
    }

    public static double getTax() {
        return getSubtotal() * 0; // 0%
    }

    public static double getTotal() {
        return getSubtotal() + getDeliveryFee() + getTax();
    }
    public static void loadCart(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("cart", Context.MODE_PRIVATE);
        String json = prefs.getString("cart_data", null);

        if (json != null) {
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<CartModel>>(){}.getType();
            cartList = gson.fromJson(json, type);
        }

        //  กัน null (สำคัญสุด)
        if (cartList == null) {
            cartList = new ArrayList<>();
        }
    }

    public static void saveCart(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("cart", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        Gson gson = new Gson();
        String json = gson.toJson(cartList);

        editor.putString("cart_data", json);
        editor.apply();
    }

}

