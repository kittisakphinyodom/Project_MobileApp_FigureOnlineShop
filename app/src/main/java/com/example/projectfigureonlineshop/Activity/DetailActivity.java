package com.example.projectfigureonlineshop.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.projectfigureonlineshop.Helper.CartManager;
import com.example.projectfigureonlineshop.Model.CartModel;
import com.example.projectfigureonlineshop.R;

import com.example.projectfigureonlineshop.Adapter.ImageListAdapter;

import java.util.ArrayList;

public class DetailActivity extends AppCompatActivity {
    ImageView ivBack, ivFav, ivProduct,ivCart;
    TextView tvTitle, tvPrice, tvRating, tvType, tvDesc;
    Button btAddtoCart;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ivBack = findViewById(R.id.idBtBack);
        ivFav = findViewById(R.id.idBtFav);
        ivProduct = findViewById(R.id.picMain);


        tvTitle = findViewById(R.id.idTvTitle);
        tvPrice = findViewById(R.id.idTvPrice);
        tvRating = findViewById(R.id.idTvRating);
        tvDesc = findViewById(R.id.idTvDescription);
        tvType = findViewById(R.id.idTvType);

        btAddtoCart = findViewById(R.id.idBtAddtoCart); //ปุ่ม Add to Cart
        ivCart = findViewById(R.id.idBtCart); //ปุ่ม Cart

//       imgMain = findViewById(R.id.imgMain);
        RecyclerView rvImages = findViewById(R.id.idRvImgList);

        Intent i = getIntent();
        ArrayList<Integer> images = i.getIntegerArrayListExtra("images");
        String title = i.getStringExtra("title");
        double price = i.getDoubleExtra("price", 0);
        String typeCategory = i.getStringExtra("type");
        float rating = i.getFloatExtra("rating", 0);
        String desc = i.getStringExtra("desc");

        //  set ค่า

        ivProduct.setImageResource(images.get(0));
        tvTitle.setText(title);
        tvPrice.setText("฿" + price);
        tvType.setText(""+typeCategory);
        tvRating.setText("" + rating);
        tvDesc.setText(desc);



        // list รูป



        // ตั้งค่า RecyclerView แนวนอน
        rvImages.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        // adapter
        ImageListAdapter adapter = new ImageListAdapter(images, imageRes -> {
            ivProduct.setImageResource(imageRes); //  เปลี่ยนรูปใหญ่


        });

        rvImages.setAdapter(adapter);



        //ปุ่ม Add to Cart
        btAddtoCart.setOnClickListener(v -> {

            CartModel item = new CartModel(
                    images.get(0),
                    title,
                    price,
                    1
            );

            CartManager.addToCart(item);
            CartManager.saveCart(this);
            Toast.makeText(this, "Added to Cart", Toast.LENGTH_SHORT).show();
        });



        ivCart.setOnClickListener(v -> {
            Intent intent = new Intent(this, CartActivity.class);
            startActivity(intent);
        });


    }
    public void ClickBack(View v){
        Intent i = new Intent(this, MainActivity.class);
        startActivity(i);
    }


}