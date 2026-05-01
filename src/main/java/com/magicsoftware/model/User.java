package com.magicsoftware.model;



/**
 * This class represents a User object

 * Think of this like a real user in an application
 * It stores basic details like username, email, and age
 */
public class User {

    // Instance variables (data of user)
    private String username;
    private String email;
    private Integer age;

    /**
     * Constructor to initialize user data

     * @param username name of the user
     * @param email email of the user
     * @param age age of the user
     */
    public User(String username, String email, int age) {
        this.username = username;
        this.email = email;
        this.age = age;
    }

    // Getter methods (used to access private variables)

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }
}