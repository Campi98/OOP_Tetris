package tetris.lib.pieces;

import java.awt.Color;

import tetris.lib.blocks.Block;

public class PieceO extends Piece {

    public static Block[][] M = {
        {new Block('O',Color.YELLOW), new Block('O',Color.YELLOW)},
        {new Block('O',Color.YELLOW), new Block('O',Color.YELLOW)}
    };

    public PieceO() {
        super(M,0,0);
    }
}