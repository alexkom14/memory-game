package Game;

import java.io.*;
import java.util.ArrayList;

public class Logic {
        private int typeofGame,units,lwiay,k,j;
        private int typeofTable;
        private int currentplayer;
        private int currentTable;
        private int numberofTables;
        private ArrayList<Integer> B;
        private ArrayList<String> U;
        private ArrayList<Table> tables;
        private ArrayList<Player> players;
        private int numberofPlayers;
        private int cardstoChooseReaming;
        private int choosedcards;
        private String nickname,l,fileloc,meme;

       public Logic(int typeofGame,int typeofTables,int numberofPlayers,String[] players){
           tables = new ArrayList<>();
           this.players = new ArrayList<>();
           tables.add(new Table(typeofGame));
           if (typeofTables==2){
               tables.add(new Table(typeofGame));
                numberofTables=2;
           }
           this.numberofPlayers=numberofPlayers;
            cardstoChooseReaming=tables.get(0).getCopies();
            choosedcards=0;
            addPlayer(players);
       }

       int getNumberofTables(){return numberofTables;}
       public boolean addPlayer(String[] names){
           int num=0;

           for(String name:names){
               players.add(new Player(name,num));
               num++;
           }
           return num==numberofPlayers;

       }

       boolean openCards(int row, int column) {
           if(!tables.get(0).chooseCard(row,column,choosedcards))
                return false;
           cardstoChooseReaming--;
           choosedcards++;
           return true;

       }

       String getCurrentplayer(){
          return players.get(currentplayer).getPlayername();

       }
       boolean areEqual(){
           boolean equal=tables.get(0).areEqual();
           if(!equal) {
              currentplayer=(currentplayer+1)%numberofPlayers;


           }
           else {
               players.get(currentplayer).playerHasScored();
           }
           cardstoChooseReaming=tables.get(currentTable).getCopies();
           choosedcards=0;
           return   equal;

       }
       int getCardstoChooseReaming(){return cardstoChooseReaming;}
       int getNumberofCards(){return tables.get(0).getNumberofcards();}
       String getPlayertoString(int turn){
           return players.get(turn).toString();
       }
       int getRows(){
           return tables.get(currentTable).getRows();
       }
       int getCollumns(){
         return tables.get(currentTable).getColumns();
        }
       int[][] getChoosedcards(){return  tables.get(currentTable).getChoosedCards();}
       int  getPlayerTurn(){return players.get(currentplayer).getTurn(); }
       int getScoreofCurrentPlayer() {return  players.get(currentplayer).getScore();}
       boolean gameEnd() throws IOException {
           for(Table table:tables){
               if (table.wins()) {
                   highscore(typeofGame,numberofPlayers);
                   return true;
               }
           }
            return false;
       }
       private void highscore(int typeofGame,int numberofPlayers) throws IOException {
           nickname=getCurrentplayer();
           FileReader reader;
           //καθορισμος ονοματος φακελου
           if(numberofPlayers==1) {
               units=tables.get(0).getNumsteps();
               fileloc="solo"+typeofGame+".txt";
           }
           else{
               units=1;
               fileloc="comp"+typeofGame+".txt";
           }
           File f = new File(fileloc);
           if(!f.exists()){
               f.createNewFile();
               reader=new FileReader(f);
           }
           else {
               reader=new FileReader(fileloc);
           }
           B=new ArrayList<>();
           U=new ArrayList<>();
           BufferedReader rfile= new BufferedReader(reader);
           //μεταφορα δεδομενων σε arraylist για καλυτερη διαχειριση
           while ((l=rfile.readLine())!=null){
               String[] title=l.split(";");
               U.add(title[0]);
               B.add(Integer.parseInt(title[1]));
               j++;
           }
           //καθορισμος αποθηκευσης
           for(int i=0;i<U.size();i++){
               if (nickname==U.get(i)&& numberofPlayers!=1){
                   lwiay=B.get(i)+1;
                   B.set(i,lwiay);
               }
               else{
                   U.add(nickname);
                   B.add(units);
               }
           }
           if(U.size()==0){
               U.add(nickname);
               B.add(units);
           }
           //ταξινομηση των σκορ
           for(int i=1;i<=j;i++){
               System.out.print(i);
               for( k=j-1;k>=i;k--){
                   if(condition(numberofPlayers,k))
                   {
                       lwiay=B.get(i);
                       B.set(i,B.get(i-1));
                       B.set(i-1,lwiay);
                       meme=U.get(i);
                       U.set(i,U.get(i-1));
                       U.set(i-1,meme);
                   }
               }
           }
           FileWriter writer= new FileWriter(fileloc);
           BufferedWriter bw=new BufferedWriter(writer);
           for(int j=0;j<B.size();j++){                            //maybe needs tweaking
               if(U.get(j)!=null){
                   bw.write(U.get(j)+";");
                   bw.write(B.get(j)+";");
                   bw.newLine();
               }
           }
           bw.close();
       }
       //αν ειναι σολο θελουμε αυξουσα ταξινομηση ενω αν οχι θελουμε φθινουσα
       private boolean condition(int numpl,int k){
           if (numpl==1)
               return (B.get(k)<B.get(k-1));
           else
               return (B.get(k)>B.get(k-1));
       }

}



