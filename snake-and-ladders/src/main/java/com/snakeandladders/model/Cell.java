package com.snakeandladders.model;

import java.util.Objects;

public class Cell {
    private final int position;

    public Cell(int position) {
        this.position = position;
    }

    public int getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return "Cell{" +
                "position=" + position +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cell cell = (Cell) obj;
        return position == cell.position;
    }

    @Override
    public int hashCode() {
        return Objects.hash(position);
    }
}


