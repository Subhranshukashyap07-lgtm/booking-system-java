
package com.bookingapp.models;

public class User {
    private int userId;
    private String name, email, password, phone;
    private boolean isAdmin;

    public User(int userId, String name, String email, String password, String phone, boolean isAdmin) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.isAdmin = isAdmin;
    }

    // Getters and setters
}
