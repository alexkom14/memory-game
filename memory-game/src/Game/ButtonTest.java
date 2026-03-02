package Game;

import org.junit.Before;
import org.junit.Test;

public class ButtonTest {
    private Buttons buttoninstance;
    @Before
    public void setUp(){
        buttoninstance=new Buttons("1","2","find",3,4);
    }
    @Test
    public void testGetRow(){
        int test1=buttoninstance.getRow();
        assertEquals(3,test1);
    }
    public void testGetColumn(){
        int test2=buttoninstance.getColumn();
        assertEquals(4,test2);
    }
}
