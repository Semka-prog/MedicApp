package com.example.medicapp;

public class AnalysisItem {
    public final String name;
    public final String description;
    public final String time;
    public final int price;

    public AnalysisItem(String name, String description, String time, int price) {
        this.name = name;
        this.description = description;
        this.time = time;
        this.price = price;
    }
}
