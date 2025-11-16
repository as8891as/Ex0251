package com.example.ex0251.ex2;

public class Dog extends Animal implements Runnable {
    @Override
    public void eat() {
        System.out.println("The dog ate meat");
    }

    @Override
    public void makeSound() {
        System.out.println("The dog barked");
    }

    @Override
    public void run() {
        System.out.println("The dog ran");
    }
}
