# Java OOP Practice: Asteroids Clone

## Overview
This project is a raw Java implementation of the classic arcade game "Asteroids."

The goal was to practice strict Object-Oriented Programming (OOP) and software architecture. Instead of using a pre-made game engine, I implemented the physics, rendering loop, and collision detection manually to ensure a deep understanding of how software systems interact.

## Technical Highlights
This project demonstrates engineering concepts relevant to modern software development:

* **Separation of Concerns:** The code is strictly divided into logic (`GameState`), presentation (`Renderer`), and control (`InputHandler`). This mirrors the Model-View-Controller (MVC) pattern used in web frameworks like React.
* **Vector Mathematics:** Movement, rotation, and inertia are calculated using trigonometry (Vectors, Velocity, Acceleration) rather than pre-baked physics tools.
* **Efficient Collision Detection:** Implemented a Euclidean distance check in `CollisionManager` to handle entity interactions with minimal performance overhead.
* **State Management:** Uses a custom "Game Loop" pattern to decouple the update rate from the frame rate.

## Project Structure
* `GameLoop.java`: Manages the heartbeat of the application and frame timing.
* `GameState.java`: The "Source of Truth" for all object data (Ship, Asteroids, Projectiles).
* `CollisionManager.java`: Handles interaction logic between entities using bounding-circle math.
* `Renderer.java`: Purely handles the visual representation using `Graphics2D`, fully decoupled from the game logic.
* `InputHandler.java`: Manages key bindings and mouse events using Swing Listeners.

## How to Run
1. Clone the repository.
2. Compile the Java files: `javac *.java`
3. Run the game: `java Game`

## Tech Stack
* **Language:** Java
* **Libraries:** Java Swing / AWT (Standard Library only - No external engines)
