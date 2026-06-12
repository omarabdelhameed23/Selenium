import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class SeleniumActions {
    WebDriver driver;
    By doubleClickButton = By.id("dblClickBtn");
    By rightClickButton = By.id("riClickBtn");
    By hoverImage = By.cssSelector(".example > .figure:nth-of-type(1)");
    By drag = By.cssSelector("[alt=\"my Image\"]");
    By drop = By.id("dropZone");
    By scrollTargetTextBox = By.id("scroll_text");

    @Test
    public void doubleClickTX() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/Pages/mouse.html");
        Actions actions = new Actions(driver).doubleClick(driver.findElement(doubleClickButton));
        actions.perform();
    }

    @Test
    public void rightClickTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/Pages/mouse.html");
        Actions actions = new Actions(driver);
        actions.contextClick(driver.findElement(rightClickButton)).perform();
    }

    @Test
    public void hoverTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/hovers");
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(hoverImage)).perform();
    }

    @Test
    public void dragAndDropTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/Pages/dragDrop.html");
        Actions actions = new Actions(driver);
        actions.dragAndDrop(driver.findElement(drag), driver.findElement(drop)).perform();
    }

    @Test
    public void clickAndHoldTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/Pages/dragDrop.html");
        Actions actions = new Actions(driver);
        actions.clickAndHold(driver.findElement(drag)).moveToElement(driver.findElement(drop)).release().perform();
    }

    @Test
    public void keysTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/key_presses");
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.ALT).perform();
    }

    @Test
    public void scrollingTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/Pages/scrolling.html");
        Actions actions = new Actions(driver);
        actions.scrollToElement(driver.findElement(scrollTargetTextBox)).perform();
    }
}
