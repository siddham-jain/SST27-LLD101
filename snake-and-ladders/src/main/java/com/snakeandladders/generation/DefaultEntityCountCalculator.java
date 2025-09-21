package com.snakeandladders.generation;

import com.snakeandladders.interfaces.EntityCountCalculator;
import com.snakeandladders.model.Difficulty;

public class DefaultEntityCountCalculator implements EntityCountCalculator {
    @Override
    public int calculateSnakeCount(int boardSize, Difficulty difficulty) {
        int count;
        switch (difficulty) {
            case EASY: count = Math.max(1, boardSize / 20); break;
            case MEDIUM: count = Math.max(1, boardSize / 15); break;
            case HARD: default: count = Math.max(1, boardSize / 12); break;
        }
        return count;
    }

    @Override
    public int calculateLadderCount(int boardSize, Difficulty difficulty) {
        int count;
        switch (difficulty) {
            case EASY: count = Math.max(1, boardSize / 25); break;
            case MEDIUM: count = Math.max(1, boardSize / 20); break;
            case HARD: default: count = Math.max(1, boardSize / 18); break;
        }
        return count;
    }
}


