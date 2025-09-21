@startuml
title Snake and Ladders (Java) - Implemented UML

package com.snakeandladders.core {
  class Game {
    - Board board
    - List<Player> players
    - Dice dice
    - int currentPlayerIndex
    - List<Rule> rules
    - StartingStrategy startingStrategy
    - GameOutput output
    - boolean stayOnCurrentPlayer
    - boolean blockedMove
    - boolean finished
    + Game(Board, List<Player>, Dice, StartingStrategy, List<Rule>, GameOutput)
    + void start()
    + void takeTurn()
    - void advanceTurn()
    + boolean isFinished()
    + Player getCurrentPlayer()
    + Board getBoard()
    + List<Player> getPlayers()
    + GameOutput getOutput()
    + void stayOnCurrentPlayer()
    + void blockNextMove()
  }
}

package com.snakeandladders.model {
  class Board {
    - int size
    - Map<Integer, Cell> cells
    - List<Entity> entities
    + Board(int, List<Entity>)
    + int getSize()
    + Cell getCell(int)
    + List<Entity> getEntities()
    + int applyEntities(int)
  }
  class Cell {
    - int position
    + Cell(int)
    + int getPosition()
  }
  enum Difficulty {
    EASY
    MEDIUM
    HARD
  }
}

package com.snakeandladders.interfaces {
  interface Entity {
    + int getStart()
    + int getEnd()
    + int apply(int)
  }
  interface Rule {
    + void apply(Game, Player, int)
  }
  interface StartingStrategy {
    + boolean canStart(int)
  }
  interface GameOutput {
    + void printMessage(String)
    + void printPlayerRoll(String, int)
    + void printPlayerMove(String, int)
    + void printPlayerMoveWithEntities(String, int)
    + void printPlayerStart(String)
    + void printPlayerNeedsBetterRoll(String)
    + void printPlayerRollTooHigh(String, int)
    + void printPlayerWin(String)
    + void printGameStarted(int)
    + void printGameFinished()
    + void printEntityApplied(String, int, int)
  }
  interface EntityFactory {
    + List<Entity> createSnakes(int, int)
    + List<Entity> createLadders(int, int)
  }
  interface EntityCountCalculator {
    + int calculateSnakeCount(int, Difficulty)
    + int calculateLadderCount(int, Difficulty)
  }
}

package com.snakeandladders.entities {
  class Snake implements Entity {
    - int head
    - int tail
    + Snake(int, int)
    + int getStart()
    + int getEnd()
    + int apply(int)
  }
  class Ladder implements Entity {
    - int start
    - int end
    + Ladder(int, int)
    + int getStart()
    + int getEnd()
    + int apply(int)
  }
}

package com.snakeandladders.players {
  abstract class Player {
    - String name
    - int position
    - boolean bot
    - boolean started
    # Player(String, boolean)
    + String getName()
    + int getPosition()
    + void setPosition(int)
    + boolean isBot()
    + boolean hasStarted()
    + void setStarted(boolean)
    + int takeTurn(Dice)
  }
  class BotPlayer extends Player {
    + BotPlayer(String)
    + int takeTurn(Dice)
  }
  class HumanPlayer extends Player {
    + HumanPlayer(String)
    + int takeTurn(Dice)
    + void close()
  }
}

package com.snakeandladders.strategy {
  class StartOnAnyRoll implements StartingStrategy {
    + boolean canStart(int)
  }
  class StartOnSix implements StartingStrategy {
    + boolean canStart(int)
  }
}

package com.snakeandladders.rules {
  class ExtraTurnRule implements Rule {
    + void apply(Game, Player, int)
  }
  class ExactFinishRule implements Rule {
    + void apply(Game, Player, int)
  }
}

package com.snakeandladders.generation {
  class EntityGenerator {
    - EntityCountCalculator countCalculator
    - EntityFactory entityFactory
    + EntityGenerator(EntityCountCalculator, EntityFactory)
    + List<Entity> generateEntities(int, Difficulty)
  }
  class DefaultEntityFactory implements EntityFactory {
    + List<Entity> createSnakes(int, int)
    + List<Entity> createLadders(int, int)
  }
  class DefaultEntityCountCalculator implements EntityCountCalculator {
    + int calculateSnakeCount(int, Difficulty)
    + int calculateLadderCount(int, Difficulty)
  }
}

package com.snakeandladders.output {
  class ConsoleGameOutput implements GameOutput {
  }
}

package com.snakeandladders.util {
  class Dice {
    - int sides
    + Dice(int)
    + int roll()
    + int getSides()
  }
}

package com.snakeandladders {
  class Main {
    + static void main(String[])
  }
}

' Relationships
Game --> Board
Game --> Player
Game --> Dice
Game --> StartingStrategy
Game --> Rule
Game --> GameOutput
Board "1" --> "*" Entity
Board "1" --> "*" Cell
Entity <|-- Snake
Entity <|-- Ladder
StartingStrategy <|.. StartOnAnyRoll
StartingStrategy <|.. StartOnSix
Rule <|.. ExtraTurnRule
Rule <|.. ExactFinishRule
EntityGenerator --> EntityCountCalculator
EntityGenerator --> EntityFactory
EntityCountCalculator <|.. DefaultEntityCountCalculator
EntityFactory <|.. DefaultEntityFactory
GameOutput <|.. ConsoleGameOutput
Player <|-- BotPlayer
Player <|-- HumanPlayer
Main ..> Game
Main ..> EntityGenerator
Main ..> Board
Main ..> Player
Main ..> Dice
Main ..> StartingStrategy
Main ..> Rule
Main ..> GameOutput
@enduml

