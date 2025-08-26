package Questions;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Q2 {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();          
        driver.manage().window().maximize();  
    }

    @Test
    public void loginTest() {
        driver.get("https://the-internet.herokuapp.com/login");  

        driver.findElement(By.id("username")).sendKeys("tomsmith");         
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");  
        driver.findElement(By.cssSelector("button.radius")).click();          
    }

    @AfterMethod
    public void teardown() {
        driver.quit();  
    }
}
