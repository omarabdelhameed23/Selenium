import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Waits {
    WebDriver driver;
    WebDriverWait wait;
    By msg = By.cssSelector("#finish > h4");
    By button = By.tagName("button");

    @Test
    public void implicitWaitTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));  // implicit wait is activated on all elements globally
        driver.navigate().to("https://the-internet.herokuapp.com/dynamic_loading/2");
        driver.findElement(button).click();
        String message = driver.findElement(msg).getText();
        System.out.println(message);
    }

    @Test
    public void explicitWaitTC() {
        driver = new EdgeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/dynamic_loading/2");
        driver.findElement(button).click();
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(msg));//loops until condition is met or timeout occurs
        //wait.until(d -> driver.findElement(msg).isDisplayed()); // using Lamda expression
        String message = driver.findElement(msg).getText();
        System.out.println(message);
    }

    @Test
    public void fluentWaitUsingLamdaTC() {
        EdgeOptions edgeOptions = new EdgeOptions();
        edgeOptions.setPageLoadStrategy(PageLoadStrategy.NONE); // to ignore page load time
        driver = new EdgeDriver(edgeOptions);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/dynamic_loading/2");
        wait.until(ExpectedConditions.elementToBeClickable(button)); // wait for button to be clickable -> present + visible + enabled
        driver.findElement(button).click();
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(5))
                .pollingEvery(Duration.ofMillis(300))
                .withMessage("Element is not found , locator " + msg.toString())
                .ignoring(NoSuchElementException.class)
                .until(d -> driver.findElement(msg).isDisplayed());
        String message = driver.findElement(msg).getText();
        System.out.println(message);
    }


}
