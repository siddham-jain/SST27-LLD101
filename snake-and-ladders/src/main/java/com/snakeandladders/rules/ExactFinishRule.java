package com.snakeandladders.rules;

import com.snakeandladders.core.Game;
import com.snakeandladders.interfaces.Rule;
import com.snakeandladders.players.Player;

public class ExactFinishRule implements Rule {
    @Override
    public void apply(Game game, Player player, int roll) {
        int target = player.getPosition() + roll;
        if (!player.hasStarted()) {
            return;
        }
        if (target > game.getBoard().getSize()) {
            game.blockNextMove();
            game.getOutput().printPlayerRollTooHigh(player.getName(), player.getPosition());
        }
    }

    @Override
    public String toString() { return "ExactFinishRule"; }
}


