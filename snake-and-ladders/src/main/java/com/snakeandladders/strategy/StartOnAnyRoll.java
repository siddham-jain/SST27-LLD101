package com.snakeandladders.strategy;

import com.snakeandladders.interfaces.StartingStrategy;

public class StartOnAnyRoll implements StartingStrategy {
    @Override
    public boolean canStart(int roll) { return roll >= 1; }

    @Override
    public String toString() { return "StartOnAnyRoll"; }
}


