package tetris.lib.pieces;

import java.awt.Color;
import tetris.lib.blocks.Block;
import tetris.lib.blocks.Empty;

public class PieceT extends Piece {

    public static Block[][] M = {
        {new Block('T',Color.PINK), new Block('T',Color.PINK), new Block('T',Color.PINK)},
        {new Empty(),                  new Block('T',Color.PINK), new Empty()}

    };

    public PieceT() {
        super(M, 0, 0);
    }
}