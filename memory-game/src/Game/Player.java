package Game;

public class Player {
    private String playername;
    private int playercouples;
    private int table;
    private int score;
    private int turn ;
    Player(String name,int turn){
        playername=name;
        score=0;
        table =0;
        this.turn=turn;
    }
    public String getPlayername(){
        return playername;
    }
    public int getPlayercouples(){
        return playercouples;
    }
    public void setTable(int num){table = num;}

    public int getTurn() {
        return turn;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return turn+"."+playername+" : "+ score;
    }

    void playerHasScored(){score ++;}
}
