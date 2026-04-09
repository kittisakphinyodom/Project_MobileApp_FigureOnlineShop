package com.example.projectfigureonlineshop.Model;

import java.util.List;

public class MangaProductModel {
    private List<Integer> images;
    private String name;
    private double price;
    private String type;
    private float rating;
    private String description;
    private boolean isFavorite;

    public MangaProductModel(List<Integer> images, String name, double price,String type, float rating, String description){
        this.images = images;
        this.name = name;
        this.price = price;
        this.type = type;
        this.rating = rating;
        this.description = description;
    }

    public List<Integer> getImages(){
        return images;
    }

    public int getImage(){
        return images.get(0);
    }

    public String getName(){ return name; }
    public double getPrice(){ return price; }
    public String getType(){
        return type;
    }
    public float getRating(){ return rating; }
    public String getDescription(){ return description; }
    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }
}

