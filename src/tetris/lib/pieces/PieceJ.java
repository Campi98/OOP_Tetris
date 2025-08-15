package tetris.lib.pieces;

import java.awt.Color;

import tetris.lib.blocks.Block;
import tetris.lib.blocks.Empty;

public class PieceJ extends Piece {

    public static Block[][] L = {
        {new Empty(),                  new Block('J',Color.BLUE)},
        {new Empty(),                  new Block('J',Color.BLUE)},
        {new Block('J',Color.BLUE), new Block('J',Color.BLUE)}
    };

    public PieceJ() {
        super(L, 0, 0);
    }
}