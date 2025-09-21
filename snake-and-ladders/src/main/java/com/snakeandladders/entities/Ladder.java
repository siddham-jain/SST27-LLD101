package com.snakeandladders.entities;

import com.snakeandladders.interfaces.Entity;

import java.util.Objects;

public class Ladder implements Entity {
    private final int start;
    private final int end;

    public Ladder(int start, int end) {
        if (end <= start) {
            throw new IllegalArgumentException("Ladder end must be above start");
        }
        this.start = start;
        this.end = end;
    }

    @Override
    public int getStart() {
        return start;
    }

    @Override
    public int getEnd() {
        return end;
    }

    @Override
    public int apply(int position) {
        return position == start ? end : position;
    }

    @Override
    public String toString() {
        return "Ladder{" +
                "start=" + start +
                ", end=" + end +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Ladder ladder = (Ladder) obj;
        return start == ladder.start && end == ladder.end;
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }
}


