package com.snakeandladders.interfaces;

import com.snakeandladders.core.Game;
import com.snakeandladders.players.Player;

public interface Rule {
    void apply(Game game, Player player, int roll);
}


