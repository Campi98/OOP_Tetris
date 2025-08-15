    // public boolean isGameOVer() {
    //     return current.getPositionY()== 0 && !canMovePiece(1, 0); 
    // }

    // public boolean isGameOver(){
    //     if (getColmuns()<0 || (!canMovePiece(1,0))){ // se os elementos da matriz não estiverem dentro do board ou forem impossiveis de mover, então o jogo acaba 
    //         return true;
    //     }
    //     return false; // caso contrário, não acaba
    // }

    // public void GameOver(){
    //     if (isGameOver() == true){
    //         //fazer o timer parar (falta fazer)
    //         //if(listener!=null){
    //         //    listener.onGameOver();
    //         //}
    //     }
    // }

package tetris.lib.game;

import java.util.Timer;
import java.util.TimerTask;

//import javax.swing.JLabel;
import javax.swing.JOptionPane;

import tetris.lib.blocks.Empty;

public class TetrisGame extends Board {
    Timer timer;
    boolean gameOver;
    // public int pontos = 0;
    // JLabel labPontos;

    // public void setLabPontos(JLabel labPontos) {
    //     this.labPontos = labPontos;
    // }

    // public void updateLabelText(String text) {
    //     if (labPontos != null) {
    //         labPontos.setText(text);
    //     }
    // }

    public TetrisGame() {
        super();
        timer = new Timer();
        startGame(500);
        gameOver = false;
    }

    public void startGame(int delay) {
        timer.schedule(new MoveGame(), 0, delay);
    }

    public void stopGame() {
        timer.cancel();
    }

    public boolean isGameOver() {
        return (current.getPositionY() <= 0 && !canMovePiece(1, 0)) || isTopRowOccupied();
    }

    private boolean isTopRowOccupied() {
        for (int x = 0; x < getColmuns(); x++) {
            if (!(matrix[0][x] instanceof Empty)) {
                return true; // Top row is occupied
            }
        }
        return false; // Top row is empty
    }
    
    // public void fecharJogo(){
    //     GraphicsTetrisDialog  dab = GraphicsTetrisDialog.getInstance();
    //     dab.closeDialog();
    // }

    private class MoveGame extends TimerTask {
        @Override
        public void run() {
            requestFocus();
            if (isGameOver()) {
                stopGame();
                showGameOverMessage();
                System.exit(0);
            } else if (canMovePiece(1, 0)) {
                moveDown();
            } else {
                freezePiece();
                if (!gameOver) {
                    generateRandomPiece();
                }
            }
        }
    }

    private void showGameOverMessage() {
        JOptionPane.showMessageDialog(this, "Game Over", "Game Over", JOptionPane.INFORMATION_MESSAGE);
    }

    public boolean isLineFull(int line) {
        for (int x = 0; x < matrix[line].length; x++) {
            if (matrix[line][x] instanceof Empty) {
                return false;
            }
        }
        return true;
    }

    public void deleteLine(int line) {
        for (int y = line; y > 0; y--) {
            for (int x = 0; x < matrix[y].length; x++) {
                matrix[y][x] = matrix[y - 1][x];
            }
        }
        for (int x = 0; x < matrix[0].length; x++) {
            matrix[0][x] = new Empty();
        }
        // pontos = pontos + 10;
        // labPontos.setText("Pontuação: " + pontos);
    }

    public void deleteFullLines() {
        for (int y = matrix.length - 1; y > 0; y--) {
            while (isLineFull(y)) {
                deleteLine(y);
            }
        }
    }

    @Override
    public void freezePiece() {
        super.freezePiece();
        deleteFullLines();
        if (current.getPositionY() == 0 && !canMovePiece(1, 0)) {
            gameOver = true;
        }
    }
}
