package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
    @Test
    void test() {
        // Assert.assertEquals("xyz","xyz");  //True
        // Assert.assertEquals("xyz","123");  //False
        // Assert.assertEquals(123,456);      //false
        // Assert.assertEquals("123",123);    //false
        // Assert.assertEquals(123,123);      //True
        // Assert.assertNotEquals(122,122);   //False
        // Assert.assertNotEquals(123,124);   //True
        // Assert.assertTrue(true);           //True
        // Assert.assertTrue(false);          //False
        // Assert.assertTrue(1==2);           //False
        // Assert.assertTrue(1==1);           //True
        // Assert.assertFalse(1==2);          //True
        //Assert.assertFalse(1 == 2);   //True
        Assert.fail();


    }
}
