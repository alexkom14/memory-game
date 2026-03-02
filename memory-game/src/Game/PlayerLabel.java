package Game;

import javax.swing.*;

public class PlayerLabel extends JLabel{
    private int  whenPLay;
    private String playerToString;
    public PlayerLabel(String Name){
        super(Name);
        playerToString=Name;
    }

}
