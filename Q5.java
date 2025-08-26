package Questions;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Q5 {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void f() {
        // Open the site
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // Click on "Click for JS Alert"
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        // Switch to alert and accept it
        driver.switchTo().alert().accept();

        // Verify the result text
        WebElement result = driver.findElement(By.id("result"));
        String actualText = result.getText();

        System.out.println("Result text: " + actualText);
        Assert.assertEquals(actualText, "You successfully clicked an alert", "Alert handling failed!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
