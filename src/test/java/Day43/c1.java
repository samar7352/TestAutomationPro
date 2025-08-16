package Day43;

import org.testng.annotations.BeforeTest;

public class c1 {
    void abc()
    {
        System.out.println("This is abc form c1...");
    }
    @BeforeTest
    void bt()
    {
        System.out.println("This is Before Test methods");
    }
}
