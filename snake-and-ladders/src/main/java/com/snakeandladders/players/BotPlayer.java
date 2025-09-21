package com.snakeandladders.players;

import com.snakeandladders.util.Dice;

public class BotPlayer extends Player {
    public BotPlayer(String name) { super(name, true); }

    @Override
    public int takeTurn(Dice dice) {
        return dice.roll();
    }
}


