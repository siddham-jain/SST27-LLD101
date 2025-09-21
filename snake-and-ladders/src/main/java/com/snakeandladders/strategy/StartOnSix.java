package com.snakeandladders.strategy;

import com.snakeandladders.interfaces.StartingStrategy;

public class StartOnSix implements StartingStrategy {
    @Override
    public boolean canStart(int roll) { return roll == 6; }

    @Override
    public String toString() { return "StartOnSix"; }
}


