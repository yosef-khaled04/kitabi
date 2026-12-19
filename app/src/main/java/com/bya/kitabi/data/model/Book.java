package com.bya.kitabi.data.model;

import com.google.firebase.firestore.DocumentId;
import java.util.ArrayList;
import java.util.List;

public class Book {

    @DocumentId
    private String id;
    private String title;
    private String author;
    private String category;
    private String condition;
    private double price;
    private String region;
    private String description;
    private List<String> imageUrls;
    private String sellerId;
    private long createdAt;

    // مطلوب لـ Firestore عند تحويل المستندات إلى كائن Book
    public Book() {
        this.imageUrls = new ArrayList<>();
    }

    public Book(
            String title,
            String author,
            String category,
            String condition,
            double price,
            String region,
            String description,
            List<String> imageUrls,
            String sellerId,
            long createdAt
    ) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.condition = condition;
        this.price = price;
        this.region = region;
        this.description = description;
        this.imageUrls = imageUrls != null ? imageUrls : new ArrayList<>();
        this.sellerId = sellerId;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }

    public String getSellerId() { return sellerId; }
    public void setSellerId(String sellerId) { this.sellerId = sellerId; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
}