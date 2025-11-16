package com.example.ex0251.ex2;

public class Cat extends Animal implements Runnable {
    @Override
    public void eat() {
        System.out.println("The cat ate fish");
    }

    @Override
    public void makeSound() {
        System.out.println("The cat meowed");
    }

    @Override
    public void run() {
        System.out.println("The cat ran");
    }
}
