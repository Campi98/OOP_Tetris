package tetris.lib.pieces;

import java.awt.Color;

import tetris.lib.blocks.Block;
import tetris.lib.blocks.Empty;

public class PieceZ extends Piece {

    public static Block[][] M = {
        {new Block('Z',Color.RED), new Block('Z',Color.RED), new Empty()},
        {new Empty(),                 new Block('Z',Color.RED), new Block('Z',Color.RED)}

    };

    public PieceZ() {
        super(M, 0, 0);
    }
}