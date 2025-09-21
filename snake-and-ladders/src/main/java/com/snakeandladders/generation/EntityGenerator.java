package com.snakeandladders.generation;

import com.snakeandladders.interfaces.Entity;
import com.snakeandladders.interfaces.EntityCountCalculator;
import com.snakeandladders.interfaces.EntityFactory;
import com.snakeandladders.model.Difficulty;

import java.util.ArrayList;
import java.util.List;

public class EntityGenerator {
    private final EntityCountCalculator countCalculator;
    private final EntityFactory entityFactory;

    public EntityGenerator(EntityCountCalculator countCalculator, EntityFactory entityFactory) {
        this.countCalculator = countCalculator;
        this.entityFactory = entityFactory;
    }

    public List<Entity> generateEntities(int n, Difficulty difficulty) {
        int snakeCount = countCalculator.calculateSnakeCount(n, difficulty);
        int ladderCount = countCalculator.calculateLadderCount(n, difficulty);
        List<Entity> result = new ArrayList<>();
        result.addAll(entityFactory.createSnakes(n, snakeCount));
        result.addAll(entityFactory.createLadders(n, ladderCount));
        return result;
    }
}


