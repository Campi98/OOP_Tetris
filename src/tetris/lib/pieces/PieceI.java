package tetris.lib.pieces;

import java.awt.Color;

import tetris.lib.blocks.Block;

public class PieceI extends Piece {

    public static Block[][] M = {
        {new Block('I',Color.CYAN), new Block('I',Color.CYAN),new Block('I',Color.CYAN),new Block('I',Color.CYAN)},        
    };

    public PieceI() {
        super(M, 0, 0);
    }
}