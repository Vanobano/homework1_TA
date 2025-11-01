import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CommandsTest {
    @Test
    public void testCommands() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        WebElement swapCheck = driver.findElement(By.xpath("//button[@onclick='swapInput()']"));
        swapCheck.click();
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        WebElement enableText = driver.findElement(By.id("message"));
        System.out.println("Enable Button: " + enableText.getText());
        System.out.println("Input field enabled and text visible");
        wait.until(ExpectedConditions.textToBePresentInElement(swapCheck, "Disable"));
        System.out.println("Button text changed successfully");

        WebElement inputField = driver.findElement(By.xpath("//input[@type='text']"));
        inputField.sendKeys("Bootcamp");

        inputField.clear();
        driver.get("http://the-internet.herokuapp.com/drag_and_drop");
        WebElement Acube = driver.findElement(By.xpath("//div[@id='column-a']"));
        WebElement Bcube = driver.findElement(By.xpath("//div[@id='column-b']"));
        int yofA = Acube.getLocation().getY();
        int yofB = Bcube.getLocation().getY();
        Assert.assertEquals(yofA, yofB);
        System.out.println("Columns A and B aligned successfully");
        driver.quit();

    }

}
