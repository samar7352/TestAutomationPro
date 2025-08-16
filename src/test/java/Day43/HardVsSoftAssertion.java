package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertion {
    /*
    @Test
    void Hard_Assertion() {
        System.out.println("Testing....");
        System.out.println("Testing....");

        Assert.assertEquals(1, 2);
        System.out.println("Testing.....");
        System.out.println("Testing.....");

    }
     */
    @Test
    void soft_Assertion() {
        System.out.println("Testing....");
        System.out.println("Testing....");

        SoftAssert as = new SoftAssert();
        as.assertEquals(1, 2);  //soft assertion
        System.out.println("Testing.....");
        System.out.println("Testing.....");
        as.assertAll();  //mandatory
    }
}

