package Game;

import org.junit.Before;
import org.junit.Test;

public class TestPlayer {
    private Player playerinstance;
    @Before
    public void setUp(){
        playerinstance= new Player("Simulation",1);
    }
    @Test
    public void testgetPlayerName(){
        String test1=playerinstance.getPlayername();
        assertEquals("Simulation",test1);
    }
    @Test
    public void testgetScore(){
        int test2=playerinstance.getScore();
        assertEquals(0,test2);
    }
    @Test
    public void testgetTurn(){
        int test3=playerinstance.getTurn();
        assertEquals(1,test3);
    }
}
