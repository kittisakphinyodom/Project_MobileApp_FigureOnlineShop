package com.example.projectfigureonlineshop.Activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectfigureonlineshop.Adapter.CartAdapter;
import com.example.projectfigureonlineshop.Helper.CartManager;
import com.example.projectfigureonlineshop.Model.CartModel;
import com.example.projectfigureonlineshop.R;

import java.util.ArrayList;

public class CartActivity extends AppCompatActivity {
    TextView txtSubtotal,txtFeeDelivery,txtTax,txtTotal;
    RecyclerView rvCart;

    EditText etCodeCoupon;
    Button btApply, btCheckout;


    double discount = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
         rvCart = findViewById(R.id.idRvCartView);
         etCodeCoupon = findViewById(R.id.idEtCodeCoupon);
         btApply = findViewById(R.id.idBtApply);
        btCheckout = findViewById(R.id.idBtCheckout);

        CartManager.loadCart(this);
//
//        CartManager.loadCart(this);
//        CartManager.cartList = new ArrayList<>();
//        CartManager.cartList.add(new CartModel(
//                R.drawable.cake1_0,
//                "Test",
//                100,
//                1
//        ));
        //  กัน null
        if (CartManager.cartList == null) {
            CartManager.cartList = new ArrayList<>();
        }

        rvCart.setLayoutManager(new LinearLayoutManager(this));

        CartAdapter adapter = new CartAdapter(CartManager.cartList, this);
        rvCart.setAdapter(adapter);


        //  Discount
        btApply.setOnClickListener(v -> {
            String code = etCodeCoupon.getText().toString();

            if (code.equals("SALE30")) {
                discount = 0.3;
                Toast.makeText(this, "Discount Applied!", Toast.LENGTH_SHORT).show();
            } else {
                discount =0;
                Toast.makeText(this, "Invalid Code", Toast.LENGTH_SHORT).show();
            }
            updateTotal();
        });

        // 🛒 Checkout
        btCheckout.setOnClickListener(v -> {
            Toast.makeText(this, "Proceed to Checkout", Toast.LENGTH_SHORT).show();
        });


        txtSubtotal  = findViewById(R.id.idTvShowSubTotal);
        txtFeeDelivery = findViewById(R.id.idTvShowDelivery);
        txtTax = findViewById(R.id.idTvShowTotalTax);
        txtTotal = findViewById(R.id.idTvShowTotol);


        updateTotal();

    }
    public void updateTotal() {



        double subtotal = CartManager.getSubtotal();
        double fee = CartManager.getDeliveryFee();
        double tax = CartManager.getTax();

        double total = subtotal + fee + tax;
        total = total - (total * discount);

        txtSubtotal.setText("฿" + String.format("%,.0f", subtotal));
        txtFeeDelivery.setText("฿" + String.format("%,.0f", fee));
        txtTax.setText("฿" + String.format("%,.0f", tax));
        txtTotal.setText("฿" + String.format("%,.0f", total));
    }




}