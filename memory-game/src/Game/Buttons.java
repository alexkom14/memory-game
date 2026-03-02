package Game;

import javax.swing.*;


public class Buttons extends JButton {
    ImageIcon front, back, finded;
    int i,j;

    public Buttons(String front, String back, String finded,int row,int column) {
        this.front = new ImageIcon(front);
        this.back = new ImageIcon(back);
        this.finded = new ImageIcon(finded);
        setIcon(this.front);
        setActionCommand(row+""+column);
        i=row;
        j=column;


    }



    public void setFront() {
        setIcon(front);
    }
    public void setBack() {
        setIcon(back);
    }
    public void setFinded(){
        setIcon(finded);
    }
    int getRow() {
        return i;
    }

    int getColumn() {
        return j;
    }
}
