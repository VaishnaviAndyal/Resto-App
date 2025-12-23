package com.example.restoapp;

public class FoodItem {
    private String name;
    private String description;
    private String time;
    private int imageResId;
    private float foodRate;

    public FoodItem(String name, String description, String time, int imageResId,float foodRate) {
        this.name = name;
        this.description = description;
        this.time = time;
        this.foodRate = foodRate;
        this.imageResId = imageResId;
    }
    public FoodItem(String name, String description, int imageResId) {
        this.name = name;
        this.description = description;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public float getRate() { return foodRate; }
    public String getDescription() { return description; }
    public String getTime() { return time; }
    public int getImageResId() { return imageResId; }
}
