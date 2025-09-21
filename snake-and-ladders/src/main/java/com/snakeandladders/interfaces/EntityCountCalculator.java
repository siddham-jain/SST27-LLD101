package com.snakeandladders.interfaces;

import com.snakeandladders.model.Difficulty;

public interface EntityCountCalculator {
    int calculateSnakeCount(int boardSize, Difficulty difficulty);
    int calculateLadderCount(int boardSize, Difficulty difficulty);
}


