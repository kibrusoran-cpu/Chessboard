package CSCI1933P2;

import java.sql.SQLOutput;
public class Board {
    private Piece[][] board;
    public boolean p_empty;//Checks if a piece path of movement is empty.
    public int r_distance; //distance between startRow and endRow
    public int c_distance; //distance between startCol and endCol


    /**
     * Default Constructor
     */
    public Board() {
        // initialize the board to chessboard dimensions.
        this.board = new Piece[8][8];
    }

    // Accessor Methods

    /**
     * Gets the piece at a particular row and column of the board.
     *
     * @param row The row of the piece to be accessed.
     * @param col The column of the piece to be accessed.
     * @return The piece at the specified row and column of the board.
     */
    public Piece getPiece(int row, int col) {
        return this.board[row][col];
    }


    /**
     * Sets the piece at a particular row and column of the board.
     *
     * @param row   The row to place the piece at.
     * @param col   The column to place the piece at.
     * @param piece The piece to place at the specified row and column.
     */
    public void setPiece(int row, int col, Piece piece) {
        this.board[row][col] = piece;
    }

    /**
     * Verifies that the source and destination of a move are valid by performing the following checks:
     * 1. ALL rows and columns provided must be >= 0.
     * 2. ALL rows and columns provided must be < 8.
     * 3. The start position of the move must contain a piece.
     * 4. The piece at the starting position must be the correct color.
     * 5. The destination must be empty OR must contain a piece of the opposite color.
     *
     * @param startRow The starting row of the move.
     * @param startCol The starting column of the move.
     * @param endRow   The ending row of the move.
     * @param endCol   The ending column of the move.
     * @param isBlack  The expected color of the starting piece.
     * @return True if the above conditions are met, false otherwise.
     */
    public boolean verifySourceAndDestination(int startRow, int startCol, int endRow, int endCol, boolean isBlack) {
        return (endRow < 8 && endCol < 8 && endRow >= 0 && endCol >= 0)
                &&(startRow < 8 && startCol < 8 && startRow >= 0 && startCol >= 0)
                && (this.board[startRow][startCol] != null)
                &&(this.board[startRow][startCol].getIsBlack() == isBlack) &&
                (this.board[endRow][endCol]==null||this.board[endRow][endCol].getIsBlack()!=isBlack);//Lean about negation issues.
    }
    /**
     * Verifies that the source and destination of a move are adjacent squares (within 1 square of each other)
     * Example, CSCI1933P2.Piece P is adjacent to the spots marked X:
     * OOOOO
     * OXXXO
     * OXPXO
     * OXXXO
     * OOOOO
     *
     * @param startRow The starting row of the move.
     * @param startCol The starting column of the move.
     * @param endRow   The ending row of the move.
     * @param endCol   The ending column of the move.
     * @return True if the source and destination squares are adjacent, false otherwise.
     */
    //Uses r_distance and c_distance to check if the piece has moved the right amount.
    public boolean verifyAdjacent(int startRow, int startCol, int endRow, int endCol) {
        r_distance = endRow - startRow;
        c_distance = startCol - endCol;
        return (r_distance <= 1 && r_distance >= -1) && (c_distance <= 1 && c_distance >= -1);

    }


    /**
     * Verifies that a source and destination are in the same row and that there are no pieces on squares
     * between the source and the destination.
     *
     * @param startRow The starting row of the move.
     * @param startCol The starting column of the move.
     * @param endRow   The ending row of the move.
     * @param endCol   The ending column of the move.
     * @return True if source and destination are in same row with no pieces between them, false otherwise.
     */
    public boolean verifyHorizontal(int startRow, int startCol, int endRow, int endCol) {
        p_empty=true;
        //to avoid issues if the piece is moved to the spot its already in.
        if(startRow==endRow&&startCol==endCol){
            return true;
        }
        //Math.min and Math.max used to determine the starting point of the row, and to check where to start the checking if the path is empty.
        for (int i=startRow, j=Math.min(startCol,endCol)+1;j<Math.max(startCol,endCol);j++){
            if (this.board[i][j]!=null){
                p_empty=false;
            }
        }
        return (startRow == endRow) && (startCol < 8 && startCol >= 0 && endCol >= 0 && endCol < 8) && p_empty;
    }

