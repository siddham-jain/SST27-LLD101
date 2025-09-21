package com.snakeandladders.interfaces;

public interface GameOutput {
    void printMessage(String message);
    void printPlayerRoll(String playerName, int roll);
    void printPlayerMove(String playerName, int position);
    void printPlayerMoveWithEntities(String playerName, int position);
    void printPlayerStart(String playerName);
    void printPlayerNeedsBetterRoll(String playerName);
    void printPlayerRollTooHigh(String playerName, int position);
    void printPlayerWin(String playerName);
    void printGameStarted(int playerCount);
    void printGameFinished();
    void printEntityApplied(String entityType, int from, int to);
}


