package Questions;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class Q7 {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void webTableDataExtraction() {
        
        driver.get("https://the-internet.herokuapp.com/tables");

        WebElement table1 = driver.findElement(By.id("table1"));

  
        List<WebElement> rows = table1.findElements(By.xpath(".//tbody/tr"));

        System.out.println("Names from the first table:");
        for (WebElement row : rows) {
          
            String lastName = row.findElement(By.xpath("./td[1]")).getText();
            String firstName = row.findElement(By.xpath("./td[2]")).getText();
            System.out.println(firstName + " " + lastName);

            if (firstName.equalsIgnoreCase("Jason")) {
                String email = row.findElement(By.xpath("./td[3]")).getText();
                System.out.println("Email of Jason: " + email);
            }
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
