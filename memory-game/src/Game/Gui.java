
package Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;

public class Gui extends JFrame {
    ArrayList<PlayerLabel> players;
    Buttons[] cards;
    JFrame frame1;
    JPanel panel;
    JPanel topPanel;
    JPanel centerPanel;
    JLabel score;
    Logic logic;
    Boolean inDelay = false;
    HashMap<String, Buttons> tofindCards;
    Color[] color = {Color.GREEN, Color.BLUE, Color.orange, Color.MAGENTA};


    public Gui(int typeofGame, int typeofTable, int numberofPlayers, String[] players) {
        super("Memory Game");
        logic = new Logic(typeofGame, typeofTable, numberofPlayers, players);
        makeframe();
        addplayers(numberofPlayers);
        pack();
        setVisible(true);

    }

    void makeframe() {
        panel = new JPanel();
        topPanel = new JPanel();
        centerPanel = new JPanel();
        score = new JLabel();
        panel.setLayout(new BorderLayout());
        topPanel.setLayout(new FlowLayout());
        centerPanel.setLayout(new GridLayout(logic.getRows(), logic.getCollumns()));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        int x = (d.width - getWidth()) / 2;
        int y = (d.height - getHeight()) / 2;
        setLocation(x, y);
        addCards();
        for (JButton button : cards) {
            centerPanel.add(button);
        }

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        add(panel);
    }


    //void addTable

    void addplayers(int num) {
        this.players = new ArrayList<>();
        topPanel.add(score);
        score.setText("score : 0");
        for (int i = 0; i < num; i++) {
            this.players.add(new PlayerLabel(logic.getPlayertoString(i)));
            this.players.get(i).setForeground(color[i]);

        }

        for (JLabel player : this.players) {
            topPanel.add(player);
        }


    }

    void addCards() {
        cards = new Buttons[logic.getNumberofCards()];
        tofindCards = new HashMap<>();
        for (int i = 0; i < logic.getNumberofCards(); i++) {

            cards[i] = new Buttons("/home/tsamos/javaProjects/memory-game-3097-3138/res/37910968.png", "/home/tsamos/javaProjects/memory-game-3097-3138/res/home-icon-silhouette.png", "/home/tsamos/javaProjects/memory-game-3097-3138/res/002-work.png", i / logic.getCollumns(), i % logic.getCollumns());
            tofindCards.put(cards[i].getActionCommand(), cards[i]);
            cards[i].addActionListener(e -> {
                if (!inDelay) chooseCard(e);
            });
        }
    }

    void indelay() {
        Timer timer = new Timer(2000, ev -> {

            int ij[][] = logic.getChoosedcards();
            if (logic.areEqual()) {

                for (int[] elems : ij) {

                    tofindCards.get(elems[0] + "" + elems[1]).setFinded();

                }

            } else {
                for (int[] elems : ij) {
                    tofindCards.get(elems[0] + "" + elems[1]).setFront();


                }
            }
            update();
            inDelay = false;
        });
        timer.setRepeats(false);
        timer.start();


    }

    void chooseCard(ActionEvent e) {

        if (!inDelay) {
            int i = tofindCards.get(e.getActionCommand()).getRow();
            int j = tofindCards.get(e.getActionCommand()).getColumn();

            if (logic.openCards(i, j)) {
                tofindCards.get(e.getActionCommand()).setBack();

            }

            if (logic.getCardstoChooseReaming() == 0) {
                indelay();

            }
        }
        if(logic.gameEnd())
        {
            JDialog dialog=new JDialog(frame1,"Game Over",true);
            dialog.setResizable(false);
            dialog.validate();
            dialog.setLocationRelativeTo(null);
            JPanel dialpanel=new JPanel();
            dialpanel.setLayout(new FlowLayout());
            dialpanel.add(new JLabel("Player:"+getwinner+"won the game!"));
            JButton replay=new JButton("Rematch");
            JButton returnmenu=new JButton("Return to Menu.");
            replay.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Gui();
                }
            });
            returnmenu.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Launcher launchagain=new Launcher();
                }
            });
            dialpanel.add(replay);
            dialpanel.add(returnmenu);

            dialog.add(dialpanel);
            dialog.pack();
            dialog.setVisible(true);
        }

    }

    void update(){
        score.setText(logic.getPlayertoString(logic.getPlayerTurn()));
        players.get(logic.getPlayerTurn()).setText(logic.getPlayertoString(logic.getPlayerTurn()));

    }


    public static void main(String Args[]){
        String[] names= {"tasos","giorgos","mitsos","nick"};
        Gui gui =new Gui(2,1,4,names);
    }


}