package CSCI1933P2;
import java.util.Scanner;

public class Knight extends Piece {
    public Knight(int row, int col, boolean isBlack) {
        // Set Parent class's row instance variable
        super.row = row;

        // Set Parent class's col instance variable
        super.col = col;

        // Boolean representing CSCI1933P2.Piece object's color (white/black)
        super.isBlack = isBlack;

        // Setting the representation of the CSCI1933P2.Knight object (based on the color)
        // View the Unicode table in the writeup for picking CSCI1933P2.Piece char representations.
        if (isBlack) {
            // Black CSCI1933P2.Knight
            super.representation = '\u265E';
        } else {
            // White CSCI1933P2.Knight
            super.representation = '\u2658';
        }
    }
    /**
     * Checks if a move to a destination square is legal.
     * @param board     The game board.
     * @param endRow    The row of the destination square.
     * @param endCol    The column of the destination square.
     * @return True if the move to the destination square is legal, false otherwise.
     */
    //Math.pow used in reference to a formula to match the movements of Rook.
    public boolean isMoveLegal(Board board, int endRow, int endCol) {
        if(board.verifySourceAndDestination(this.row,this.col,endRow,endCol,isBlack)){
            return (Math.pow((this.row-endRow),2) + Math.pow((this.col-endCol),2))==5;
        }
        else{
            return false;
        }
    }
}