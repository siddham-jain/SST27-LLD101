package com.snakeandladders.generation;

import com.snakeandladders.entities.Ladder;
import com.snakeandladders.entities.Snake;
import com.snakeandladders.interfaces.Entity;
import com.snakeandladders.interfaces.EntityFactory;

import java.util.*;

public class DefaultEntityFactory implements EntityFactory {
    private final Random random = new Random();

    @Override
    public List<Entity> createSnakes(int boardSize, int count) {
        List<Entity> snakes = new ArrayList<>();
        Set<Integer> used = new HashSet<>();
        while (snakes.size() < count) {
            int head = generateSnakeHead(boardSize, used);
            int tail = generateSnakeTail(head);
            used.add(head);
            used.add(tail);
            snakes.add(new Snake(head, tail));
        }
        return snakes;
    }

    @Override
    public List<Entity> createLadders(int boardSize, int count) {
        List<Entity> ladders = new ArrayList<>();
        Set<Integer> used = new HashSet<>();
        while (ladders.size() < count) {
            int start = generateLadderStart(boardSize, used);
            int end = generateLadderEnd(start, boardSize, used);
            used.add(start);
            used.add(end);
            ladders.add(new Ladder(start, end));
        }
        return ladders;
    }

    private int generateSnakeHead(int boardSize, Set<Integer> usedPositions) {
        int head;
        do {
            head = 2 + random.nextInt(Math.max(1, boardSize - 2));
        } while (usedPositions.contains(head) || head >= boardSize);
        return head;
    }

    private int generateSnakeTail(int head) {
        return 1 + random.nextInt(Math.max(1, head - 1));
    }

    private int generateLadderStart(int boardSize, Set<Integer> usedPositions) {
        int start;
        do {
            start = 2 + random.nextInt(Math.max(1, boardSize - 3));
        } while (usedPositions.contains(start));
        return start;
    }

    private int generateLadderEnd(int start, int boardSize, Set<Integer> usedPositions) {
        int end;
        do {
            end = start + 1 + random.nextInt(Math.max(1, boardSize - start - 1));
        } while (usedPositions.contains(end) || end >= boardSize);
        return end;
    }
}


