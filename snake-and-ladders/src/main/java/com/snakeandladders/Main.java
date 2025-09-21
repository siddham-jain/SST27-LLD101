package com.snakeandladders;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.snakeandladders.core.Game;
import com.snakeandladders.generation.DefaultEntityCountCalculator;
import com.snakeandladders.generation.DefaultEntityFactory;
import com.snakeandladders.generation.EntityGenerator;
import com.snakeandladders.interfaces.Entity;
import com.snakeandladders.interfaces.GameOutput;
import com.snakeandladders.interfaces.Rule;
import com.snakeandladders.interfaces.StartingStrategy;
import com.snakeandladders.model.Board;
import com.snakeandladders.model.Difficulty;
import com.snakeandladders.output.ConsoleGameOutput;
import com.snakeandladders.players.BotPlayer;
import com.snakeandladders.players.Player;
import com.snakeandladders.rules.ExactFinishRule;
import com.snakeandladders.strategy.StartOnSix;
import com.snakeandladders.util.Dice;

public class Main {
    public static void main(String[] args) {
        int boardSize = 100;
        Difficulty difficulty = Difficulty.MEDIUM;

        EntityGenerator generator = new EntityGenerator(
                new DefaultEntityCountCalculator(),
                new DefaultEntityFactory());
        List<Entity> entities = generator.generateEntities(boardSize, difficulty);

        Board board = new Board(boardSize, entities);
        List<Player> players = new ArrayList<>(Arrays.asList(
                new BotPlayer("Alice"),
                new BotPlayer("Bob")
        ));
        Dice dice = new Dice(6);
        StartingStrategy starting = new StartOnSix();
        List<Rule> rules = Arrays.asList(
                new ExactFinishRule()
        );
        GameOutput output = new ConsoleGameOutput();

        Game game = new Game(board, players, dice, starting, rules, output);
        game.start();
    }
}


