package tetris.lib.pieces;

import java.util.Random;

public enum TetrisPiece {
    L(new PieceL()),
    O(new PieceO()),
    S(new PieceS()),
    Z(new PieceZ()),
    J(new PieceJ()),
    T(new PieceT()),
    I(new PieceI());

    Piece piece;

    private TetrisPiece(Piece piece) {
        this.piece = piece;
    }
    
    //random generator
    private static Random rnd = new Random();

    public static Piece generateRandom() {
        switch (rnd.nextInt(7)) {
            case 0:
                return L.piece.getClone();
            case 1:
                return O.piece.getClone();
            case 2:
                return S.piece.getClone();
            case 3:
                return Z.piece.getClone();
            case 4:
                return J.piece.getClone();
            case 5:
                return I.piece.getClone();
            default:
                return T.piece.getClone();
        }
    }
}