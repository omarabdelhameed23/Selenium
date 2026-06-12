import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DynamicLocators {

    WebDriver driver;
    By openJsLocator = By.xpath("(//li[@class='dropdown']) [4]");

    @Test
    public void testDynamicLocatorsTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://jqueryui.com/");
        chooseCategory("Contribute");
        chooseSubCategory("CLA");

    }

    //DON'T FORGET WAITS!!!
    public void chooseSubCategory(String option) {
        driver.findElement(By.xpath("//a[.='" + option + "']")).click();
    }

    public void chooseCategory(String option) {
        new Actions(driver).moveToElement(driver.findElement(By.xpath("//li[@class='dropdown'] //a[.='" + option + "']")))
                .perform();
    }
}
