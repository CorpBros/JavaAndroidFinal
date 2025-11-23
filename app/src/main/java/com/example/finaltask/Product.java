package com.example.finaltask;

public class Product {
    private long id;
    private long userId;
    private String title;
    private String description;
    private int price;
    private int isFavourite;
    private String createdAt;

    public Product() {}
    public Product(long id, long userId, String title, String description, int price, int isFavourite, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.price = price;
        this.isFavourite = isFavourite;
        this.createdAt = createdAt;
    }
    public Product(long userId, String title, String description, int price, int isFavourite, String createdAt) {
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.price = price;
        this.isFavourite = isFavourite;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getIsFavourite() {
        return isFavourite;
    }

    public void setIsFavourite(int favourite) {
        isFavourite = favourite;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
