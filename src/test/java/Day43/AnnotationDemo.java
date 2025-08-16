package Day43;
/*
1) Login ----->@beforemethod
2) Search----->@Test
3) Logout----->@Aftermethod
4) Login------>
5) Adv Search-> @Test
6) Logout
 */

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationDemo {
    @BeforeMethod
    void login()
    {
        System.out.println("This is login....");
    }
    @AfterMethod
    void logout()
    {
        System.out.println("Thish is logout...");
    }
    @Test(priority = 1)
    void search()
    {
        System.out.println("This is search...");
    }
    @Test(priority = 2)
    void Adv_search()
    {
        System.out.println("This is Advanced search...");
    }

}
