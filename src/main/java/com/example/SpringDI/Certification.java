package com.example.SpringDI;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 101;
    private String name = "AWS";
    private String dateOfCompletion = "2026";

    public void display() {
        System.out.println("Certification ID: " + id);
        System.out.println("Certification Name: " + name);
        System.out.println("Date: " + dateOfCompletion);
    }
}