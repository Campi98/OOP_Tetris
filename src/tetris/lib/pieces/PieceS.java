package tetris.lib.pieces;

import java.awt.Color;

import tetris.lib.blocks.Block;
import tetris.lib.blocks.Empty;

public class PieceS extends Piece {

    public static Block[][] M = {
        {new Empty(),                   new Block('S',Color.GREEN), new Block('S',Color.GREEN)},
        {new Block('S',Color.GREEN), new Block('S',Color.GREEN), new Empty() }

    };

    public PieceS() {
        super(M, 0, 0);
    }
}