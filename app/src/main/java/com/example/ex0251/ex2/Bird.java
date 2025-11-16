package com.example.ex0251.ex2;

public class Bird extends Animal implements Flyable {
    @Override
    public void eat() {
        System.out.println("The bird ate seeds");
    }

    @Override
    public void makeSound() {
        System.out.println("The bird chipped");
    }

    @Override
    public void fly() {
        System.out.println("The bird flew");
    }
}
