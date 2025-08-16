package Day42;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/*
1) open application
2) Test logo presence
3) Login
4) close
*/
public class OrangeHRMTestCase {

    WebDriver driver;
    @Test(priority = 1)
    public void openapp()
    {
        System.setProperty("webdriver.chrome.driver","C:\\chormedriver.old\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

    }
    @Test(priority = 2)
    void Testlogo() throws InterruptedException {
        Thread.sleep(3000);
        boolean logo =driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
        System.out.println("Logo is displayed....."+logo);

    }
    @Test(priority = 3)
    void Testlogin() throws InterruptedException {
        WebElement login=driver.findElement(By.xpath("//input[@placeholder='Username']"));
        login.sendKeys("Admin");
        WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
        password.sendKeys("admin123");
        WebElement Login_button=driver.findElement(By.xpath("//button[@type='submit']"));
        Login_button.click();
        Thread.sleep(5000);
    }
    @Test(priority = 4)
    void Closeapp()
    {
        driver.quit();
    }
    }
