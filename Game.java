package CSCI1933P2;
import java.util.Scanner;
public class Game {
    //New Board object is created to apply all moves, pieces, and fen commands.
    //S is used as a scanner and when prompted is used to provide single digit ints to the board, and will prrint a different response depending on the input.
    public static void main(String[] args) {
        Board myBoard = new Board();
        Fen.load("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR", myBoard);
        myBoard.display(); //shows user the board.
        Scanner s = new Scanner(System.in);
            boolean whi = true; //needs to be true so it can go first.
        while (myBoard.isGameOver() != true) {
            //whites turn and input. White must start first.
            if (whi == true) {
                System.out.println("White's turn, pick a piece by row and col (remember to have a space)");
                    //reads starting positon of piece. (Assuming user input the right integers)
                    int startRow = s.nextInt();
                    int startCol = s.nextInt();
                System.out.println("Pick a destination by row and column");
                    //reads ending positon of piece. (Assuming user input the right integers)
                    int endRow = s.nextInt();
                    int endCol = s.nextInt();
                if (myBoard.movePiece(startRow, startCol, endRow, endCol)) {
                    myBoard.display();
                    whi = false;
                } else {
                    System.out.println("Cannot move, choose different inputs");
                }
            }
            //swaps to black
            else if ((whi!= true)) {
                System.out.println("Black's turn, pick a piece by row and col (remember to have a space)");
                    //same result as on line 16
                    int startRow = s.nextInt();
                    int startCol = s.nextInt();
                System.out.println("Pick a destination row and column");
                    //same result as on line 21
                    int endRow = s.nextInt();
                    int endCol = s.nextInt();
                if (myBoard.movePiece(startRow, startCol, endRow, endCol)) {
                    myBoard.display();
                    whi = true; //swaps back to white.
                } else {
                    System.out.println("Invalid, choose new outputs");
                }

            }
        }
        myBoard.clear(); //When there are less than 2 kings on the board, the board will clear and the game will end. (occurs in board.java)
    }
}