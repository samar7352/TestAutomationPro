package Day42;

import org.testng.annotations.Test;

/*
//open app
//login
//logout


1) TestNG execute test methods based on alphabetical order.
2) @Test(priority=num) controls the order of execution.
3) Once you provide priorty to the test methods, then order of methods is not considered.
4) priorities can be random numbers (no need to have consecutive numbers)
5) If you do'not provide priority then default value is Zero (0).
6) If the priorities are same then again execute methods in alphabetical order.
7) Negitive values are allowed in priority.
8) TestNG execute test methods only if they are having @Testannotation.
 */
public class TestNGcode {
    /*
    //1) TestNG execute test methods based on alphabetical order.
    @Test
    void openapp() {
        System.out.println("opening application");
    }

    @Test
    void login() {
        System.out.println("Login application");
    }

    @Test
    void logout() {
        System.out.println("logout application");
    }


    //2) @Test(priority=num) controls the order of execution.
    @Test(priority = 1)
    void openapp() {
        System.out.println("opening application");
    }

    @Test(priority = 2)
    void login() {
        System.out.println("Login application");
    }

    @Test(priority = 3)
    void logout() {
        System.out.println("logout application");
    }

    // 4) priorities can be random numbers (no need to have consecutive numbers)
    @Test(priority = 100)
    void openapp() {
        System.out.println("opening application");
    }

    @Test(priority = 200)
    void login() {
        System.out.println("Login application");
    }

    @Test(priority = 3)
    void logout() {
        System.out.println("logout application");
    }

    //5) If you do'nt provide priority then default value is Zero (0).
    @Test(priority = 1)
    void openapp() {
        System.out.println("opening application");
    }

    @Test(priority = 2)
    void login() {
        System.out.println("Login application");
    }

    @Test
    void logout() {
        System.out.println("logout application");
    }
    //6) If the priorities are same then again execute methods in alphabetical order.
    @Test(priority = 100)
    void openapp() {
        System.out.println("opening application");
    }

    @Test(priority = 200)
    void login() {
        System.out.println("Login application");
    }

    @Test(priority = 100)
    void logout() {
        System.out.println("logout application");
    }
       */
    // 7) Negitive values are allowed in priority.

    @Test(priority = 1)
    void openapp() {
        System.out.println("opening application");
    }

    @Test(priority = -1)
    void login() {
        System.out.println("Login application");
    }

    @Test(priority = 0)
    void logout() {
        System.out.println("logout application");
    }
}
