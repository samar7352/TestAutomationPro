package Day42;
/*
1) open application
2) Test logo presence
3) Login
4) close
*/

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;
public class AutomationTestWebPage {
    WebDriver driver;
    @Test(priority = 1)
    void App_Open()
    {
        System.setProperty("webdriver.chrome.driver", "C:\\chormedriver.old\\Chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get("https://testautomationpractice.blogspot.com/");
    }
    @Test(priority = 2)
    void Text()
    {
        driver.findElement(By.xpath("//input[@id=\"name\"]")).sendKeys("Md Samar");
    }

//    public class AutomationTestWebPage {
//    public static void main(String[] args) {
//        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver.exe");
//            driver = new ChromeDriver(); // yahan local variable mat banao
//            driver.manage().window().maximize();
//            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//        WebDriver driver; // class-level driver
//
//        @Test(priority = 1)
//        void App_Open()
//        {
//            driver.get("https://testautomationpractice.blogspot.com/");
//        }
//
//        @Test(priority = 2)
//        void Text() {
//            driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Md Samar");
//
//
        }


