package com.snakeandladders.players;

import com.snakeandladders.util.Dice;

import java.util.Scanner;

public class HumanPlayer extends Player {
    private final Scanner scanner;

    public HumanPlayer(String name) {
        super(name, false);
        this.scanner = new Scanner(System.in);
    }

    @Override
    public int takeTurn(Dice dice) {
        System.out.print(getName() + ", press Enter to roll the dice...");
        try {
            scanner.nextLine();
        } catch (Exception ignored) {
        }
        return dice.roll();
    }

    public void close() {
        try { scanner.close(); } catch (Exception ignored) {}
    }
}


