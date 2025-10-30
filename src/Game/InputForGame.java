package Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class InputForGame extends JFrame {
    public static Color lavender;
    public static Color midnightBlue;
    public static Color champagne;
    private javax.swing.JPanel input;
    private static javax.swing.JRadioButton singleMode;
    private static javax.swing.JRadioButton dualMode;
    private javax.swing.JLabel welcome;
    private javax.swing.JButton startGame;
    private static javax.swing.JLabel result;
    private javax.swing.JLabel mode;
    private static javax.swing.JTextField firstName;
    private static javax.swing.JTextField secondName;
    private static javax.swing.JLabel vs;
    private static javax.swing.JLabel resultLabel;
    private javax.swing.JLabel chooseRounds;
    private static javax.swing.JTextField rounds;
    private javax.swing.JButton restart;
    private static ButtonGroup buttonsMode;
    private static TicTacToe morskiShach;

    public InputForGame(){
        setTitle("Requirements");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        lavender = new Color(230, 230, 250);
        midnightBlue = new Color(25, 25, 112);
        champagne = new Color(247, 231,206);
        input = new javax.swing.JPanel(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                int width = getWidth();
                int height = getHeight();
                Graphics2D painter = (Graphics2D)g;
                painter.setColor(midnightBlue);
                painter.setStroke(new BasicStroke(2));
                painter.drawLine(width/2 - 60, 100, width/2 - 60, height-200);
            }
        };
        input.setPreferredSize(new Dimension(600,500));
        input.setBackground(lavender);

        vs = new javax.swing.JLabel("VS");
        vs.setVisible(false);
        vs.setFont(new Font("Comic Sans", Font.BOLD, 20));
        vs.setForeground(midnightBlue);

        singleMode = new javax.swing.JRadioButton("Single mode");
        dualMode = new javax.swing.JRadioButton("Dual mode");
        singleMode.setFont(new Font("Comic Sans", Font.ITALIC, 20));
        singleMode.setBackground(lavender);
        singleMode.setForeground(midnightBlue);
        dualMode.setFont(new Font("Comic Sans", Font.ITALIC, 20));
        dualMode.setBackground(lavender);
        dualMode.setForeground(midnightBlue);
        buttonsMode = new ButtonGroup();
        buttonsMode.add(singleMode);
        buttonsMode.add(dualMode);

        singleMode.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if(!firstName.isVisible()) firstName.setVisible(true);
                if(!vs.isVisible()) vs.setVisible(true);
                if(!secondName.isVisible()) secondName.setVisible(true);
                secondName.setText("Computer");
                secondName.setEditable(false);
            }
        });

        dualMode.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if(dualMode.isSelected()) {
                    if (!firstName.isVisible()) firstName.setVisible(true);
                    if (!vs.isVisible()) vs.setVisible(true);
                    if (!secondName.isVisible()) secondName.setVisible(true);
                    if(secondName.getText().equals("Computer")){
                        secondName.setEditable(true);
                        secondName.setText("");
                    }
                }
            }
        });

        welcome = new javax.swing.JLabel("Please set the requirements for the Tic Tac Toe game");
        welcome.setFont(new Font("Comic Sans", Font.ITALIC | Font.BOLD, 22));
        welcome.setForeground(midnightBlue);
        welcome.setVerticalAlignment(JLabel.NORTH);
        welcome.setHorizontalAlignment(JLabel.CENTER);

        firstName = new javax.swing.JTextField();
        firstName.setVisible(false);
        firstName.setMaximumSize(new Dimension(100, 30));
        firstName.setMinimumSize(new Dimension(50, 15));
        firstName.setPreferredSize(new Dimension(70, 20));
        firstName.setFont(new Font("Comic sans", Font.ITALIC, 20));
        firstName.setForeground(midnightBlue);
        firstName.setBackground(champagne);

        secondName = new javax.swing.JTextField();
        secondName.setVisible(false);
        secondName.setMaximumSize(new Dimension(100, 30));
        secondName.setMinimumSize(new Dimension(50, 15));
        secondName.setPreferredSize(new Dimension(70, 20));
        secondName.setFont(new Font("Comic sans", Font.ITALIC, 20));
        secondName.setForeground(midnightBlue);
        secondName.setBackground(champagne);

        mode = new javax.swing.JLabel("Choose your mode:");
        mode.setFont(new Font("Comic Sans", Font.ITALIC, 20));
        mode.setForeground(midnightBlue);

        startGame = new javax.swing.JButton("Start Game");
        startGame.setBackground(champagne);
        startGame.setPreferredSize(new Dimension(20,20));
        startGame.setFont(new Font("Comic Sans", Font.BOLD, 15));
        startGame.setForeground(midnightBlue);
        startGame.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EventQueue.invokeLater(new Runnable() {
                    public void run() {
                        try{
                            if (singleMode.isSelected())
                                Main.startGame(firstName.getText(), secondName.getText(), Integer.parseInt(rounds.getText()), "single");
                            else
                                Main.startGame(firstName.getText(), secondName.getText(), Integer.parseInt(rounds.getText()), "dual");
                            Point locationInput = getLocation();
                            morskiShach = new TicTacToe();
                            morskiShach.setLocation(locationInput.x + getWidth() + 100, locationInput.y);
                            morskiShach.setVisible(true);
                            if (!result.isVisible() && !resultLabel.isVisible()) {
                                result.setVisible(true);
                                result.setText("0 : 0");
                                resultLabel.setVisible(true);
                            }
                            singleMode.setEnabled(false);
                            dualMode.setEnabled(false);
                            firstName.setEditable(false);
                            secondName.setEditable(false);
                            rounds.setEditable(false);
                        }catch(Exception b){
                            JOptionPane.showMessageDialog(null, "Please fill in all of the requirements.");
                        }
                    }
                });

            }
        });

        restart = new javax.swing.JButton("Restart Game");
        restart.setForeground(midnightBlue);
        restart.setBackground(champagne);
        restart.setPreferredSize(new Dimension(20, 20));
        restart.setFont(new Font("Comic Sans", Font.BOLD, 15));
        restart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(null, "Do you want to change the requirements?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if(choice == JOptionPane.YES_OPTION){
                    restartGame();
                    terminateMorskiShach();
                }
                else{
                    Main.mode.clearInt();
                    Main.mode.setRounds(Main.mode.getCompleteRounds());
                    TicTacToe.resetBoard();
                    if(!result.getText().equals("0 : 0")) result.setText("0 : 0");
                    Main.first.setPoints(0);
                    Main.second.setPoints(0);
                    Main.first.setTurn("first");
                    Main.second.setTurn("second");
                }
            }
        });

        result = new javax.swing.JLabel();
        result.setFont(new Font("Comic Sans", Font.PLAIN, 25));
        result.setForeground(midnightBlue);
        result.setVisible(false);

        resultLabel = new javax.swing.JLabel("Result");
        resultLabel.setForeground(midnightBlue);
        resultLabel.setFont(new Font("Comic sans", Font.ITALIC|Font.BOLD, 25));
        resultLabel.setVisible(false);

        rounds = new javax.swing.JTextField();
        rounds.setBackground(champagne);
        rounds.setForeground(midnightBlue);
        rounds.setFont(new Font("Comic sans", Font.ITALIC, 20));
        rounds.setColumns(3);
        rounds.setMaximumSize(new Dimension(20, 30));
        rounds.setMinimumSize(new Dimension(10, 15));
        rounds.setPreferredSize(new Dimension(15, 20));

        chooseRounds = new javax.swing.JLabel("Choose count of rounds:");
        chooseRounds.setFont(new Font("Comic Sans", Font.ITALIC, 20));
        chooseRounds.setForeground(midnightBlue);

        GroupLayout inp = new GroupLayout(input);
        input.setLayout(inp);
        inp.setHorizontalGroup(
                inp.createParallelGroup()
                        .addGroup(inp.createSequentialGroup()
                                .addGap(0, 10, Short.MAX_VALUE)
                                .addComponent(welcome)
                                .addGap(0,10, Short.MAX_VALUE)
                        )
                        .addGroup(inp.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addGroup(inp.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(mode)
                                        .addComponent(singleMode)
                                        .addComponent(dualMode)
                                )
                                .addGap(20, 100, 100)
                                .addGroup(inp.createSequentialGroup()
                                        .addComponent(firstName)
                                        .addGap(0, 10, 10)
                                        .addComponent(vs)
                                        .addGap(0,10, 10)
                                        .addComponent(secondName)
                                )
                        )
                        .addGroup(inp.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(chooseRounds)
                                .addGap(20, 140, 140)
                                .addComponent(resultLabel)
                        )
                        .addGroup(inp.createSequentialGroup()
                                .addGap(0,100, 100)
                                .addComponent(rounds)
                                .addGap(20, 266, 266)
                                .addComponent(result)
                        )
                        .addGroup(inp.createSequentialGroup()
                                .addGap(0, 100, Short.MAX_VALUE)
                                .addComponent(startGame)
                                .addGap(50,50, 50)
                                .addComponent(restart)
                                .addGap(0, 100, Short.MAX_VALUE)
                        )
        );
        inp.setVerticalGroup(
                inp.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(inp.createParallelGroup()
                                .addComponent(welcome)
                        )
                        .addGap(60, 60, 60)
                        .addGroup(inp.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(mode)
                                .addComponent(firstName)
                                .addComponent(vs)
                                .addComponent(secondName)
                        )
                        .addGap(10, 10, 10)
                        .addGroup(inp.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(singleMode)
                        )
                        .addGap(5, 5, 5)
                        .addGroup(inp.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(dualMode)
                        )
                        .addGap(10, 10, 10)
                        .addGroup(inp.createParallelGroup()
                                .addComponent(chooseRounds)
                                .addComponent(resultLabel)
                        )
                        .addGap(5, 5, 5)
                        .addGroup(inp.createParallelGroup()
                                .addComponent(rounds)
                                .addComponent(result)
                        )
                        .addGap(0, 150, Short.MAX_VALUE)
                        .addGroup(inp.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(startGame)
                                .addGap(50, 50, 50)
                                .addComponent(restart)
                        )
                        .addGap(0, 10, Short.MAX_VALUE)
        );
        setContentPane(input);
        pack();
    }

    public int getRounds(){
        return Integer.parseInt(rounds.getText());
    }

    public static void changeResult(int points1, int points2){
        result.setText(String.format("%d : %d", points1, points2));
    }

    public static void restartGame(){
        singleMode.setEnabled(true);
        dualMode.setEnabled(true);
        rounds.setEditable(true);
        firstName.setVisible(false);
        secondName.setVisible(false);
        vs.setVisible(false);
        if(!result.getText().equals("0 : 0")) result.setText("0 : 0");
        firstName.setEditable(true);
        secondName.setEditable(true);
        firstName.setText("");
        secondName.setText("");
        buttonsMode.clearSelection();
        rounds.setText("");
        resultLabel.setVisible(false);
        result.setVisible(false);
        Main.second.setCorner(false);
        Main.second.setCorner(false);
    }

    public static void terminateMorskiShach(){
        morskiShach.dispose();
    }
}
