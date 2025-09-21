package com.snakeandladders.util;

import java.util.Random;

public class Dice {
    private final int sides;
    private final Random random;

    public Dice(int sides) {
        if (sides <= 0) throw new IllegalArgumentException("Dice must have positive sides");
        this.sides = sides;
        this.random = new Random();
    }

    public int roll() {
        return random.nextInt(sides) + 1;
    }

    public int getSides() {
        return sides;
    }

    @Override
    public String toString() {
        return "Dice{" +
                "sides=" + sides +
                '}';
    }
}


