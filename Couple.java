package com.example.foodapp.model;

public class Couple {
    private String name;
    private int calories;
    private int price;
    private String vibe;
    private String romantic;
    private String occasion;
    private String cuisineType;

    public Couple(String name, int calories, int price, String vibe, String romantic, String occasion, String cuisineType) {
        this.name = name;
        this.calories = calories;
        this.price = price;
        this.vibe = vibe;
        this.romantic = romantic;
        this.occasion = occasion;
        this.cuisineType = cuisineType;
    }

    public String getName() { return name; }
    public int getCalories() { return calories; }
    public int getPrice() { return price; }
    public String getVibe() { return vibe; }
    public String getRomantic() { return romantic; }
    public String getOccasion() { return occasion; }
    public String getCuisineType() { return cuisineType; }
}
