package com.example.projectfigureonlineshop.Activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectfigureonlineshop.Adapter.MangaProductAdapter;
import com.example.projectfigureonlineshop.Model.MangaProductModel;
import com.example.projectfigureonlineshop.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MangaCategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_manga_category);

        RecyclerView rv = findViewById(R.id.recyclerViewFigure);
        rv.setLayoutManager(new GridLayoutManager(this, 2));


        List<MangaProductModel> listManga = new ArrayList<>();

        listManga.add(new MangaProductModel(
                Arrays.asList(
                        R.drawable.image_manga_volume111_2,
                        R.drawable.image_manga_volume111_4,
                        R.drawable.image_manga_volume111_3
                ),
                "Manga One piece Vol.111",
                89,
                "Manga",
                5.0f,
                "สินค้า : มังงะวันพีช เล่มที่111 (ตอนที่ 1122 ถึง 1133)\n" +
                        "\n" +
                        "ผู้ผลิต : SIAM INTER COMICS\n" +
                        "\n" +
                        "ลิขสิทธิ์ : มังงะผจญภัยระดับตำนานโดย Eiichiro Oda\n"+
                        "\n" +
                        "ขนาด : B6 (13 x 18 ซม.)\n"+
                        "\n" +
                        "สภาพ : มือ1\n"+
                        "\n"

        ));
        listManga.add(new MangaProductModel(
                Arrays.asList(
                        R.drawable.image_manga_vol103,

                        R.drawable.image_manga_vol103_2
                ),
                "Manga One piece Vol.103",
                89,
                "Manga",
                5.0f,
                "สินค้า : มังงะวันพีช เล่มที่111 (ตอนที่ 1036 ถึง 1046)\n" +
                        "\n" +
                        "ผู้ผลิต : SIAM INTER COMICS\n" +
                        "\n" +
                        "ลิขสิทธิ์ : มังงะผจญภัยระดับตำนานโดย Eiichiro Oda\n"+
                        "\n" +
                        "ขนาด : B6 (13 x 18 ซม.)\n"+
                        "\n" +
                        "สภาพ : มือ1\n"+
                        "\n"

        ));
        listManga.add(new MangaProductModel(
                Arrays.asList(
                        R.drawable.image_manga_vol97,

                        R.drawable.image_manga_vol97_2
                ),
                "Manga One piece Vol.97",
                89,
                "Manga",
                5.0f,
                "สินค้า : มังงะวันพีช เล่มที่111 (ตอนที่ 975 ถึง 984)\n" +
                        "\n" +
                        "ผู้ผลิต : SIAM INTER COMICS\n" +
                        "\n" +
                        "ลิขสิทธิ์ : มังงะผจญภัยระดับตำนานโดย Eiichiro Oda\n"+
                        "\n" +
                        "ขนาด : B6 (13 x 18 ซม.)\n"+
                        "\n" +
                        "สภาพ : มือ1\n"+
                        "\n"

        ));
        listManga.add(new MangaProductModel(
                Arrays.asList(
                        R.drawable.image_manga_vol91_2,
                        R.drawable.image_manga_vol91
                ),
                "Manga One piece Vol.91",
                89,
                "Manga",
                5.0f,
                "สินค้า : มังงะวันพีช เล่มที่111 (ตอนที่ 911 ถึง 921)\n" +
                        "\n" +
                        "ผู้ผลิต : SIAM INTER COMICS\n" +
                        "\n" +
                        "ลิขสิทธิ์ : มังงะผจญภัยระดับตำนานโดย Eiichiro Oda\n"+
                        "\n" +
                        "ขนาด : B6 (13 x 18 ซม.)\n"+
                        "\n" +
                        "สภาพ : มือ1\n"+
                        "\n"

        ));

        MangaProductAdapter adapter = new MangaProductAdapter(listManga, this);
        rv.setAdapter(adapter);

    }
}