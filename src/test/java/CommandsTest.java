import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class CommandsTest {

    private WebDriver driver;
    private WebDriverWait wait;



    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }


    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }


    @Test(priority = 1)
    public void testDynamicControlsAndInput() {
        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        By enableButtonLocator = By.cssSelector("#input-example button");
        By inputFieldLocator = By.cssSelector("#input-example input");
        By messageLocator = By.id("message");

        WebElement enableButton = driver.findElement(enableButtonLocator);
        enableButton.click();

        wait.until(ExpectedConditions.elementToBeClickable(inputFieldLocator));

        WebElement inputField = driver.findElement(inputFieldLocator);
        Assert.assertTrue(inputField.isEnabled(), "The input field should be enabled after clicking 'Enable'.");

        WebElement enabledMessage = driver.findElement(messageLocator);
        Assert.assertEquals(enabledMessage.getText(), "It's enabled!", "The success message is incorrect.");

        System.out.println("Input field enabled and text visible");

        String buttonText = driver.findElement(enableButtonLocator).getText();
        Assert.assertEquals(buttonText, "Disable", "Button text did not change to 'Disable'.");

        System.out.println("Button text changed successfully");

        inputField.sendKeys("Bootcamp");

        inputField.clear();
    }

    @Test(priority = 2, dependsOnMethods = {"testDynamicControlsAndInput"})
    public void testDragAndDropAlignment() {
        driver.get("http://the-internet.herokuapp.com/drag_and_drop");

        WebElement columnA = driver.findElement(By.id("column-a"));
        WebElement columnB = driver.findElement(By.id("column-b"));

        int columnAY = columnA.getLocation().getY();
        int columnBY = columnB.getLocation().getY();

        Assert.assertEquals(columnAY, columnBY, "Columns A and B should have the same Y coordinate (be aligned horizontally).");

        System.out.println("Columns A and B aligned successfully");
    }
}