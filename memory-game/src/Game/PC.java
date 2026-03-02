package Game;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;

public class PC {
    ArrayList<Integer> pool;
    ArrayList<Integer> knownCards1;
    String difficulty;
    int numcards;
    int  columns;
    int gamemode;

    public PC(String level,int numberof,int cols,int type){
        difficulty=level;
        numcards=numberof;
        columns=cols;
        gamemode=type;

    }
    pool = new ArrayList<>();         //καρτες προς επιλογη για υπολογιστη
        for (int i = 0; i < numcards; i++) {
        pool.add(i);
    }
    private int randomizer(){
        Random rand = new Random();
        int randomElement = pool.get(rand.nextInt(pool.size()));
        return randomElement;
    }
    //ενδεχεται μεταφορα συναρτησης σε αλλη κλαση
    private int pcChoose() {
        int randomElement=randomizer();
        int index = pool.indexOf(randomElement);
        if (difficulty==hard){
            knownCards1.add(randomElement);
            pool.remove(index)
        }
        else if (difficulty==medium){
            Random decider=new Random ;
            int randomElement2=decider.nextInt(2);
            if (randomElement==0){
                knownCards1.add(randomElement);
            }
        }
        int pcrow = randomElement / columns;
        int pccolumn = randomElement % columns;
        chooseCard(pcrow, pccolumn, numcards);


        return randomElement;
    }

    private void pcLogic() {
        //σε περιπτωση που γνωριζουμε οτι εχουμε δυο
        for (int i=0;i<knownCards1.size();i++){
            for(int j=i+1;j<=knownCards1.size();j++){
                if (knownCards(i)==knownCards(j))   //πρεπει να μπει συνθηκη που να συγκρινει περιεχομενο(gametable[i/columns][i%columns].getCardName)
                {
                    if(gamemode==3){
                        for (int k=j+1;k<=knownCards1.size();k++){
                            if (knownCards(k)==knownCards(j)) {
                                chooseCard(k/columns,i%columns,numcards);
                            }
                        }
                    }
                    chooseCard(i/columns,i%columns,numcards);
                    chooseCard(j/columns,j%columns,numcards);
                    return;
                }
            }
        }
        int first=pcChoose();
        for (int i = 0; i <knownCards1.size() ; i++)
            if(first == knownCards1(i)){
                chooseCard(i/columns,i%columns,numcards);
            }
            else{
                pcChoose();
            }
    }
}
