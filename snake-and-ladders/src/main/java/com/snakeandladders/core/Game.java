package com.snakeandladders.core;

import com.snakeandladders.interfaces.Entity;
import com.snakeandladders.interfaces.GameOutput;
import com.snakeandladders.interfaces.Rule;
import com.snakeandladders.interfaces.StartingStrategy;
import com.snakeandladders.model.Board;
import com.snakeandladders.players.Player;
import com.snakeandladders.util.Dice;

import java.util.Collections;
import java.util.List;

public class Game {
    private final Board board;
    private final List<Player> players;
    private final Dice dice;
    private int currentPlayerIndex;
    private final List<Rule> rules;
    private final StartingStrategy startingStrategy;
    private final GameOutput output;

    private boolean stayOnCurrentPlayer;
    private boolean blockedMove;
    private boolean finished;

    public Game(Board board,
                List<Player> players,
                Dice dice,
                StartingStrategy startingStrategy,
                List<Rule> rules,
                GameOutput output) {
        this.board = board;
        this.players = players;
        this.dice = dice;
        this.rules = rules;
        this.startingStrategy = startingStrategy;
        this.output = output;
        this.currentPlayerIndex = 0;
        this.finished = false;
    }

    public void start() {
        output.printGameStarted(players.size());
        while (!isFinished()) {
            takeTurn();
        }
        output.printGameFinished();
    }

    public void takeTurn() {
        Player player = getCurrentPlayer();

        stayOnCurrentPlayer = false;
        blockedMove = false;

        int roll = player.takeTurn(dice);
        output.printPlayerRoll(player.getName(), roll);

        if (!player.hasStarted()) {
            if (startingStrategy.canStart(roll)) {
                player.setStarted(true);
                output.printPlayerStart(player.getName());
            } else {
                output.printPlayerNeedsBetterRoll(player.getName());
                advanceTurn();
                return;
            }
        }

        for (Rule rule : rules) {
            rule.apply(this, player, roll);
        }

        int tentative = player.getPosition() + roll;
        if (tentative > board.getSize()) {
            output.printPlayerRollTooHigh(player.getName(), player.getPosition());
        } else if (!blockedMove) {
            int from = tentative;
            int newPos = tentative;

            boolean entityApplied = true;
            while (entityApplied) {
                entityApplied = false;
                for (Entity entity : board.getEntities()) {
                    if (entity.getStart() == newPos) {
                        int to = entity.getEnd();
                        output.printEntityApplied(entity.getClass().getSimpleName(), newPos, to);
                        newPos = entity.apply(newPos);
                        entityApplied = true;
                    }
                }
            }

            player.setPosition(newPos);
            if (newPos != from) {
                output.printPlayerMoveWithEntities(player.getName(), newPos);
            } else {
                output.printPlayerMove(player.getName(), newPos);
            }

            if (newPos == board.getSize()) {
                output.printPlayerWin(player.getName());
                finished = true;
            }
        }

        if (!finished) {
            if (!stayOnCurrentPlayer) {
                advanceTurn();
            }
        }
    }

    private void advanceTurn() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    public boolean isFinished() { return finished; }
    public Player getCurrentPlayer() { return players.get(currentPlayerIndex); }
    public Board getBoard() { return board; }
    public List<Player> getPlayers() { return Collections.unmodifiableList(players); }
    public GameOutput getOutput() { return output; }
    public void stayOnCurrentPlayer() { this.stayOnCurrentPlayer = true; }
    public void blockNextMove() { this.blockedMove = true; }
}


