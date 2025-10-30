package Game;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.geom.Point2D;

public class GameMode {
    private int rounds;
    private String type;
    private int[][] boardGame;
    private int completeRounds;
    private String winnerOfRound;
    private boolean winners;
    private int column;
    private int row;

    public GameMode(String type, int rounds){
        this.type = type;
        this.rounds = rounds;
        boardGame = new int[3][3];
        this.completeRounds = rounds;
    }

    public int getRounds(){
        return rounds;
    }

    public void setRounds(int rounds){
        this.rounds = rounds;
    }

    public void setBoardGame(int[][] boardGame){
        this.boardGame = boardGame;
    }

    public boolean columnWinStatement(){
        for(int c = 0; c < 3;c++){
            boolean da = true;
            int symbol = boardGame[0][c];
            if(symbol == 0){
                da = false;
                continue;
            }
            for(int b = 1; b<3; b++){
                if(symbol != boardGame[b][c] || boardGame[b][c] == 0){
                    da = false;
                    break;
                }
            }
            if(da){
                column = c;
                setTheWinnerOfTheRound(symbol);
                return true;
            }
        }
        return false;
    }

    public int whichRow(){
        return row;
    }

    public int whichColumn(){
        return column;
    }

    public boolean firstDiagonalWinStatement(){
        boolean da = true;
        int symbol = 0;
        for(int m = 0; m < 3; m++){
            symbol = boardGame[0][0];
            if(symbol == 0){
                da = false;
                break;
            }
            else if(symbol != boardGame[m][m] || boardGame[m][m] == 0){
                da = false;
                break;
            }
        }
        if(da){
            setTheWinnerOfTheRound(symbol);
            return true;
        }
        return false;
    }

    public boolean secondDiagonalWinStatement(){
        boolean da = true;
        int symbol = 0;
        int br = 2;
        for(int n = 0; n <=2; n++){
            symbol = boardGame[2][0];
            if(symbol == 0){
                da = false;
                break;
            }
            else if(symbol!= boardGame[br][n] || boardGame[br][n] == 0){
                da = false;
                break;
            }
            br--;
        }
        if(da){
            setTheWinnerOfTheRound(symbol);
            return true;
        }
        return false;
    }

    public boolean rowWinStatement(){
        for(int i = 0; i < 3; i++){
            boolean da = true;
            int symbol = boardGame[i][0];
            if(symbol == 0){
                da = false;
                continue;
            }
            for(int a = 1; a < 3; a++){
                if(symbol != boardGame[i][a] || boardGame[i][a] == 0){
                    da = false;
                    break;
                }
            }
            if(da){
                row = i;
                setTheWinnerOfTheRound(symbol);
                return true;
            }
        }
        setTheWinnerOfTheRound(0);
        return false;
    }

    public void setTheWinnerOfTheRound(int symbol){
        switch(symbol){
            case 1:
                winnerOfRound = "first";
                break;
            case 2:
                winnerOfRound = "second";
                break;
            case 0:
                winnerOfRound = "nobody";
                break;
        }

    }

    public boolean allOccupied(){
        for(int i = 0; i < 3; i++){
            for(int a = 0; a < 3; a++){
                if(boardGame[i][a] == 0){
                    return false;
                }
            }
        }
        setTheWinnerOfTheRound(0);
        return true;
    }

    public int[][] getBoardGame(){
        return boardGame;
    }

    public void singleMode(Point2D mousePoint){
        try {
            if (rounds != 0) {
                Main.first.drawSymbolPerson(mousePoint, boardGame, TicTacToe.getBoard());
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "This cell is already occupied. Choose another one.");
        }
    }

    public void dualMode(Point2D mousePoint){
        if (Main.first.getTurn().equals("first") && rounds != 0) {
            try {
                Main.first.drawSymbolPerson(mousePoint, boardGame, TicTacToe.getBoard());
                Main.first.setTurn("second");
                Main.second.setTurn("first");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "This cell is already occupied. Choose another one.");
            }
        } else {
            try {
                Main.second.drawSymbolPerson(mousePoint, boardGame, TicTacToe.getBoard());
                Main.second.setTurn("second");
                Main.first.setTurn("first");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "This cell is already occupied. Choose another one.");
            }
        }
    }

    public String getType(){
        return type;
    }

    public void clearInt(){
        for(int i = 0; i < 3; i++){
            for(int a =0; a < 3;a++){
                boardGame[i][a] = 0;
            }
        }
        setBoardGame(boardGame);
    }

    public void resetRound() {
        setRounds(getRounds()-1);
        Main.first.setTurn("first");
        Main.second.setTurn("second");
        Main.second.setCenter(false);
        Main.second.setCorner(false);
        if (winnerOfRound.equals("first")) Main.first.setPoints(Main.first.getPoints() + 1);
        else if(winnerOfRound.equals("second")) Main.second.setPoints(Main.second.getPoints() + 1);
        clearInt();
        InputForGame.changeResult(Main.first.getPoints(), Main.second.getPoints());
        if(rounds == 0){
            Timer timer = new Timer(30, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    checkFinalWinner(Main.first.getPoints(), Main.second.getPoints());
                }
            });
            timer.setRepeats(false);
            timer.start();
        }
        if(rounds!=0) TicTacToe.moveComputer();
        TicTacToe.resetBoard();
    }

    public void checkFinalWinner(int points1, int points2){
        String winnerName;
        int response;
        if(points1 == points2) response = JOptionPane.showConfirmDialog(null, String.format("It is a tie.%nDo you want to play a new game with the same requirements?"), "Winner", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        else{
            if(points1 > points2) winnerName = Main.first.getName();
            else winnerName = Main.second.getName();
            response = JOptionPane.showConfirmDialog(null, String.format("The winner is %s. Congratulations!%nDo you want to play a new game with the same requirements?",  winnerName), "Winner", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        }
        if(response == JOptionPane.NO_OPTION){
            InputForGame.restartGame();
            InputForGame.terminateMorskiShach();
        }
        else{
            Main.first.setTurn("first");
            Main.second.setTurn("second");
            setRounds(completeRounds);
            InputForGame.changeResult(0, 0);
            TicTacToe.moveComputer();
        }
        Main.first.setPoints(0);
        Main.second.setPoints(0);
    }

    public int getCompleteRounds(){
        return completeRounds;
    }
}
