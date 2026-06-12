import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Frames {
    WebDriver driver;
    By textLeftFrame = By.xpath("//body[contains(text(),'LEFT')]");
    By textBottomFrame = By.xpath("//body[contains(text(),'BOTTOM')]");

    @Test
    public void framesTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/nested_frames");
        // parent -> top -> left -> top -> bottom
        driver.switchTo().frame("frame-top").switchTo().frame("frame-left");
        System.out.println(driver.findElement(textLeftFrame).getText());
        driver.switchTo().defaultContent().switchTo().frame("frame-bottom");
        System.out.println(driver.findElement(textBottomFrame).getText());
    }
}
