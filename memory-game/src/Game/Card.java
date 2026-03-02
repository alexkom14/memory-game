/**Η κλάση Card υλοποιεί την έννοια της Κάρτας του παιχνιδιού μνήμης.Πιο συγκεκριμένα έχει ως ιδιότητες ,
 το όνομα της κάρτας (cardName) και δυο λογικες μεταβλητες(choosed,checkedCard) που αντανακλούν αν είναι τρέχον επιλεγμένες από τον χρήστη ή αν έχουν βρεθεί.
 @author Αλέξανδρος Κομνηνός
 @author Τάσος Τσάμογλου
 */

package Game;

public class Card{
    private String cardName;
    private boolean checkedCard;
    private boolean choosed;
    /** Ο κοντράκτορας της Card δέχεται ως όρισμα μια μεταβλητή τύπου String την {@code 0}όπου με αυτην την τιμή αρχικοποιεί το όνομα της κάρτας
     @param name Η μεταβλητή η οποία αρχικοποιει το όνομα της κάρτας */
    Card(String name){
        cardName=name;
    }
    /** Θέτει την κάρτα ανοιχτή ή κλειστή ανάλογα με την τιμή του ορίσματος {@code 0}
     @param status θετει αν η κάρτα είναι ανοιχτή ή κλειστή  */
    protected void setCard(boolean status){
        checkedCard=status;
        
    }
     /** @return επιστέφει αν η κάρτα έχει βρεθεί απο τον χρήστη , τύπου boolean*/
     boolean getChecked(){
        return checkedCard;
    }
    /** @return επιστέφει αν η κάρτα είναι η τρέχον επιλεγμένη απο τον χρήστη, τύπου String*/
    String getCardName(){
        return cardName;
    }
     /**@param status Θέτει την κάρτα τρέχον ανοιχτή ή κλειστή ανάλογα με την τιμή του ορίσματος */
    void setStatus(boolean status){choosed=status;}
    /** @return επιστέφει αν η κάρτα είναι η τρέχον επιλεγμένη απο τον χρήστη, τύπου boolean*/
    boolean getStatus(){return choosed;}
}
