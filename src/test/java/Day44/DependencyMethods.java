package Day44;
/*
1)openApp
2)login
3)search
4)AdvSearch
5)Logout
 */

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {
    @Test(priority = 1)
    void openApp()
    {
        Assert.assertTrue(false);
        System.out.println("This is open app");
    }
    @Test(priority = 2,dependsOnMethods = {"openApp"})
    void login()
    {
        Assert.assertTrue(true);
        System.out.println("This is login");
    }
    @Test(priority = 3,dependsOnMethods = {"login"})
    void Adv_search()
    {
        Assert.assertTrue(true);
        System.out.println("Tish is Adv search");
    }
    @Test(priority =4,dependsOnMethods = {"login"})
    void search()
    {
        Assert.assertTrue(true);
        System.out.println("Tish is search");
    }
    @Test(priority = 4,dependsOnMethods ={"login"})
    void logout()
    {
        Assert.assertTrue(true);
        System.out.println("This is logout");
    }

}
