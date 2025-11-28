package CSCI1933P2;
import java.util.Scanner;
public class Pawn extends Piece {

    /**
     * Constructor.
     * @param row   The current row of the pawn.
     * @param col   The current column of the pawn.
     * @param isBlack   The color of the pawn.
     */
    public Pawn(int row, int col, boolean isBlack) {
        // Set Parent class's row instance variable
        super.row = row;


        // Set Parent class's col instance variable
        super.col = col;

        // Boolean representing CSCI1933P2.Piece object's color (white/black)
        super.isBlack = isBlack;

        // Setting the representation of the CSCI1933P2.Pawn object (based on the color)
        // View the Unicode table in the writeup for picking CSCI1933P2.Piece char representations.
        if (isBlack){
            // Black CSCI1933P2.Pawn
            super.representation = '\u265F';
        }
        else{
            // White CSCI1933P2.Pawn
            super.representation = '\u2659';
        }
    }

    /**
     * Handle promotion of a pawn.
     * @param board Board instance
     * @param row Current row of the pawn
     * @param col Current col of the pawn
     * @param isBlack Color of the pawn
     */
    //Akul Mundada stated that the promotePawn was not nessary to implement, and its fine to ignore.
    public void promotePawn(Board board, int row, int col, boolean isBlack) {
        if (isBlack){
            /*when black pawn reaches the opposite side of the board. User can type one of four options.
            between Bishop, Knight, Rook, and Queen.*/
            if(row==7&&col<=7){
                System.out.println("Pawn promotion, type Bishop, Knight, Rook, or Queen (first letter must be captalised):");
                Scanner s=new Scanner(System.in);
                s.nextLine();
                String replace=""+s;
                switch (replace){
                    case "Bishop": board.setPiece(7,this.col,new Bishop(this.row,this.col,isBlack));
                    break;
                    case "Knight": board.setPiece(7,this.col,new Knight(this.row,this.col,isBlack));
                        break;
                    case "Rook":
                        board.setPiece(7,this.col,new Rook(this.row,this.col,isBlack));
                        break;
                    case "Queen": board.setPiece(7,this.col,new Queen(this.row,this.col,isBlack));
                        break;
                    default:
                        System.out.println("Cannot replace pawn with that");}
            }
        }
        if(!isBlack){
            if(row==0&&col<=7){ //when white pawn reaches opposite side of the board.
                System.out.println("Pawn promotion, type Bishop, Knight, Rook, or Queen (first letter must be captalised):");
                Scanner s=new Scanner(System.in);
                String replace=""+s;
                switch (replace){
                    case "Bishop": board.setPiece(0,this.col,new Bishop(this.row,this.col,!isBlack));
                        break;
                    case "Knight": board.setPiece(0,this.col,new Knight(this.row,this.col,!isBlack));
                        break;
                    case "Rook": board.setPiece(0,this.col,new Rook(this.row,this.col,!isBlack));
                        break;
                    case "Queen": board.setPiece(0,this.col,new Queen(this.row,this.col,!isBlack));
                        break;
                    default:
                        System.out.println("Cannot replace pawn with that");}
            }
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
        if (board.verifyVertical(row, col, endRow, endCol) && board.getPiece(endRow, endCol) == null) {
            // Case 1: Forward movement to empty square.
            // Determine if the distance being moved is valid.
            if (this.isBlack) {
                return (endRow == this.row + 1) || ((endRow == this.row + 2) && (this.row == 1));
            } else {
                return (endRow == this.row - 1) || ((endRow == this.row - 2) && (this.row == 6));
            }
        }

        else if (this.col == endCol+1 || this.col == endCol-1) {
            // Case 2: Capturing a piece.
            if (board.getPiece(endRow, endCol) != null && board.getPiece(endRow, endCol).getIsBlack() != this.isBlack) {
                // There is a piece of the opposite color to be captured.
                if (this.isBlack) {
                    return (endRow == this.row + 1);
                } else {
                    return (endRow == this.row - 1);
                }
            } else {
                return false;
            }
        }

        else {
            // Case 3: Moving in a non-adjacent column. (illegal move)
            return false;
        }
    }
}