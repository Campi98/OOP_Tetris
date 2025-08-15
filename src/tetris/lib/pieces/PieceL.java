package tetris.lib.pieces;

import java.awt.Color;

import tetris.lib.blocks.Block;
import tetris.lib.blocks.Empty;

public class PieceL extends Piece {

    public static Block[][] L = {
        {new Block('L',Color.ORANGE), new Empty()},
        {new Block('L',Color.ORANGE), new Empty()},
        {new Block('L',Color.ORANGE), new Block('L',Color.ORANGE)},};

    public PieceL() {
        super(L,0,0);
    }
}