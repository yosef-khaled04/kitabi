package com.bya.kitabi.data.model;

public class User {

    private String uid;
    private String name;
    private String email;
    private String whatsapp;

    public User() {

    }

    public User(String uid, String name,
                String email, String whatsapp) {

        this.uid = uid;
        this.name = name;
        this.email = email;
        this.whatsapp = whatsapp;
    }

    public String getUid() {
        return uid;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getWhatsapp() {
        return whatsapp;
    }
}