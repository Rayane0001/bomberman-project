# *Bomberman* in JavaFX

## Description

This project provides a basic implementation of the *Bomberman* game in *JavaFX*.
To develop your own implementation of this project, you need to create a **fork**
by clicking the `Fork` button at the top right of this page.

Once done, you can invite your group members as *Developer* to allow you to work
together on this project.

## Project Members

- [Romain Wallon](https://gitlab.univ-artois.fr/romain_wallon) : *Creator*
- [Rayane Rousseau](https://gitlab.univ-artois.fr/rayane_rousseau) : *Developer / Project Manager*
- [Samuel Tittelein](https://gitlab.univ-artois.fr/samuel_tittelein) : *Developer*
- [Etienne Focquet](https://gitlab.univ-artois.fr/etienne_focquet) : *Developer*
- [Clément Goustiaux](https://gitlab.univ-artois.fr/clement_goustiaux) : *Developer*

## Gameplay

![Gameplay Screenshot](images/gameplay.png)

## Instructions

You can find below the links to the lab subjects guiding you in the development
of your project.

- [Project Launch](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/TP03)

## Architecture Overview

The project follows object-oriented design principles and implements several design patterns:

### Core Components

- **BombermanGame**: Main game logic and coordination
- **BombermanController**: Handles user interface and input
- **GameMap**: Represents the game board
- **IMovable Interface**: Common interface for all moving objects (Player, Enemy, Bomb, Explosion)

### Key Classes

- **Player**: Represents the player character with score and lives management
- **Enemy**: AI-controlled enemies with random movement patterns
- **Bomb**: Explosive objects with timed detonation
- **Explosion**: Visual and collision effects from bomb explosions
- **SpriteStore**: Manages game sprites and images

### Design Patterns Implemented

- **Strategy Pattern**: For different enemy movement behaviors and map generation
- **State Pattern**: For player invulnerability states and wall resistance
- **Decorator Pattern**: For enhanced bomb types and enemy attributes

## Completed Tasks

### Lab #3

| Feature                                    | Completed? | Author(s)                         |
|--------------------------------------------|------------|-----------------------------------|
| Enemy representation                       | Yes        | Clément Goustiaux                 |
| Enemy integration in game                  | Yes        | Clément Goustiaux                 |
| Player representation                      | Yes        | Rayane Rousseau                   |
| Player integration in game                 | Yes        | Rayane Rousseau                   |
| Bomb and explosion representation          | Yes        | Samuel Tittelein                  |
| Bomb integration in game                   | Yes        | Etienne Focquet, Samuel Tittelein |
| Game map creation                          | Yes        | Etienne Focquet                   |
| Bug fixes                                  | Yes        | (entire team)                     |
| README.md update                           | Yes        | Samuel Tittelein, Rayane Rousseau |

### Lab #4

| Feature                                                                               | Completed? | Author(s)                                       |
|---------------------------------------------------------------------------------------|------------|-------------------------------------------------|
| Enemy movement variations / *Strategy* Design Pattern                                | Yes        | Rayane Rousseau                                 |
| More resistant enemies / *Decorator* Design Pattern                                  | No         | Clément Goustiaux                               |
| Player invulnerability after taking damage / *State* Design Pattern                 | Yes        | Rayane Rousseau                                 |
| Different game maps / *Strategy* or *Proxy* Design Pattern                          | Yes        | Rayane Rousseau, Etienne Focquet, Samuel Tittelein |
| More resistant walls / *State* Design Pattern                                        | Yes        | Samuel Tittelein                                |
| Different bomb types / *Decorator* Design Pattern                                    | Yes        | Samuel Tittelein                                |
| README.md update                                                                      | Yes        | Rayane Rousseau                                 |

## Technical Details

### Technologies Used
- **JavaFX**: For GUI and graphics rendering
- **Java**: Core programming language
- **Maven**: Build and dependency management

### Key Features Implemented
- Real-time gameplay with smooth animations
- Collision detection system
- Sprite-based graphics rendering
- Score and lives tracking
- Multiple enemy AI behaviors
- Bomb explosion mechanics with chain reactions
- Destructible environment
- Player invulnerability frames

### Game Mechanics
- **Movement**: Arrow keys or WASD controls
- **Bombing**: Spacebar to drop bombs
- **Objectives**: Eliminate all enemies while avoiding damage
- **Scoring**: Points awarded for enemy elimination
- **Lives System**: Limited lives with game over condition

## How to Run

1. Ensure Java 11+ is installed
2. Clone the repository
3. Navigate to project directory
4. Run with Maven: `mvn javafx:run`

## Future Enhancements

- Power-ups and special abilities
- Multiple difficulty levels
- Multiplayer support
- Sound effects and music
- Additional enemy types
- Level progression system