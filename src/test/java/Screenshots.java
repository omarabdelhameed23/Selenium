import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class Screenshots {

    WebDriver driver;

    @Test
    public void captureScreenshotTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com");
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = driver.findElement(By.cssSelector("svg.lnXdpd")).getScreenshotAs(OutputType.FILE);
        File dest = new File("src/test/resources/google1.png");
        try {
            FileUtils.copyFile(src, dest);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
