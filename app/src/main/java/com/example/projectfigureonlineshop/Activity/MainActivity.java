package com.example.projectfigureonlineshop.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.projectfigureonlineshop.Adapter.BestSellerAdapter;
import com.example.projectfigureonlineshop.Adapter.CategoryAdapter;



import com.example.projectfigureonlineshop.Adapter.SliderAdapter;
import com.example.projectfigureonlineshop.Helper.CartManager;
import com.example.projectfigureonlineshop.Model.BestSellerModel;
import com.example.projectfigureonlineshop.Model.CategoryModel;
import com.example.projectfigureonlineshop.Model.SliderModel;
import com.example.projectfigureonlineshop.R;
import com.example.projectfigureonlineshop.ViewModel.MainViewModel;
import com.example.projectfigureonlineshop.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends BaseActivity {
    private ActivityMainBinding binding;

    private ViewPager2 showBanner;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CartManager.loadCart(this);

        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        showBanner = findViewById(R.id.viewPager2);


        List<SliderModel> list = new ArrayList<>();

        list.add(new SliderModel(R.drawable.banner_flashsale4_4));
        list.add(new SliderModel(R.drawable.banner_newyonko));
        list.add(new SliderModel(R.drawable.banner_hbd_100thb));


        SliderAdapter adapter = new SliderAdapter(list, showBanner);
        showBanner.setAdapter(adapter);

        int startPosition = Integer.MAX_VALUE / 2;
        startPosition = startPosition - (startPosition % list.size());

        showBanner.setCurrentItem(startPosition, false);

        //Category
        RecyclerView showCategory = findViewById(R.id.recyclerViewCategory);
        showCategory.setLayoutManager( new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        List<CategoryModel> listCategory = new ArrayList<>();
        listCategory.add(new CategoryModel(R.drawable.image_luffy_gear2_removbg, "Figure"));
        listCategory.add(new CategoryModel(R.drawable.manga_category2, "Manga"));
        listCategory.add(new CategoryModel(R.drawable.image_cardgame_category_removebg, "Card Game"));
//        listCategory.add(new CategoryModel(R.drawable., "postcard"));


        CategoryAdapter adapterCt = new CategoryAdapter(listCategory, this);
        showCategory.setAdapter(adapterCt);

        //Best Seller Product
        RecyclerView showBestSeller = findViewById(R.id.recyclerViewFigure);
        showBestSeller.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        List<BestSellerModel> listBestSeller = new ArrayList<>(); //1
        listBestSeller.add(new BestSellerModel(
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
        listBestSeller.add(new BestSellerModel( //2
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
        listBestSeller.add(new BestSellerModel( //3
                Arrays.asList(
                        R.drawable.image_figure_pauly_wcf,
                        R.drawable.image_figure_pauly_wcf2
                ),
                "Pauly",
                200,
                "Figure",
                4.7f,
                "สินค้า : โมเดลวันพีชของแท้ model / figure One Piece\n" +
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

        listBestSeller.add(new BestSellerModel( //4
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
        listBestSeller.add(new BestSellerModel( //5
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


        BestSellerAdapter adapterBestSeller = new BestSellerAdapter(listBestSeller, this);
        showBestSeller.setAdapter(adapterBestSeller);

//        list.add(new CategoryModel(R.drawable.dragonball, "Dragon Ball"));
//        list.add(new CategoryModel(R.drawable.anime, "Anime"));
//        list.add(new CategoryModel(R.drawable.game, "Game"));
//        list.add(new CategoryModel(R.drawable.sale, "Sale"));

//        initBanners();
//
//        Window window = getWindow();
//        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
//        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
//        View decor = window.getDecorView();
//        decor.setSystemUiVisibility(0);

        //Navigator
        ImageView navCart = findViewById(R.id.idNavMyCart);
        ImageView navFav = findViewById(R.id.idNavFav);
        navCart.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, CartActivity.class));
        });
//        navFav.setOnClickListener(v -> {
//            startActivity(new Intent(MainActivity.this, ProfileActivity.class));
//        });

    }

//    private void initBanners(){
//        binding.progressBar.setVisibility(View.VISIBLE);
//        viewModel.getSlider().observe(this,banners->{
//            setupBanners(banners);
//            binding.progressBar.setVisibility(View.GONE);
//        });
//        viewModel.loadSlider();
//    }
//    private void setupBanners(List<SliderModel> images){
//        binding.viewPager2.setAdapter(new SliderAdapter(images,binding.viewPager2));
//        binding.viewPager2.setClipToPadding(false);
//        binding.viewPager2.setClipChildren(false);
//        binding.viewPager2.setOffscreenPageLimit(3);
//        binding.viewPager2.getChildAt(0).setOverScrollMode(RecyclerView.OVER_SCROLL_NEVER);
//
//        CompositePageTransformer transformer = new CompositePageTransformer();
//        transformer.addTransformer(new MarginPageTransformer(40));
//        binding.viewPager2.setPageTransformer(transformer);
//
//        if(images.size() > 1){
//            binding.dotIndicator.setVisibility(View.VISIBLE);
//            binding.dotIndicator.attachTo(binding.viewPager2);
//        }
//
//    }
}