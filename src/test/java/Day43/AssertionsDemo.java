package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.SQLOutput;

public class AssertionsDemo {

    @Test(priority = 1)
    void Test_title()
    {
      String Exp_title="opencart";
      String act_title="openshope";


      if (Exp_title.equals(act_title))
      {
          System.out.println("test passed");
      }
      else
      {
          System.out.println("test failed");
      }


       // Assert.assertEquals(Exp_title,act_title);

        if (act_title.equals(Exp_title)) {
            System.out.println("Test Passed");
            Assert.assertTrue(true);

        }
        else
        {
            System.out.println("Test failed");
            Assert.assertFalse(false);
        }
    }

}

