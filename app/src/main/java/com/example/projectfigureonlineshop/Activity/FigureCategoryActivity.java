package com.example.projectfigureonlineshop.Activity;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectfigureonlineshop.Adapter.FigureProductAdapter;
import com.example.projectfigureonlineshop.Adapter.MangaProductAdapter;
import com.example.projectfigureonlineshop.Model.BestSellerModel;
import com.example.projectfigureonlineshop.Model.FigureProductModel;
import com.example.projectfigureonlineshop.Model.MangaProductModel;
import com.example.projectfigureonlineshop.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FigureCategoryActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_figure_category);

        RecyclerView rv = findViewById(R.id.recyclerViewFigure);
        rv.setLayoutManager(new GridLayoutManager(this, 2));


        List<FigureProductModel> listFigure = new ArrayList<>();

        listFigure.add(new FigureProductModel( //1
                Arrays.asList(
                        R.drawable.image_figure_luffyeh,

                        R.drawable.image_figure_luffyeh2
                ),
                "MONKEY D.LUFFY (EGGHEAD VER.)",
                790,
                "Figure",
                5.0f,
                "สินค้า : มั้งกี้ ดี ลูฟี่ เอ้กเฮด\n" +
                        "\n" +
                        "รุ่น : The Departure\n" +
                        "\n" +
                        "ผู้ผลิต : Bandai \n" +
                        "\n" +
                        "วัสดุ : PVC\n"+
                        "\n" +
                        "ความสูง : 14 ซม.\n"+
                        "\n" +
                        "สภาพ : มือ1\n"+
                        "\n" +
                        "Lot : Japan\n"

        ));
        listFigure.add(new FigureProductModel( //2
                Arrays.asList(
                        R.drawable.image_figure_saturn,
                        R.drawable.image_figure_saturn2,
                        R.drawable.image_figure_saturn3,
                        R.drawable.image_figure_saturn4
                ),
                "SAINT SATURN",
                2000,
                "Figure",
                5.0f,
                "สินค้า : SAINT JAYGARCIA SATURN\n" +
                        "\n" +
                        "รุ่น : The Throne of Power\n" +
                        "\n" +
                        "งาน : Ichiban Kuji (Prize E)\n"+
                        "\n" +
                        "วัสดุ : PVC, ABS\n"+
                        "\n" +
                        "ความสูง : 13 ซม.\n"+
                        "\n" +
                        "สภาพ : มือ1\n"+
                        "\n"

        ));
        listFigure.add(new FigureProductModel( //3
                Arrays.asList(
                        R.drawable.image_figure_law,
                        R.drawable.image_figure_law2,
                        R.drawable.image_figure_law3,
                        R.drawable.image_figure_law4,
                        R.drawable.image_figure_law5
                ),
                "Trafalgar Law [Awakening]",
                7900,
                "Figure",
                0f,
                "สินค้า : ทราฟัลการ์ ลอว์ (ผลตื่น)\n" +
                        "\n" +
                        "รุ่น : Portrait.Of.Pirates (P.O.P) WA-MAXIMUM\n" +
                        "\n" +
                        "วัสดุ : PVC, ABS\n"+
                        "\n" +
                        "ขนาด : H270 × W240 × D350 mm (height to head approx. 195 mm)\n"+
                        "\n" +
                        "สภาพ : มือ2\n"+
                        "\n"

        ));
        listFigure.add(new FigureProductModel( //4
                Arrays.asList(
                        R.drawable.image_figure_pauly_wcf,
                        R.drawable.image_figure_pauly_wcf2
                ),
                "Pauly",
                200,
                "Figure",
                4.7f,
                "สินค้า : พาวลี่ ช่างต่อเรื่อ Water7 / figure One Piece\n" +
                        "\n" +
                        "รุ่น : World Collectable Figure WCF\n" +
                        "\n" +
                        "ผู้ผลิต : Banpresto\n" +
                        "\n" +
                        "ลิขสิทธิ์ : โมเดลวันพีชของแท้ ลิขสิทธิ์ถูกต้อง แมวทอง Lot Japan\n"+
                        "\n" +
                        "ความสูง : 7-8 ซม.\n"+
                        "\n" +
                        "สภาพ : มือ1\n"+
                        "\n" +
                        "Lot : Japan\n"
        ));


        FigureProductAdapter adapter = new FigureProductAdapter(listFigure, this);
        rv.setAdapter(adapter);

    }
}