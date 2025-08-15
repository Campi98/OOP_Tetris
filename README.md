# Tetris (Projeto POO)

Projeto para a cadeira de Programação Orientada a Objetos (1º ano). [English Version](README.en.md)

## Introdução
Este projeto implementa uma versão simplificada do clássico Tetris em Java Swing, focando conceitos fundamentais de POO:

- Modelação por composição (blocos → peças → tabuleiro → jogo)
- Herança para reutilização gráfica (`BlockMatrix`, `Board`, `TetrisGame`)
- Enum para fabrico/geração aleatória de peças (`TetrisPiece`)
- Separação (parcial) entre lógica e interface gráfica através de componentes reutilizáveis desenháveis (`Drawable`)

O jogo permite criar um tabuleiro com dimensões configuráveis, mover e rodar tetraminós, detectar linhas completas e terminar quando o topo fica bloqueado. Está preparado para extensões futuras (pontuação, pausa, próxima peça, efeitos sonoros).

## Prints

<p style="display:flex; gap:8px; flex-wrap:wrap;">
  <img src="src/tetris/resources/ImgReadMe/1_menuInicial.png" alt="Menu Inicial" width="48%" />
  <img src="src/tetris/resources/ImgReadMe/2_regras.png" alt="Regras" width="48%" />
</p>
<p style="display:flex; gap:8px; flex-wrap:wrap;">
  <img src="src/tetris/resources/ImgReadMe/3_controlos.png" alt="Controlos" width="48%" />
  <img src="src/tetris/resources/ImgReadMe/4_jogo.png" alt="Jogo" width="48%" />
</p>

## Arquitetura (Resumo)

- Herança gráfica: `Block` (JComponent) → usado por `BlockMatrix` (JPanel) → `Board` (extende BlockMatrix) → `TetrisGame` (loop + lógica adicional).
- A peça atual é um `Piece` (herda de `BlockMatrix`) que "flutua" sobre a matriz fixa; quando já não pode descer é incorporada (freeze) no tabuleiro.
- Rotação implementada via transposição + reflexão horária da matriz de blocos.

## Possíveis Melhorias Futuras

1. Substituir `java.util.Timer` por `javax.swing.Timer` (thread-safe no EDT).
2. Remover segundo timer na UI e centralizar loop num único ponto.
3. Sistema de pontuação (1,2,3,4 linhas = 100/300/500/800, por ex.).
4. Próxima peça (preview) + hold.
5. Pausa / reiniciar sem `System.exit(0)`. 
6. Som ao limpar linha (`clear.wav`).
7. Refatorar para separar lógica (modelo) da camada Swing (MVC / Observer) para testes.
8. Testes unitários (rotação, colisões, limpeza de linhas, game over).
9. Internacionalização (Português / Inglês).
10. Ajustes de rotação junto à parede (wall kicks simples).