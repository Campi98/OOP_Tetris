package tetris.lib.game;

import java.awt.Graphics;
import tetris.lib.blocks.Block;
import tetris.lib.blocks.Empty;
import tetris.lib.blocks.BlockMatrix;
import tetris.lib.pieces.Piece;
import tetris.lib.pieces.TetrisPiece;

public class Board extends BlockMatrix {   //implements KeyListener

    @Override
    public void paintComponent(Graphics g) {
        draw(g, 0, 0, getWidth(), getHeight());
    }

    @Override
    public void draw(Graphics gr, int px, int py, int width, int height) {
        super.draw(gr, px, py, width, height);
        int sizeX = width / getColmuns();
        int sizeY = height / getLines();       
        current.draw(gr, px + current.getPositionX() * sizeX,
                py + current.getPositionY() * sizeY,
                sizeX * current.getColmuns(),
                sizeY * current.getLines());
    }

    /**
     * Floating piece in the board
     */
    public Piece current;

    public Board() {
        this(30, 20);
    }

    /**
     * Constructor
     *
     * @param mat matrix of board blocks
     * @param current floating piece
     */
    public Board(Block[][] mat, Piece current) {
        super(mat); // call constructor of supercalsse
        this.current = current.getClone(); // clone piece
    }

    /**
     * Copy constructor
     *
     * @param b board
     */
    public Board(Board b) {
        this(b.matrix, b.current);
    }

    /**
     * Constructor with dimensions
     * build a board with 2d board of empty pieces
     *
     * @param lines number of lines
     * @param columns number of columns
     */
    public Board(int lines, int columns) {
        resize(lines, columns);
    }

    public void resize(int lines, int columns) {
        this.matrix = new Block[lines][columns];
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[y].length; x++) {

                matrix[y][x] = new Empty();
            }
        }
        generateRandomPiece();
    }

    /**
     * generate a random floating piece
     */
    public void generateRandomPiece() {
        this.current = TetrisPiece.generateRandom();
        //update the position x of piece to the midle of the board
        this.current.setPositionX(getColmuns() / 2 - current.getColmuns() / 2);
        //top of the board
        this.current.setPositionY(0);
        repaint();
    }

    // public void generateRandomPiece() {
    //     if (!isGameOver()) {
    //         this.current = TetrisPiece.generateRandom();
    //         // Update the position x of the piece to the middle of the board
    //         this.current.setPositionX(getColmuns() / 2 - current.getColmuns() / 2);
    //         // Place the piece at the top of the board
    //         this.current.setPositionY(0);
    //         repaint();
    //     }
    // }

    /**
     * transfer the floating piece to the board
     */
    public void freezePiece() {
        //iterate blocks
        for (int y = 0; y < current.getLines(); y++) {
            for (int x = 0; x < current.getColmuns(); x++) {
                //if block is not empty
                if (!(current.getMatrix()[y][x] instanceof Empty)) {
                    //freeze block
                    this.matrix[current.getPositionY() + y][current.getPositionX() + x] = current.getMatrix()[y][x];
                }
            }
        }
        repaint();
    }

    // public void removeLine(int line) {
    //     //iterate line
    //     for (int x = 0; x < getColmuns(); x++) {
    //         //move all the blocks down
    //         for (int y = line; y > 0; y--) {
    //             matrix[y][x] = matrix[y - 1][x];
    //         }
    //         //put empty block in the top
    //         matrix[0][x] = new Empty();
    //     }
    // }

    // public void removeFullLines() {
    //     //iterate lines
    //     for (int y = 0; y < getLines(); y++) {
    //         //verify if line is full
    //         boolean full = true;
    //         for (int x = 0; x < getColmuns(); x++) {
    //             if (matrix[y][x] instanceof Empty) {
    //                 full = false;
    //                 break;
    //             }
    //         }
    //         //if line is full
    //         if (full) {
    //             //remove line
    //             removeLine(y);
    //         }
    //     }
    // }

    // /**
    //  * verify if the board is full
    //  *
    //  * @return
    //  */
    // public boolean isFull() {
    //     //iterate lines
    //     for (int y = 0; y < getLines(); y++) {
    //         //verify if line is full
    //         boolean full = true;
    //         for (int x = 0; x < getColmuns(); x++) {
    //             if (matrix[y][x] instanceof Empty) {
    //                 full = false;
    //                 break;
    //             }
    //         }
    //         //if line is full
    //         if (full) {
    //             return true;
    //         }
    //     }
    //     return false;
    // }

    @Override
    public String toString() {
        StringBuilder txt = new StringBuilder();
        //clone board
        Board tmp = new Board(this);
        //freeze the floating piece
        tmp.freezePiece();
        //get the board        
        for (int y = 0; y < getLines(); y++) {
            for (int x = 0; x < getColmuns(); x++) {
                txt.append(tmp.matrix[y][x]);
            }
            txt.append("\n");
        }
        return txt.toString();
    }

    /**
     * floating piece can move to
     *
     * @param dy displacement in y
     * @param dx displacement ix
     * @return
     */
    public boolean canMovePiece(int dy, int dx) {
        //iterate current piece block matrix
        for (int y = 0; y < current.getLines(); y++) {
            for (int x = 0; x < current.getColmuns(); x++) {
                //if block is empty - continue to next
                if (current.getMatrix()[y][x] instanceof Empty) {
                    continue;
                }
                //new position
                int px = current.getPositionX() + x + dx;
                int py = current.getPositionY() + y + dy;

                //is within limits
                if (px >= getColmuns() || px < 0 || py >= getLines() || py < 0
                        //not Empty
                        || !(matrix[py][px] instanceof Empty)) {
                    return false; // NOT MOVE
                }
            }
        }
        return true; //CAN MOVE
    }

    /**
     * Floating piece can rotate
     *
     * @return piece can rotate
     */
    public boolean canRotatePiece() {
        //clone piece
        Piece clone = current.getClone();
        //rotate clone
        clone.rotate();
        //piece is outside board
        if (clone.getPositionX() + clone.getColmuns() > getColmuns()) {
            return false;
        }
        //verify all the block of the clone
        for (int y = 0; y < clone.getLines(); y++) {
            for (int x = 0; x < clone.getColmuns(); x++) {
                //block is empty - continue to next
                if (clone.getMatrix()[y][x] instanceof Empty) {
                    continue;
                }
                //is in the limits 
                if (x < getColmuns() && x >= 0 && y < getLines() && y >= 0
                        //is not empty
                        && !(matrix[y][x] instanceof Empty)) {
                    return false; // NOT Ratation avaiable
                }
            }
        }
        return true; // Can Rotate
    }

    /**
     * move piece to left
     */
    public void moveLeft() {
        if (canMovePiece(0, -1)) {
            current.moveLeft();
            repaint();
        }
    }

    /**
     * move piece to right
     */
    public void moveRight() {
        if (canMovePiece(0, 1)) {
            current.moveRight();
            repaint();
        }
    }

    /**
     * move piece down
     */
    public void moveDown() {
        if (canMovePiece(1, 0)) {
            current.moveDown();            
            repaint();
        }
    }

    /**
     * fall down the piece
     */
    public void fallDown() {
        while (canMovePiece(1, 0)) {
            current.moveDown();
        }
    }

    /**
     * rotate piece
     */
    public void rotate() {
        if (canRotatePiece()) {
            current.rotate();
            repaint();
        }
    }

    //encapsulation
    public Piece getCurrent() {
        return current;
    }

    public void setCurrent(Piece current) {
        this.current = current;
    }
}
