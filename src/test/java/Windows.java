import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Windows {
    WebDriver driver;
    By newWindowButton = By.cssSelector("[href=\"/windows/new\"]");
    By newWindowText = By.cssSelector(".example>h3");

    @Test
    public void switchWindowsTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/windows");
        String parent = driver.getWindowHandle();
        driver.findElement(newWindowButton).click();
        String newWindowHandle = driver.getWindowHandles().toArray()[1].toString();
        driver.switchTo().window(newWindowHandle);
        System.out.println(driver.findElement(newWindowText).getText());
    }

}
