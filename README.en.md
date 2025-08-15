# Tetris (OOP Project)

Project developed for the Object-Oriented Programming class (1st year). [Versão em Português](README.md)

## Introduction
This project implements a simplified version of the classic Tetris in Java Swing, focusing on core OOP concepts:

- Composition modelling (blocks → pieces → board → game)
- Inheritance for graphical reuse (`BlockMatrix`, `Board`, `TetrisGame`)
- Enum-based factory / random piece generation (`TetrisPiece`)
- Partial separation between logic and UI through reusable drawable components (`Drawable`)

The game lets you define board dimensions, move and rotate tetrominoes, detect and clear full lines, and ends when the top becomes blocked. It is prepared for future extensions (scoring, pause, next piece preview, sound effects).

## Screenshots

<p style="display:flex; gap:8px; flex-wrap:wrap;">
  <img src="src/tetris/resources/ImgReadMe/1_menuInicial.png" alt="Main Menu" width="48%" />
  <img src="src/tetris/resources/ImgReadMe/2_regras.png" alt="Rules" width="48%" />
</p>
<p style="display:flex; gap:8px; flex-wrap:wrap;">
  <img src="src/tetris/resources/ImgReadMe/3_controlos.png" alt="Controls" width="48%" />
  <img src="src/tetris/resources/ImgReadMe/4_jogo.png" alt="Game" width="48%" />
</p>

## Architecture (Summary)

- Graphical inheritance chain: `Block` (JComponent) → used by `BlockMatrix` (JPanel) → `Board` (extends BlockMatrix) → `TetrisGame` (game cycle + extra logic).
- The active piece is a `Piece` (extends `BlockMatrix`) that "floats" above the fixed matrix; when it can no longer descend it is merged (frozen) into the board.
- Rotation implemented via matrix transpose + horizontal reflection (clockwise rotation).

## Future Improvements

1. Replace `java.util.Timer` with `javax.swing.Timer` (EDT-friendly).
2. Remove secondary UI timer and centralise the game cycle in one place.
3. Scoring system (1,2,3,4 lines = 100/300/500/800, for example).
4. Next piece preview + hold slot.
5. Pause / restart without `System.exit(0)`.
6. Sound when clearing a line (`clear.wav`).
7. Refactor to separate pure model logic from Swing layer (MVC / Observer) for testing.
8. Unit tests (rotation, collisions, line clearing, game over detection).
9. Internationalisation (PT / EN).
10. Simple wall kick adjustments for rotation near borders.