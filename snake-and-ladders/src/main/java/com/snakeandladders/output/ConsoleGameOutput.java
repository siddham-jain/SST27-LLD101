package com.snakeandladders.output;

import com.snakeandladders.interfaces.GameOutput;

public class ConsoleGameOutput implements GameOutput {
    @Override
    public void printMessage(String message) { System.out.println(message); }

    @Override
    public void printPlayerRoll(String playerName, int roll) {
        System.out.println(playerName + " rolled a " + roll);
    }

    @Override
    public void printPlayerMove(String playerName, int position) {
        System.out.println(playerName + " moved to " + position);
    }

    @Override
    public void printPlayerMoveWithEntities(String playerName, int position) {
        System.out.println(playerName + " landed on entity at " + position);
    }

    @Override
    public void printPlayerStart(String playerName) {
        System.out.println(playerName + " has started!");
    }

    @Override
    public void printPlayerNeedsBetterRoll(String playerName) {
        System.out.println(playerName + " needs a 6 to start.");
    }

    @Override
    public void printPlayerRollTooHigh(String playerName, int position) {
        System.out.println(playerName + " roll too high; stays at " + position);
    }

    @Override
    public void printPlayerWin(String playerName) {
        System.out.println("Winner: " + playerName);
    }

    @Override
    public void printGameStarted(int playerCount) {
        System.out.println("Game started with " + playerCount + " players.");
    }

    @Override
    public void printGameFinished() {
        System.out.println("Game finished.");
    }

    @Override
    public void printEntityApplied(String entityType, int from, int to) {
        System.out.println(entityType + " applied: " + from + " -> " + to);
    }
}


