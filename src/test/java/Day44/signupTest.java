package Day44;

import org.testng.annotations.Test;

public class signupTest {
    @Test(priority = 1,groups ={"regression,"})
    void LoginByEmail()
    {
        System.out.println("Signup by email...");
    }
    @Test(priority = 2,groups = {"regression,"})
    void LoginByFacebook()
    {
        System.out.println("Login by Facebook....");
    }
    @Test(priority = 3,groups = {"regression,"})
    void LoginByTwitter()
    {
        System.out.println("Login by Twitter....");
    }
}
