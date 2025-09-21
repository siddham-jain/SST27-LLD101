package com.snakeandladders.players;

import com.snakeandladders.util.Dice;

import java.util.Objects;

public abstract class Player {
    private final String name;
    private int position;
    private final boolean bot;
    private boolean started;

    protected Player(String name, boolean isBot) {
        this.name = Objects.requireNonNull(name, "name");
        this.bot = isBot;
        this.position = 0;
        this.started = false;
    }

    public String getName() { return name; }
    public int getPosition() { return position; }
    public void setPosition(int pos) { this.position = pos; }
    public boolean isBot() { return bot; }
    public boolean hasStarted() { return started; }
    public void setStarted(boolean started) { this.started = started; }

    public abstract int takeTurn(Dice dice);

    @Override
    public String toString() { return name + "@" + position; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Player player = (Player) obj;
        return Objects.equals(name, player.name);
    }

    @Override
    public int hashCode() { return Objects.hash(name); }
}