    /**
     * Verifies that a source and destination are in the same column and that there are no pieces on squares
     * between the source and the destination.
     *
     * @param startRow The starting row of the move.
     * @param startCol The starting column of the move.
     * @param endRow   The ending row of the move.
     * @param endCol   The ending column of the move.
     * @return True if source and destination are in same column with no pieces between them, false otherwise.
     */
        /*verify method utlizes Math.min and Math.Max to check which direction the piece is moving in
    and to make sure that the p_empty, which represents if the path is null throughout its entierty, is true.
    Conditions in an if statement are used to make sure parameters within verifySourceAndDestination are met.
    * */
    public boolean verifyVertical(int startRow, int startCol, int endRow, int endCol) {
        p_empty=true; //checks if the piece's path is empty.
        //to avoid issues if the piece is moved to the spot its already in.
        if (startRow==endRow&&startCol==endCol){
            return true;
        }
        //Math.min and Math.max used to determine the starting point of the row, and to check where to start the checking if the path is empty.
        for (int i=startCol,j=Math.min(startRow,endRow)+1;j<Math.max(startRow,endRow);j++){
            if (this.board[j][i]!=null){
                p_empty=false;
            }
        }
        return (startCol == endCol) && (startRow < 8 && startRow >= 0 && endRow >= 0 && endRow < 8) && (p_empty);
    }
    /**
     * Verifies that a source and destination are on the same diagonal and that there are no pieces on squares
     * between the source and the destination.
     *
     * @param startRow The starting row of the move.
     * @param startCol The starting column of the move.
     * @param endRow   The ending row of the move.
     * @param endCol   The ending column of the move.
     * @return True if source and destination are on the same diagonal with no pieces between them, false otherwise.
     */
    public boolean verifyDiagonal(int startRow, int startCol, int endRow, int endCol) {
        r_distance = Math.abs(endRow - startRow); //use of variable at the top of the file.
        c_distance = Math.abs(endCol - startCol);
        p_empty=true; //checks if the path of the piece is empty.
        if(startRow==endRow&&startCol==endCol){//to avoid issues if the piece is moved to the spot its already in.
            return true;
        }
        if(r_distance!=c_distance){
            return false;
        }
        if (startRow-startCol==endRow-endCol){
            for (int i=Math.min(startRow,endRow)+1;i<Math.max(startRow,endRow);i++) { // makes goes to the start row. //make sure the starting spot is not read as it should already have the piece in it before it gets moved to the end point.
                if (this.board[i][(startCol-startRow)+(i)] != null) {
                    p_empty = false;
                }
            }
            return p_empty;
        }
        else if (startCol+startRow==endCol+endRow){
        for (int i=Math.min(startRow,endRow)+1; i<Math.max(startRow,endRow) ;i++) { // makes goes to the start row. //make sure the starting spot is not read as it should already have the piece in it before it gets moved to the end point.
            if (this.board[i][(startRow+startCol)-i] != null) {
                p_empty=false;
                }
            }
        }
        return p_empty;
    }
        // Game functionality methods

        /**
         * Moves the piece from startRow, startCol to endRow, endCol if it is legal to do so.
         * IMPORTANT: Make sure to update the internal position of the piece, and the starting position of the piece to null!
         * @param startRow  The starting row of the move.
         * @param startCol  The starting column of the move.
         * @param endRow    The ending row of the move.
         * @param endCol    The ending column of the move.
         * @return Whether the move was successfully completed or not. (Moves are not completed if they are not legal.)
         */
        /*
        movePiece checks if the space a piece is moving to is empty and if the move is legal for the piece being moved.
        If it is the piece is moved into where endRow and endCol is located and its previous position turned null.
        To avoid one piece existing in two spots.
         */
        public boolean movePiece(int startRow, int startCol, int endRow, int endCol){
            Piece piece=getPiece(startRow,startCol);
            if(piece!=null&&piece.isMoveLegal(this,endRow,endCol)){
                setPiece(endRow,endCol,piece);
                this.board[startRow][startCol]=null;// set previous spot in original to null
                piece.setPosition(endRow,endCol);
                return true;
            }
            else{
                return false;
            }

        }


        /**
         * Returns true if there are fewer than TWO kings on the board.
         * @return If the game is in a game over state.
         */
        public boolean isGameOver () {
            int k_count = 0; //number of kings in play.
            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 8; j++) {
                    if ((this.board[i][j]!=null)&&(this.board[i][j].getClass() == King.class)) {//could
                        k_count++;
                    }
                }
            }
            if (k_count < 2) { //if there are less then 2 kings the game ends/1 king is captured.
                System.out.println("Game Over!");
                return true;
            } else {
                return false;
            }

        }

        /**
         * Sets all indexes in the board to null
         */
        public void clear () {
            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 8; j++) {
                    this.board[i][j] = null;
                }
            }}


            public void display () {
                System.out.print("\t\t\t");
                for (int i = 0; i < 8; i++) {
                    System.out.print(i + "\t\t");
                }
                System.out.print("\n");
                for (int i = 0; i < 8; i++) {
                    System.out.print("\t" + i + "\t");
                    for (int j = 0; j < 8; j++) {
                        if (board[i][j] == null) {
                            System.out.print("|\t\t");
                        } else {
                            System.out.print("|\t" + board[i][j] + "\t");
                        }
                    }
                    System.out.print("|\n");
                }
            }

            public String toString () {
                StringBuilder out = new StringBuilder();
                out.append(" ");
                for (int i = 0; i < 8; i++) {
                    out.append(" ");
                    out.append(i);
                }
                out.append('\n');
                for (int i = 0; i < board.length; i++) {
                    out.append(i);
                    out.append("|");
                    for (int j = 0; j < board[0].length; j++) {
                        out.append(board[i][j] == null ? "\u2001|" : board[i][j] + "|");
                    }
                    out.append("\n");
                }
                return out.toString();
            }
}





