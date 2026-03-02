package Game;
/**Η κλάση Table υλοποιεί την έννοια του ταμπλού του παιχνιδιού μνήμης.Πιο συγκεκριμένα έχει ως ιδιότητες ,
 ένα πίνακα διαστάσεων (rows x columns) όπου συγκεντρώνει όλες τις κάρτες του παιχνιδιού.Επίσης εχεί απαραίτητα στοιχεία του πίνακα : σειρες(rows)
 στήλες(columns), ο αριθμός των καρτών (numcards), και τα αντίγραφα των καρτών(copies).Τέλος έχει μια μεταβλητη που μετράει τις προσπάθειες του παίκτη(numsteps)
 @author Αλέξανδρος Κομνηνός
 @author Τάσος Τσάμογλου
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Table {
    private Card[][] table;
    private int rows,columns;
    private int numcards,copies;
    private String typeofGame;
    private int[][] choosedcards;
    private int cardsRemaining;
    private int numsteps=0;

    /** ο Κοντράκτορας αρχικοποιεί τις βασικές ιδιότητες του πίνακα αναλογα με την παραμετρο {@code 0}
     @param typeOfGame ανάλογα με την τιμή του αρχικοποιεί και το ταμπλο ανάλογα*/
    Table(int typeOfGame){
        this.typeofGame=typeOfGame+"";
        switch(this.typeofGame){
            case "1":
                rows=4;
                columns=6;
                numcards=rows*columns/2;
                copies=2;
                break;

            case "2":
                rows=6;
                columns=8;
                numcards=rows*columns/2;
                copies=2;
                break;
            case "3":
                rows=6;
                columns=6;
                numcards=rows*columns/3;
                copies=3;
                break;
        }
        numsteps=0;
        choosedcards=new int[copies][2];
        table = new Card[rows][columns];
        cardsRemaining=numcards;
        setTable();


    }
    /** Αρχικοποίει τυχαία το ταμπλό*/
    private void setTable(){
        ArrayList<Card> allCards = new ArrayList<>();
        int i,random;
        Random randomnumber= new Random();
        String tmpl;

        switch (typeofGame) {
            case "1":
            case "2":
                for (i = 0; i < numcards; i++) {
                    tmpl=""+i ;
                    allCards.add(new Card(tmpl));
                    allCards.add(new Card(tmpl));
                }
                break;
            case "3":
                for (i = 0; i < numcards; i++) {
                    tmpl="" +i;
                    allCards.add(new Card(tmpl));
                    allCards.add(new Card(tmpl));
                    allCards.add(new Card(tmpl));
                }
                break;
                }



        Collections.shuffle(allCards);
        for(i =0; i<rows ; i++)
        for (int j=0; j <columns; j++){
            table[i][j]=allCards.get(0);
            allCards.remove(0);

        }

    }

    /** Επιστρέφει την Κάρτα στο σημείο i,j του ταμπλού
        @param row η γράμμη της κάρτας
        @param column η στήλη της κάρτας
        @return  Επιστρέφει μια μετάβλητη τύπου Card  με το στοιχείο στην θέση i,j του ταμπλού*/
    Card getCard(int row, int column) { return table[row][column]; }
    /**Ελέχγει αν το παιχνίδι πρέπει να τελειώσει
        @return επιστρέγη μια μεταβλητή τύπου boolean true αν το παιχνίδι έχει τελειώσει αλλιως false*/
    boolean wins(){
        return cardsRemaining == 0;
        highscore();
    }


    /**Ελέγχει και επιλέγει μια κάρτα απο το ταμπλό me συντεταγμένες ({@code 0},{@code 1}(row,column)
        @param  row η γράμμη της κάρτας
        @param column η στήλη της κάρτας
        @return επιστρέφει μια μεταβλητή τύπου boolean true αν μπορεί να επιλεγεί η κάρτα αλλιώς false
     */
    boolean chooseCard(int row ,int column,int nCards){
        if(table[row][column].getStatus()){
            return false;
        }

        choosedcards[nCards][0]=row;
        choosedcards[nCards][1]=column;
        table[row][column].setStatus(true);
        numsteps++;
        return true;

    }
    /** Ελέγχει αν οι τρέχον διαλεγμένες κάρτες είναι ίσες
      @return επιστρέφει μια μεταβλητή τύπου boolean , true αν ειναι ισες αλλιως false*/
    boolean areEqual(){
        boolean t1,t2;
        t1=table[choosedcards[0][0]][choosedcards[0][1]].getCardName().equals(table[choosedcards[1][0]][choosedcards[1][1]].getCardName());
        t2= copies==3 ? table[choosedcards[2][0]][choosedcards[2][1]].getCardName().equals(table[choosedcards[1][0]][choosedcards[1][1]].getCardName()) : true;
        numcards ++;
        if(t1&&t2){
            cardsRemaining--;
            for(int i=0; i<copies;i++){
                table[choosedcards[i][0]][choosedcards[i][1]].setCard(true);
            }
            return true;
        }
        else{
            for(int i=0; i<copies;i++){
                table[choosedcards[i][0]][choosedcards[i][1]].setStatus(false);
            }
            return false;
        }

    }
    /**  @return επιστέφει τις σειρές του ταμπλού , τύπου int*/
    int getRows(){return rows; }
    /**  @return επιστέφει τις στήλες του ταμπλού , τύπου int*/
    int getColumns(){return columns;}
    /**  @return επιστέφει την πολλαπλότητα των φυγούρων , τύπου int*/
    int getCopies(){return copies;}
    /**  @return επιστέφει τις προσπάθειες του χρήστη , τύπου int*/
    int getNumsteps(){return numsteps;}

    public int getNumberofcards() {
        return numcards*copies;
    }
    int[][] getChoosedCards(){return choosedcards;}

}
