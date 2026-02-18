package com.example.db;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

public class DatebaseConnection {
    private static List<String> users;

    public void init() {
        users = new ArrayList<>();
        System.out.println("DB Conncted (Stimulated)");
    }

    public static List<String> getusers() {
        return users;

    }

    public void addUser(String user) {
        users.add(user);
    }

    public void cleanup() {
        System.out.println("DB Disconnected (simulated)");

    }

    public List<String> getUsers() {
return DatebaseConnection.getusers();
    }
}