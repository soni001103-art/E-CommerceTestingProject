package com.first;

public class User {

    private String name;
    private String email;
    private String password;

    // Constructor
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Registration
    public boolean registration() {
        return !name.isEmpty()
                && email.contains("@")
                && password.length() >= 6;
    }

    // Login
    public boolean login(String username, String password) {
        return username.equals("admin")
                && password.equals("12345");
    }

    // Logout
    public boolean logout() {
        return true;
    }

    // Getter Methods
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}