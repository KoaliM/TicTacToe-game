package Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

import static Game.InputForGame.*;

public class TicTacToe extends JFrame {
    private static javax.swing.JPanel gameDraw;
    private static ArrayList<Rectangle2D> board;
    private Point mousePoint;
    private static Insets insets;
    private static Color steelPink;
    private static Timer timer;

    public TicTacToe(){
        setTitle("TicTacToe board");
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                insets = getInsets();
                defineBoard();
            }
        });

        steelPink = new Color(204, 51, 102);

        gameDraw = new javax.swing.JPanel(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                int width = gameDraw.getWidth();
                int height = gameDraw.getHeight();
                Graphics2D paint = (Graphics2D)g;
                paint.setColor(midnightBlue);
                paint.setStroke(new BasicStroke(3));
                paint.drawLine((int)(width/3.0), 0, (int)(width/3.0), height);
                paint.drawLine((int)(width/3.0*2), 0, (int)(width/3.0*2), height);
                paint.drawLine(0,(int)(height/3.0), width, (int)(height/3.0));
                paint.drawLine(0, (int)(height/3.0*2), width, (int)(height/3.0*2));
                boolean da = false;
                for(int i = 0; i < 3; i++){
                    for(int a = 0; a < 3; a++){
                        if(Main.mode.getBoardGame()[i][a] == 1){
                            int x = (int) (a*width/3.0 + 10);
                            int y = (int) (i*height/3.0+10);
                            paint.setStroke(new BasicStroke(6));
                            paint.setColor(midnightBlue);
                            paint.drawOval(x, y, (int) (width/3.0 - 20), (int) (width/3.0 - 20));
                        }
                        else if(Main.mode.getBoardGame()[i][a] == 2){
                            int x = (int) (a*width/3.0 + 20);
                            int y = (int) (i*height/3.0+20);
                            paint.setStroke(new BasicStroke(6));
                            paint.setColor(midnightBlue);
                            paint.drawLine(x, y, (int) ((a+1)*width/3.0-20), (int) ((i+1)*height/3.0-20));
                            paint.drawLine((int) ((a+1)*width/3.0-20), y, x, (int) ((i+1)*height/3.0-20));
                        }
                    }
                    if(Main.mode.rowWinStatement()){
                        int row = Main.mode.whichRow();
                        paint.setStroke(new BasicStroke(4));
                        paint.setColor(steelPink);
                        paint.drawLine(5, (int) ((row+0.5)*height/3.0), width - 5, (int) ((row+0.5)*height/3.0));
                        da = true;
                    }
                    else if(Main.mode.columnWinStatement()){
                        int column = Main.mode.whichColumn();
                        paint.setStroke(new BasicStroke(4));
                        paint.setColor(steelPink);
                        paint.drawLine((int)((column+0.5)*width/3.0), 5, (int)((column+0.5)*width/3.0), height-5);
                        da = true;
                    }
                    else if(Main.mode.firstDiagonalWinStatement()){
                        paint.setStroke(new BasicStroke(4));
                        paint.setColor(steelPink);
                        paint.drawLine(10, 10, width -10, height-10);
                        da = true;
                    }
                    else if(Main.mode.secondDiagonalWinStatement()){
                        paint.setStroke(new BasicStroke(4));
                        paint.setColor(steelPink);
                        paint.drawLine(width-10, 10, 10, height-10);
                        da = true;
                    }
                    else if(Main.mode.allOccupied()){
                        da = true;
                    }
                }
                if(da){
                    delay();
                }
            }
        };

        gameDraw.setPreferredSize(new Dimension(400, 400));
        gameDraw.setBackground(lavender);

        add(gameDraw);
        setContentPane(gameDraw);
        pack();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                InputForGame.restartGame();
            }
        });

        addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mousePoint = e.getPoint();
                Point2D point = new Point2D.Double(mousePoint.getX(), mousePoint.getY());
                if(Main.mode.getType().equals("single")){
                    Main.mode.singleMode(mousePoint);
                    timer.restart();
                }
                else Main.mode.dualMode(mousePoint);
            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseExited(MouseEvent e) {
            }
        });
        moveComputer();
        board = new ArrayList<>();
    }

    public static void moveComputer(){
        timer = new Timer(300, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(Main.mode.getType().equals("single")){
                    Main.second.drawSymbolComputer(Main.mode.getBoardGame());
                }
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    public void delay(){
        Timer timer = new Timer(800, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Main.mode.resetRound();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    public static void resetBoard(){
        gameDraw.repaint();
    }

    public static void defineBoard(){
        int rows = 3;
        int columns = 3;
        double width = gameDraw.getWidth()/3.0;
        double height = gameDraw.getHeight()/3.0;
        for(int i = 0; i < rows; i++){
            for(int a = 0; a < columns; a++){
                double x = a*width;
                double y = i*height + insets.top;
                board.add(new Rectangle2D.Double(x, y, width, height));
            }
        }
    }

    public static ArrayList<Rectangle2D> getBoard(){
        return board;
    }
}
