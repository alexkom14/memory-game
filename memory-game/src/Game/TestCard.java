package Game;
import org.junit.*;

public class TestCard {
    private Card cardinstance;
    @Before
    public void setUp(){
        cardinstance=new Card("card");
        cardinstance.setCard(true);
        cardinstance.setStatus(false);
    }
    @Test
    public void testGetCardName(){
        String test1= cardinstance.getCardName();
        assertEquals("card",test1);
    }
    @Test
    public void testGetChecked(){
        boolean test2=cardinstance.getChecked();
        assertEquals(true,test2);
    }
    @Test
    public void testGetStatus(){
        boolean test3=cardinstance.getStatus();
        assertEquals(false,test3);
    }
}
