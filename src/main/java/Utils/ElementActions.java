package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementActions {

    static WebDriverWait wait ;
    
    private static void initializeWait(WebDriver driver)
    {
        wait = new WebDriverWait(driver , Duration.ofSeconds(5));
    }
    
    public static void click(WebDriver driver , By elementLocator)
    {
        initializeWait(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementLocator));
        wait.until(ExpectedConditions.elementToBeClickable(elementLocator));
        driver.findElement(elementLocator).click();
    }

    public static void fill(WebDriver driver , By elementLocator , String value)
    {
        initializeWait(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementLocator));
        driver.findElement(elementLocator).sendKeys(value);
    }

    public static void hover(WebDriver driver , By elementLocator)
    {
        initializeWait(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementLocator));
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(elementLocator)).perform();
    }
}
