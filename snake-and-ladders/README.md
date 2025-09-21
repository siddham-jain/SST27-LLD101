```mermaid
classDiagram

class Game
class Board
class Cell
class Dice
class Player
class HumanPlayer
class BotPlayer
class Entity
class Snake
class Ladder
class Difficulty
class EntityGenerator
class EntityFactory
class DefaultEntityFactory
class EntityCountCalculator
class DefaultEntityCountCalculator
class GameOutput
class ConsoleGameOutput
class StartingStrategy
class StartOnAnyRoll
class StartOnSix
class Rule
class ExtraTurnRule
class ExactFinishRule
class Main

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

