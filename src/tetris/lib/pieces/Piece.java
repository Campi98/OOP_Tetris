package tetris.lib.pieces;

import tetris.lib.blocks.Block;
import tetris.lib.blocks.BlockMatrix;

public class Piece extends BlockMatrix {

    //position in the tetris board
    protected int positionX;
    protected int positionY;

    /**
     * Constructor
     * @param mat matriz of blocks
     * @param y position y
     * @param x  position x
     */
    public Piece(Block[][] mat, int y, int x) {
        super(mat); // call constructor of superclasse
        this.positionX = x;
        this.positionY = y;
    }
   /**
    * Copy constructor
    * @param p piece to clone
    */
    public Piece(Piece p) {
        this(p.matrix, p.positionY, p.positionX);
    }

    /**
     * Move piece to left
     */
    public void moveLeft() {
        positionX--;
    }

    /**
     * Move piece to right
     */
    public void moveRight() {
        positionX++;
    }

    /**
     * Move piece to down
     */
    
    public void moveDown() {
        positionY++;
    }

    /**
     * Clone piece
     * @return piece clone
     */
    
    @Override
    public Piece getClone() {
        return new Piece(this);
    }
    //encapsulation of atributes

    public int getPositionX() {
        return positionX;
    }

    public void setPositionX(int positionX) {
        this.positionX = positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public void setPositionY(int positionY) {
        this.positionY = positionY;
    }

    @Override
    public String toString() {
        return "(" + positionY + "," + positionX + ")\n" + super.toString();
    }
}