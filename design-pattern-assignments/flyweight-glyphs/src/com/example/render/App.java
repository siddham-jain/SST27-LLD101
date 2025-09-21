package com.example.render;

public class App {
    public static void main(String[] args) {
        TextStyleFactory styleFactory = new TextStyleFactory();
        Renderer r = new Renderer(styleFactory);
        System.out.println("Cost=" + r.render("Hello Flyweight! ".repeat(2000)));
    }
}
