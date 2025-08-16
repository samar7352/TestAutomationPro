package Day43;

import org.testng.Assert;
import org.testng.annotations.*;

public class AllAnnotation {
    @BeforeSuite
    void bs()
    {
        System.out.println(" This is Before suite");
    }
    @AfterSuite
    void As()
    {
        System.out.println("This is After suite");
    }
    @BeforeTest
    void Bt()
    {
        System.out.println("This is Before test");
    }
    @AfterTest
    void At()
    {
        System.out.println("This is After test");
    }
    @BeforeMethod
    void Bm()
    {
        System.out.println("This is before methods");
    }
    @AfterMethod
    void Am()
    {
        System.out.println("This is After methods");
    }
    @Test(priority = 1)
    void Tm1()
    {
        System.out.println("This is test methods1....");
    }
    @Test(priority = 2)
    void Tm2()
    {
        System.out.println("This is test methods2....");
    }



    }



