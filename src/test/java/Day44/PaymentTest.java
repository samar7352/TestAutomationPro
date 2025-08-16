package Day44;

import org.testng.annotations.Test;

public class PaymentTest {
    @Test(priority = 1,groups ={ "sanity","regression","functional"})
    void PaymentInRupee()
    {
        System.out.println("Payment in Rupee...");
    }
    @Test(priority = 2,groups = {"sanity","regression","functional"})
    void PaymentInDollars()
    {
        System.out.println("payment in dollars....");
    }
    @Test(priority = 3,groups = {"sanity","regression","functional"})
    void PaymentInERO()
    {
        System.out.println("Payment in Ero....");
    }
}
