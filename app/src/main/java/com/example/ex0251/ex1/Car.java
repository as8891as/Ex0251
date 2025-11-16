package com.example.ex0251.ex1;

public class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("The car started moving");
    }

    @Override
    public void stop() {
        System.out.println("The car stopped moving");
    }

    @Override
    public void accelerate() {
        System.out.println("The car accelerated");
    }
}
