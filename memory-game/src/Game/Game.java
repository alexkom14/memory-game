
package Game;

import java.util.Scanner;
/**Η κλάση Game υλοποιεί τη διεπαφή του χρήστη με το πρόγραμμα μέσω εντολών print στο τερματικό καθώς περιέχει και τους
αναγκαίους ελέγχους σε περίπτωση σφάλματος στην είσοδο δεδομένων. Γίνεται επίσης και η σύνδεση της main με την λογικη του
υπόλοιπου προγράμματος.  
@author Αλέξανδρος Κομνηνός
@author Τάσος Τσάμογλου
*/
public class Game {
    
    private Table gameTable;
    private Scanner read= new Scanner(System.in);
    private int type, lineNumber;
    boolean flag=true;
    private Scanner keyboard = new Scanner(System.in);

    /** Η συνάρτηση StartGame εκκινεί το παιχνίδι αφού καλείται απο τη main. Στη συνέχεια παρουσίαζει τις επιλογές του
    παιχνιδιού στον χρήστη και αφού δέχεται την είσοδο απο τον χρήστη, κάνοντας τους απαραίτητους ελέγχους
    καλει τον constructor της table για να δομηθεί ο πίνακας αναλόγως. Μετά, καλεί τη συνάρτηση initialScreen() για να 
    δείξει στο χρήστη το περιεχόμενο των καρτών. Τέλος σε μια δομή επανάληψης while καλειται η συναρτηση openCards() 
    για την επιλογή των καρτών από τον χρήστη μέχρι να τελειώσουν οι κάρτες εμφανίζοντας του το κατάλληλο μήνυμα.
*/
    public void StartGame() throws InterruptedException {
        System.out.print("Press 1 for 4x6 game mode\n" +
                "Press 2 for 6x8 game mode\n" +
                "Press 3 for 6x6 3-card game mode\n");
        do {
            if (type<1 || type>3)
                System.out.println("Please choose numbers from 1 to 3" );
            do {
                try{
                    String s = read.nextLine();
                    type = Integer.parseInt(s);
                    break;
                }
                catch (Exception e){
                    System.out.println("Your data type input is wrong. Please type an integer.");
                }
            }while(true);
        }while(type<1 || type>3);
        gameTable= new Table(type);
        initialScreen();
        flag=false;
        while(!gameTable.wins()){
        openCards();
        }
        System.out.println("Congratulations. You won the game!");
        System.out.println("You won the game with"+gameTable.getNumsteps()+" steps");
    }


    private void openCards() throws InterruptedException {
        int row=1, column=1, copies=gameTable.getCopies();


        System.out.print("Choose "+copies+" cards by row(<="+gameTable.getRows()+") and column(<="+gameTable.getColumns()+"):\n");
        show();
        for (int i = 0; i < copies; i++) {

            input(gameTable.getRows(), "Row");
            row=lineNumber;
            input(gameTable.getColumns(),"Column");
            column=lineNumber;

            while (!gameTable.chooseCard(row, column,i)) {
                System.out.print("You have choosed an already opened card. Try again.:\n");
                input(gameTable.getRows(),"Row");
                row=lineNumber;
                input(gameTable.getColumns(),"Column");
                column=lineNumber;
            }
            scrollDown();
            show();


        }
        if (gameTable.areEqual()) {
            System.out.println("You found a pair of cards. Congratulations!");
        }
            System.out.println("Press \"ENTER\" to continue...");
            Scanner scanner = new Scanner(System.in);
            scanner.nextLine();
        scrollDown();
    }


    private void input(int quantity, String kind){
        lineNumber=1;
        do {
            if (lineNumber>quantity-1 || lineNumber<=-1){
                System.out.print(kind+" value must be between [1," + quantity + "]. Try again.\n");
            }
            System.out.println(kind+": ");

            do {
                try
                {
                    String s = keyboard.nextLine();
                    lineNumber = Integer.parseInt(s);
                    break;
                }
                catch (Exception e)
                {
                    System.out.println("Your data type input is wrong. Please type an integer.");
                }
            }while (true);
            lineNumber--;

        }while (lineNumber>quantity-1 || lineNumber<=-1);
    }


    private void initialScreen() throws InterruptedException {
        System.out.println("The cards will be shown for 5 seconds. Try to remember as many as possible");
        Thread.sleep(2000);
        show();
        Thread.sleep(5000);
        scrollDown();
    }


    private void scrollDown(){
        for (int i=0; i<50;i++) {
            System.out.print("\n");
        }
    }


    private void show()throws InterruptedException {
        for (int i=0;i<gameTable.getRows(); i++) {
            if(i!=0)
                System.out.print("\n");
            for (int j = 0; j < gameTable.getColumns(); j++) {
                if (gameTable.getCard(i, j).getChecked())
                    System.out.print("-" + "\t");
                else if (gameTable.getCard(i, j).getStatus() || flag)
                    System.out.print(gameTable.getCard(i, j).getCardName() + "\t");
                else
                    System.out.print("X" + "\t");
            }

        }
        System.out.print("\n");
        if(gameTable.getCard(0,5)==gameTable.getCard(1,1)){System.out.print("buggg");}
    }


}
