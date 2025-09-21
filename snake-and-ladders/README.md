```mermaid
classDiagram

class Game {
  - board: Board
  - players: List~Player~
  - dice: Dice
  - currentPlayerIndex: int
  - rules: List~Rule~
  - startingStrategy: StartingStrategy
  - output: GameOutput
  - stayOnCurrentPlayer: boolean
  - blockedMove: boolean
  - finished: boolean
  + Game(board: Board, players: List~Player~, dice: Dice, starting: StartingStrategy, rules: List~Rule~, output: GameOutput)
  + start(): void
  + takeTurn(): void
  - advanceTurn(): void
  + isFinished(): boolean
  + getCurrentPlayer(): Player
  + getBoard(): Board
  + getPlayers(): List~Player~
  + getOutput(): GameOutput
  + stayOnCurrentPlayer(): void
  + blockNextMove(): void
}

class Board {
  - size: int
  - cells: Map~Integer, Cell~
  - entities: List~Entity~
  + Board(n: int, entities: List~Entity~)
  + getSize(): int
  + getCell(position: int): Cell
  + getEntities(): List~Entity~
  + applyEntities(position: int): int
}

class Cell {
  - position: int
  + Cell(position: int)
  + getPosition(): int
  + toString(): String
  + equals(obj: Object): boolean
  + hashCode(): int
}

class Dice {
  - sides: int
  - random: Random
  + Dice(sides: int)
  + roll(): int
  + getSides(): int
  + toString(): String
}

class Player {
  <<abstract>>
  - name: String
  - position: int
  - bot: boolean
  - started: boolean
  # Player(name: String, isBot: boolean)
  + getName(): String
  + getPosition(): int
  + setPosition(pos: int): void
  + isBot(): boolean
  + hasStarted(): boolean
  + setStarted(started: boolean): void
  + takeTurn(dice: Dice): int
  + toString(): String
  + equals(obj: Object): boolean
  + hashCode(): int
}

class HumanPlayer {
  - scanner: Scanner
  + HumanPlayer(name: String)
  + takeTurn(dice: Dice): int
  + close(): void
}

class BotPlayer {
  + BotPlayer(name: String)
  + takeTurn(dice: Dice): int
}

class Entity {
  <<interface>>
  + getStart(): int
  + getEnd(): int
  + apply(position: int): int
}

class Snake {
  - head: int
  - tail: int
  + Snake(head: int, tail: int)
  + getStart(): int
  + getEnd(): int
  + apply(position: int): int
  + toString(): String
  + equals(obj: Object): boolean
  + hashCode(): int
}

class Ladder {
  - start: int
  - end: int
  + Ladder(start: int, end: int)
  + getStart(): int
  + getEnd(): int
  + apply(position: int): int
  + toString(): String
  + equals(obj: Object): boolean
  + hashCode(): int
}

class Difficulty {
  <<enum>>
}

class EntityGenerator {
  - countCalculator: EntityCountCalculator
  - entityFactory: EntityFactory
  + EntityGenerator(countCalculator: EntityCountCalculator, entityFactory: EntityFactory)
  + generateEntities(n: int, difficulty: Difficulty): List~Entity~
}

class EntityFactory {
  <<interface>>
  + createSnakes(boardSize: int, count: int): List~Entity~
  + createLadders(boardSize: int, count: int): List~Entity~
}

class DefaultEntityFactory {
  - random: Random
  + createSnakes(boardSize: int, count: int): List~Entity~
  + createLadders(boardSize: int, count: int): List~Entity~
  - generateSnakeHead(boardSize: int, usedPositions: Set~Integer~): int
  - generateSnakeTail(head: int): int
  - generateLadderStart(boardSize: int, usedPositions: Set~Integer~): int
  - generateLadderEnd(start: int, boardSize: int, usedPositions: Set~Integer~): int
}

class EntityCountCalculator {
  <<interface>>
  + calculateSnakeCount(boardSize: int, difficulty: Difficulty): int
  + calculateLadderCount(boardSize: int, difficulty: Difficulty): int
}

class DefaultEntityCountCalculator {
  + calculateSnakeCount(boardSize: int, difficulty: Difficulty): int
  + calculateLadderCount(boardSize: int, difficulty: Difficulty): int
}

class GameOutput {
  <<interface>>
  + printMessage(message: String): void
  + printPlayerRoll(playerName: String, roll: int): void
  + printPlayerMove(playerName: String, position: int): void
  + printPlayerMoveWithEntities(playerName: String, position: int): void
  + printPlayerStart(playerName: String): void
  + printPlayerNeedsBetterRoll(playerName: String): void
  + printPlayerRollTooHigh(playerName: String, position: int): void
  + printPlayerWin(playerName: String): void
  + printGameStarted(playerCount: int): void
  + printGameFinished(): void
  + printEntityApplied(entityType: String, from: int, to: int): void
}

class ConsoleGameOutput {
  + printMessage(message: String): void
  + printPlayerRoll(playerName: String, roll: int): void
  + printPlayerMove(playerName: String, position: int): void
  + printPlayerMoveWithEntities(playerName: String, position: int): void
  + printPlayerStart(playerName: String): void
  + printPlayerNeedsBetterRoll(playerName: String): void
  + printPlayerRollTooHigh(playerName: String, position: int): void
  + printPlayerWin(playerName: String): void
  + printGameStarted(playerCount: int): void
  + printGameFinished(): void
  + printEntityApplied(entityType: String, from: int, to: int): void
}

class StartingStrategy {
  <<interface>>
  + canStart(roll: int): boolean
}

class StartOnAnyRoll {
  + canStart(roll: int): boolean
  + toString(): String
}

class StartOnSix {
  + canStart(roll: int): boolean
  + toString(): String
}

class Rule {
  <<interface>>
  + apply(game: Game, player: Player, roll: int): void
}

class ExtraTurnRule {
  + apply(game: Game, player: Player, roll: int): void
  + toString(): String
}

class ExactFinishRule {
  + apply(game: Game, player: Player, roll: int): void
  + toString(): String
}

class Main {
  + main(args: String[]): void
}

Entity <|.. Snake
Entity <|.. Ladder
Player <|-- HumanPlayer
Player <|-- BotPlayer
StartingStrategy <|.. StartOnAnyRoll
StartingStrategy <|.. StartOnSix
Rule <|.. ExtraTurnRule
Rule <|.. ExactFinishRule
EntityFactory <|.. DefaultEntityFactory
EntityCountCalculator <|.. DefaultEntityCountCalculator
GameOutput <|.. ConsoleGameOutput

Game --> Board
Game --> Player
Game --> Dice
Game --> Rule
Game --> StartingStrategy
Game --> GameOutput
Board --> Entity
Board --> Cell
EntityGenerator --> EntityFactory
EntityGenerator --> EntityCountCalculator
Main --> Game
Main --> Board
Main --> Player
Main --> Dice
Main --> Rule
Main --> StartingStrategy
Main --> GameOutput
Main --> EntityGenerator
```

