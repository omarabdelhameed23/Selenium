import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Alerts {

    WebDriver driver;
    By buttonJsAlert = By.xpath("//button[contains(text(),'Click for JS Alert')]");
    By buttonJsConfirm = By.cssSelector("[onclick=\"jsConfirm()\"]");
    By buttonJsPrompt = By.cssSelector("[onclick=\"jsPrompt()\"]");

    @Test
    public void jsAlertTextTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(buttonJsAlert).click(); //Alert appears
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();
    }

    @Test
    public void jsConfirmTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(buttonJsConfirm).click();
        driver.switchTo().alert().accept();

    }

    @Test
    public void jsDismissTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(buttonJsConfirm).click();
        driver.switchTo().alert().dismiss();
    }

    @Test
    public void jsPromptTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(buttonJsPrompt).click();
        driver.switchTo().alert().sendKeys("Hello automation testers.");
        driver.switchTo().alert().accept();
    }
}
