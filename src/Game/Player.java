package Game;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

public class Player {
    private String name;
    private String figure;
    private int points;
    private String type;
    private String turn;
    private boolean center;
    private boolean corner;


    public Player(String name, String type, String figure, String turn){
        this.name = name;
        this.type = type;
        this.figure = figure;
        this.setPoints(0);
        this.setTurn(turn);
        this.setCenter(false);
        this.setCorner(false);
    }

    public void setCorner(boolean corner){
        this.corner = corner;
    }

    public void setCenter(boolean center){
        this.center = center;
    }

    public void setPoints(int points){
        this.points = points;
    }

    public void setTurn(String turn){
        this.turn = turn;
    }

    public String getTurn(){
        return turn;
    }

    public int getPoints(){
        return points;
    }

    public String getName(){
        return name;
    }


    public void drawSymbolPerson(Point2D mouse, int[][] board, ArrayList<Rectangle2D> boardGame)throws Exception{
        int cellWidth = (int) boardGame.get(1).getWidth();
        int cellHeight = (int) boardGame.get(1).getHeight();
        for(int i = 0; i < boardGame.size(); i++){
            if(boardGame.get(i).contains(mouse)){
                int column = (int) (boardGame.get(i).getX()/cellWidth);
                int row = (int) (boardGame.get(i).getY()/cellHeight);
                if(figure.equals("circle")){
                    if(board[row][column] == 1 || board[row][column] == 2) throw new Exception();
                    else board[row][column] = 1;
                }
                else{
                    if(board[row][column] == 2 || board[row][column] == 1) throw new Exception();
                    else board[row][column] = 2;
                }
            }
        }
        TicTacToe.resetBoard();
    }

    public void centerStrategy(int[][] board){
        int[][] sides = {{1,0}, {2,1},{1,2}, {0,1}};
        int[][] corners = {{0,0}, {0,2}, {2,0}, {2,2}};
        if(checkWin(board)) return;
        if(block(board)) return;

        for(int[] side: sides){
            int row = side[0];
            int col = side[1];
            if(board[row][col] == 1){
                int positionRow = Math.abs(row - 2);
                int positionCol = Math.abs(col - 2);
                if(positionCol == 1){
                    if(Math.random() < 0.5) positionCol = 0;
                    else positionCol = 2;
                }
                if(positionRow == 1){
                    if(Math.random() < 0.5) positionRow = 0;
                    else positionRow = 2;
                }
                if(board[positionRow][positionCol] !=0){
                    for(int[] s: corners){
                        int r = s[0];
                        int c = s[1];
                        if(board[r][c] == 0){
                            board[r][c] = 2;
                            return;
                        }
                    }
                    for(int[] backup:sides){
                        int r = backup[0];
                        int c = backup[1];
                        if(board[r][c] == 0){
                            board[r][c] = 2;
                            return;
                        }
                    }
                }
            }
        }
        for(int[] corner: corners) {
            int row = corner[0];
            int col = corner[1];
            if (board[row][col] == 1) {
                board[Math.abs(row - 2)][Math.abs(col - 2)] = 2;
                return;
            }
        }
        for(int[] cor: corners){
            int row = cor[0];
            int col = cor[1];
            if(board[row][col] == 0){
                board[row][col] = 2;
                return;
            }
        }
    }

    public void cornerStrategy(int[][] board){
        int[][] sides = {{1,0}, {2,1},{1,2}, {0,1}};
        int[][] corners = {{0,0}, {0,2}, {2,0}, {2,2}};
        if(checkWin(board)) return;
        if(block(board)) return;

        for(int[] cor: corners){
            int row = cor[0];
            int col = cor[1];
            if(board[row][col] == 2){
                if(board[row][Math.abs(col-2)] == 0){
                    board[row][Math.abs(col-2)] = 2;
                    return;
                }
                int c = Math.abs(col-2);
                if(board[Math.abs(row-2)][Math.abs(Math.abs(c-2))] == 0){
                    board[Math.abs(row-2)][Math.abs(Math.abs(col-2)-2)] = 2;
                    return;
                }
            }
        }
        for(int[] cor: corners) {
            int row = cor[0];
            int col = cor[1];
            if(board[row][col] == 0){
                board[row][col] = 2;
                return;
            }
        }
        for(int[] si: sides){
            int row = si[0];
            int col = si[1];
            if(board[row][col] == 0){
                board[row][col] = 2;
                return;
            }
        }
    }

    public void drawSymbolComputer(int[][] board){
        int[][] corners = {{0,0}, {0,2}, {2,0}, {2,2}};
        if(!center && !corner){
            int strategy = (int)(Math.random()*2 + 1);
            switch(strategy) {
                case 1:
                    board[1][1] = 2;
                    center = true;
                    break;
                case 2:
                    int cor = (int)(Math.random()*4);
                    board[corners[cor][0]][corners[cor][1]] = 2;
                    corner = true;
                    break;
            }
        }
        else if(center) centerStrategy(board);
        else cornerStrategy(board);
        TicTacToe.resetBoard();
    }

    public boolean checkWin(int[][] board){
        for(int i = 0; i < 3; i++){
            if(line(board[i][0], board[i][1], board[i][2], 2)){
                for(int a =0; a<3; a++){
                    if(board[i][a] == 0){
                        board[i][a] = 2;
                        return true;
                    }
                }
            }
            else if(line(board[0][i], board[1][i], board[2][i], 2)){
                for(int a = 0; a < 3; a++){
                    if(board[a][i] == 0){
                        board[a][i] = 2;
                        return true;
                    }
                }
            }
        }
        if(line(board[0][0], board[1][1], board[2][2], 2)){
            for(int i = 0; i < 3; i++){
                if(board[i][i] == 0){
                    board[i][i] = 2;
                    return true;
                }
            }
        }
        else if(line(board[2][0], board[1][1], board[0][2], 2)){
            for(int i = 0; i < 3; i++){
                int br = 2-i;
                if(board[br][i] == 0){
                    board[br][i] = 2;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean block(int[][] board){
        for(int i = 0; i < 3; i++){
            if(line(board[i][0], board[i][1], board[i][2], 1)){
                for(int a =0; a<3; a++){
                    if(board[i][a] == 0){
                        board[i][a] = 2;
                        return true;
                    }
                }
            }
            else if(line(board[0][i], board[1][i], board[2][i], 1)){
                for(int a = 0; a < 3; a++){
                    if(board[a][i] == 0){
                        board[a][i] = 2;
                        return true;
                    }
                }
            }
        }
        if(line(board[0][0], board[1][1], board[2][2], 1)){
            for(int i = 0; i < 3; i++){
                if(board[i][i] == 0){
                    board[i][i] = 2;
                    return true;
                }
            }
        }
        else if(line(board[2][0], board[1][1], board[0][2], 1)){
            for(int i = 0; i < 3; i++){
                int br = 2-i;
                if(board[br][i] == 0){
                    board[br][i] = 2;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean line(int a, int b, int c, int symbol){
        return (a == symbol && b == symbol && c == 0 || a ==symbol && b == 0 && c == symbol || a == 0 && b == symbol && c == symbol);
    }
}
