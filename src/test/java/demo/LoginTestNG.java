package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class LoginTestNG {
    WebDriver driver;

    @BeforeSuite
    public void SetupSuite(){
        System.out.println("Suite started");
    }

    @BeforeClass
    public void SetupBrowser(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        System.out.println("Browser launched");
    }

    @BeforeMethod
    public void navigateToApp(){
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println("Navigated to ORangeHRM application");
    }


    @Test
    public void loginTest(){
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        boolean loggedIn = driver.getCurrentUrl().contains("dashboard");
        Assert.assertTrue(loggedIn, "Login failed");
        System.out.println("login completed");
    }

    @Test
    public void logoutTest() throws InterruptedException {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(2000); // Wait for the page to load
        driver.findElement(By.cssSelector("p.oxd-userdropdown-name")).click();
        driver.findElement(By.cssSelector("a.oxd-userdropdown-link")).click();
        System.out.println("logout completed");

    }
    @AfterMethod
    public void cleanCookies(){
        driver.manage().deleteAllCookies();
        System.out.println("Cookies cleaned after test");
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
        System.out.println("Browser closed");
    }

    @AfterSuite
    public void endSuite(){
        System.out.println("Test Suite completed");
    }

}
