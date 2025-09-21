package com.snakeandladders.model;

import com.snakeandladders.interfaces.Entity;

import java.util.*;

public class Board {
    private final int size;
    private final Map<Integer, Cell> cells;
    private final List<Entity> entities;

    public Board(int n, List<Entity> entities) {
        if (n <= 0) throw new IllegalArgumentException("Board size must be positive");
        this.size = n;
        this.cells = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            cells.put(i, new Cell(i));
        }
        this.entities = new ArrayList<>(entities == null ? Collections.emptyList() : entities);
    }

    public int getSize() {
        return size;
    }

    public Cell getCell(int position) {
        return cells.get(position);
    }

    public List<Entity> getEntities() {
        return Collections.unmodifiableList(entities);
    }

    public int applyEntities(int position) {
        int newPosition = position;
        for (Entity entity : entities) {
            int applied = entity.apply(newPosition);
            if (applied != newPosition) {
                newPosition = applied;
            }
        }
        return newPosition;
    }
}


