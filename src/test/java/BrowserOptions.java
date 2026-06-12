import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Test;

public class BrowserOptions {
    WebDriver driver;

    @Test
    public void testBrowserOptions() {
        EdgeOptions options = new EdgeOptions();
        //options.addArguments("--start-maximized");
        //options.addArguments("--headless");
        options.setBrowserVersion("latest");
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.setAcceptInsecureCerts(true);
        driver = new EdgeDriver(options);
        driver.navigate().to("https://www.google.com");
    }
}
