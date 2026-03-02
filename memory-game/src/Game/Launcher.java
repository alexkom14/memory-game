package Game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.concurrent.Flow;


public class Launcher extends JFrame  {
    private JFrame  frame1;
    private String l,q,fileloc;
    private boolean flag=true;
    private int mode, numplayers;
    private JPanel panel,settings,panel1,panel2,panel3,panel4,panel5;
    private JTextField[] text= new JTextField[4];
    private JButton button1,button2,button3, button4, start,buttonhs,buttonhc,gomenu;
    private JRadioButton[] button=new JRadioButton[16];
    private JRadioButton player1, player2, player3, player4;
    private ButtonGroup[] difficultygroup=new ButtonGroup[3];

    public Launcher(){
        super("Memory Game");
        makeFrame();
    }
    private void makeFrame(){
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1930,1090);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BoxLayout(getContentPane(),BoxLayout.PAGE_AXIS));

        text[0]=new JTextField("Player1");

        button1=new JButton("New Game");
        button1.setAlignmentY(Component.BOTTOM_ALIGNMENT);
        button1.setAlignmentX(Component.CENTER_ALIGNMENT);
        button1.setPreferredSize(new Dimension(200, 50));
        button1.setMaximumSize(new Dimension(200,50));
        button1.setActionCommand("New Game");
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                panel=new JPanel();
                panel.setLayout(new GridLayout(3,6));

                ButtonGroup playergroup=new ButtonGroup();
                player1= new JRadioButton("1");
                player2= new JRadioButton("2");
                player3= new JRadioButton("3");
                player4= new JRadioButton("4");
                playergroup.add(player1);
                playergroup.add(player2);
                playergroup.add(player3);
                playergroup.add(player4);
                panel.add(new JLabel("Choose Players:"));
                panel.add(player1);
                panel.add(text[0]);
                panel.add(player2);
                panel.add(player3);
                panel.add(player4);



                ButtonGroup modegroup=new ButtonGroup();
                JRadioButton mode1=new JRadioButton("4X6");
                JRadioButton mode2=new JRadioButton("6x8");
                JRadioButton mode3=new JRadioButton("Triple");
                JRadioButton duel=new JRadioButton("Duel");
                modegroup.add(mode1);
                modegroup.add(mode2);
                modegroup.add(mode3);
                modegroup.add(duel);
                panel.add(new JLabel("Choose Mode:"));
                panel.add(mode1);
                panel.add(mode2);
                panel.add(mode3);
                panel.add(duel);
                duel.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        player1.getModel().setEnabled(false);
                        player3.getModel().setEnabled(false);
                        player4.getModel().setEnabled(false);
                        player2.setSelected(true);
                        mode=4;
                    }
                });

                Reverse oof= new Reverse();
                mode1.addActionListener(oof);
                mode2.addActionListener(oof);
                mode3.addActionListener(oof);

                if (mode1.isSelected()){mode=1;}
                else if(mode2.isSelected()){ mode=2; }
                else if(mode3.isSelected()){ mode=3; }

                JDialog dialog = new JDialog(frame1,"Settings",true);
                dialog.setPreferredSize(new Dimension(700,150));
                dialog.setResizable(false);
                dialog.validate();
                dialog.setLocationRelativeTo(null);
                JLabel message=new JLabel("");
                JLabel lab1=new JLabel("");
                for(int i=0; i<4;i++) {
                    panel.add(new JLabel(""));
                }
                JButton confirm=new JButton("Confirm");
                panel.add(confirm);
                panel.add(message);
                panel.add(lab1);
                confirm.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (playergroup.getSelection()==null || modegroup.getSelection()==null || text[0].getText().isEmpty())
                        {
                            message.setText("You need to choose");
                            lab1.setText("first.");
                        }
                        else if(player1.isSelected())
                        {
                            numplayers=1;
                            dialog.dispose();
                            dispose();
                        }
                        else
                        {
                            message.setText("");
                            lab1.setText("");
                            dialog.remove(panel);
                            dialog.validate();
                            dialog.repaint();
                            settings=new JPanel();
                            if(player2.isSelected()){
                                numplayers=2;
                                settings.setLayout(new GridLayout(2, 5));
                                fill(1);
                            }
                            else if(player3.isSelected()){
                                numplayers=3;
                                settings.setLayout(new GridLayout(3,5));
                                fill(2);
                            }
                            else if(player4.isSelected()){
                                numplayers=4;
                                settings.setLayout(new GridLayout(4,5));
                                fill(3);
                            }
                            start=new JButton("Start");
                            start.addActionListener(new ActionListener() {
                                @Override
                                public void actionPerformed(ActionEvent e) {
                                    flag=true;
                                    for(int i=0;i<numplayers-1;i++) {
                                        if (difficultygroup[i].getSelection()==null) {
                                            message.setText("You need to choose");
                                            lab1.setText("first.");
                                            flag=false;
                                            break;
                                        }
                                        else if (text[i+1].getText().isEmpty()){
                                            message.setText("Fill Player Names.");
                                            flag=false;
                                            break;
                                        }
                                        for (int k = i + 1; k < numplayers; k++){
                                            if (text[i].getText().equals(text[k].getText())) {
                                                lab1.setText("");
                                                message.setText("Same usernames");
                                                flag = false;
                                            }
                                        }
                                    }
                                    if(flag) {
                                        new Gui(mode,numplayers,text[]);
                                        dialog.dispose();
                                        dispose();
                                    }
                                }
                            });
                            dialog.setSize(600,150);
                            dialog.validate();
                            settings.add(new JLabel(""));
                            settings.add(new JLabel(""));
                            settings.add(start);
                            settings.add(message);
                            settings.add(lab1);
                            dialog.add(settings);
                            dialog.setVisible(true);
                        }
                    }
                    private void fill(int j) {
                        for (int i = 0; i <= (j*4)-1; i+=4) {
                            text[(i/4)+1]=new JTextField("Player"+((i/4)+2));
                            settings.add(text[(i/4)+1]);
                                difficultygroup[i/4] =new ButtonGroup();
                                button[i]=new JRadioButton("human");
                                button[i+1] = new JRadioButton("bot-easy");
                                button[i+2]= new JRadioButton("bot-medium");
                                button[i+3] = new JRadioButton("bot-hard");
                                difficultygroup[i/4].add(button[i]);
                                difficultygroup[i/4].add(button[i+1]);
                                difficultygroup[i/4].add(button[i+2]);
                                difficultygroup[i/4].add(button[i+3]);

                                settings.add(button[i]);
                                settings.add(button[i+1]);
                                settings.add(button[i+2]);
                                settings.add(button[i+3]);
                        }
                    }
                });
                dialog.add(panel);
                dialog.pack();
                dialog.setVisible(true);
            }
        });

        button2=new JButton("HighScore");
        button2.setAlignmentY(Component.BOTTOM_ALIGNMENT);
        button2.setAlignmentX(Component.CENTER_ALIGNMENT);
        button2.setMinimumSize(new Dimension(50, 25));
        button2.setPreferredSize(new Dimension(200, 50));
        button2.setMaximumSize(new Dimension(200, 50));
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                remove(button1);
                remove(button2);
                remove(button3);
                remove(button4);
                validate();
                repaint();

                panel2=new JPanel();
                buttonhs=new JButton("Solo Highscores");
                buttonhc=new JButton("Competitive Highscores");
                add(panel2);
                panel2.setLayout(new FlowLayout());
                panel2.add(buttonhs);
                panel2.add(buttonhc);
                setVisible(true);
                Highscore hs= new Highscore();
                buttonhs.addActionListener(hs);
                buttonhc.addActionListener(hs);
            }
        });

        button3=new JButton("Rules");
        button3.setAlignmentY(Component.BOTTOM_ALIGNMENT);
        button3.setAlignmentX(Component.CENTER_ALIGNMENT);
        button3.setMinimumSize(new Dimension(50, 25));
        button3.setPreferredSize(new Dimension(200, 50));
        button3.setMaximumSize(new Dimension(200, 50));

        button4=new JButton("Exit");
        button4.setAlignmentY(Component.BOTTOM_ALIGNMENT);
        button4.setAlignmentX(Component.CENTER_ALIGNMENT);
        button4.setMinimumSize(new Dimension(50, 25));
        button4.setPreferredSize(new Dimension(200, 50));
        button4.setMaximumSize(new Dimension(200, 50));
        button4.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(button1);
        add(button2);
        add(button3);
        add(button4);
        pack();
        setVisible(true);
    }
    private class Reverse implements ActionListener {
        public void actionPerformed(ActionEvent e)
        {
            player1.setEnabled(true);
            player3.setEnabled(true);
            player4.setEnabled(true);
        }
    }
    private class Highscore implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            remove(panel2);
            validate();
            repaint();
            panel1 = new JPanel();
            panel3 = new JPanel();
            panel4 = new JPanel();
            panel5 = new JPanel();

            panel1.add(new JLabel("Highscores for 4x6"));
            panel1.add(new JLabel(""));
            if (e.getSource() == buttonhs)
                line(null, panel1, "solo1.txt");
            else if (e.getSource() == buttonhc)
                line(null, panel1, "comp1.txt");

            panel3.add(new JLabel("Highscores for 6x8"));
            panel3.add(new JLabel(""));
            if (e.getSource() == buttonhs)
                line(null, panel3, "solo2.txt");
            else if (e.getSource() == buttonhc)
                line(null, panel3, "comp2.txt");

            panel4.add(new JLabel("Highscores for Triple"));
            panel4.add(new JLabel(""));
            if (e.getSource() == buttonhs)
                line(null, panel4, "solo3.txt");
            else if (e.getSource() == buttonhc)
                line(null, panel4, "comp3.txt");

            if (e.getSource() == buttonhc) {
                panel5.add(new JLabel("Highscores for Duel"));
                panel5.add(new JLabel(""));
                line(null, panel5, "comp4.txt");
            }

            if (e.getSource() == buttonhs)
                setLayout(new GridLayout(1, 3));
            else if (e.getSource() == buttonhc)
                setLayout(new GridLayout(1, 4));

            add(panel1);
            add(panel3);
            add(panel4);
            if (e.getSource() == buttonhc) add(panel5);
            setVisible(true);
        }

        private void line(BufferedReader file, JPanel fpanel, String filename) {

            gomenu = new JButton("Go To Menu");
            try {
                file = new BufferedReader(new FileReader(filename));
            } catch (FileNotFoundException e1) {
                e1.printStackTrace();
            }

            try {
                q = file.readLine();
            } catch (IOException e1) {
                e1.printStackTrace();
            }

            fpanel.setLayout(new GridLayout(8, 2));
            fpanel.add(new JLabel("Player"));
            fpanel.add(new JLabel("Score"));

            while ((l = q) != null) {
                String[] title = l.split(";");
                fpanel.add(new JLabel(title[0]));
                fpanel.add(new JLabel(title[1]));

                try {
                    q = file.readLine();
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
            if (fpanel == panel4 && filename == "solotriple.txt") {
                fpanel.add(new JLabel(""));
                fpanel.add(gomenu);
            } else if (fpanel == panel5) {
                fpanel.add(new JLabel(""));
                fpanel.add(gomenu);
            }
            gomenu.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    remove(panel1);
                    remove(panel3);
                    remove(panel4);
                    remove(panel5);
                    validate();
                    repaint();
                    makeFrame();
                }
            });
        }
    }
}
