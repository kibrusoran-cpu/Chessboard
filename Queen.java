package CSCI1933P2;
import java.util.Scanner;

public class Queen extends Piece {
    public Queen(int row, int col, boolean isBlack) {
        // Set Parent class's row instance variable
        super.row = row;

        // Set Parent class's col instance variable
        super.col = col;

        // Boolean representing CSCI1933P2.Piece object's color (white/black)
        super.isBlack = isBlack;

        // Setting the representation of the CSCI1933P2.Knight object (based on the color)
        // View the Unicode table in the writeup for picking CSCI1933P2.Piece char representations.
        if (isBlack) {
            // Black CSCI1933P2.Queen
            super.representation = '\u265B';
        } else {
            // White CSCI1933P2.Queen
            super.representation = '\u2655';
        }
    }
    /**
     * Checks if a move to a destination square is legal.
     * @param board     The game board.
     * @param endRow    The row of the destination square.
     * @param endCol    The column of the destination square.
     * @return True if the move to the destination square is legal, false otherwise.
     */
    public boolean isMoveLegal(Board board, int endRow, int endCol) {
        if(board.verifySourceAndDestination(this.row,this.col,endRow,endCol,isBlack)) {
            return board.verifyAdjacent(this.row, this.col, endRow, endCol)|| board.verifyDiagonal(this.row, this.col, endRow, endCol)||board.verifyVertical(this.row, this.col, endRow, endCol)|| board.verifyHorizontal(this.row, this.col, endRow, endCol);
        }
        return false;
    }
}