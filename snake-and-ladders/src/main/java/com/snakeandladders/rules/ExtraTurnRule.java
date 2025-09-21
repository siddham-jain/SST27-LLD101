package com.snakeandladders.rules;

import com.snakeandladders.core.Game;
import com.snakeandladders.interfaces.Rule;
import com.snakeandladders.players.Player;

public class ExtraTurnRule implements Rule {
    @Override
    public void apply(Game game, Player player, int roll) {
        if (roll == 6) {
            game.stayOnCurrentPlayer();
        }
    }

    @Override
    public String toString() { return "ExtraTurnRule"; }
}


