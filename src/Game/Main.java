package Game;

import java.awt.*;

public class Main {
    static Player first;
    static Player second;
    static GameMode mode;

    public static void main(String[] args){
        EventQueue.invokeLater(new Runnable(){
            public void run() {
                InputForGame inGame = new InputForGame();
                inGame.setVisible(true);
            }
        });
    }

    public static void startGame(String firstName, String secondName, int roundsCount, String modeInGame) throws Exception{
        if(firstName.isEmpty() || secondName.isEmpty() || roundsCount==0 || modeInGame.isEmpty()){
            throw new Exception();
        }
        else{
            mode = new GameMode(modeInGame, roundsCount);
            first = new Player(firstName, "person", "circle", "first");
            if(secondName.equals("computer")) second = new Player(secondName,"computer", "cross", "second");
            else second = new Player(secondName, "person", "cross", "second");
        }
    }
}
