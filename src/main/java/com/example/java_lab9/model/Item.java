package com.example.java_lab9.model;

public class Item {
    public long id;
    public String title;
    public boolean purchased;

    public Item(long id, String title, boolean purchased) {
        this.id = id;
        this.title = title;
        this.purchased = purchased;
    }

    public Item() {}
}