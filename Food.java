package com.example.foodapp.model;

public class Food {

    private String name;
    private int calories;
    private int price;
    private String mood;
    private String weather;

    public Food(String name, int calories, int price, String mood, String weather) {
        this.name = name;
        this.calories = calories;
        this.price = price;
        this.mood = mood;
        this.weather = weather;
    }

    public String getName() { return name; }
    public int getCalories() { return calories; }
    public int getPrice() { return price; }
    public String getMood() { return mood; }
    public String getWeather() { return weather; }
}