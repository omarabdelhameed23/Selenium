import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class BrowserActions {
    WebDriver driver; //Ctrl+Alt+L to rearrange the code

    // Test runner
    @Test
    public void testCase() {
        driver = new EdgeDriver();
        navigateTo("https://www.google.com");
        maximize();
    }

    public void navigateTo(String url) {
        driver.navigate().to(url);
    }

    public void navigateBack() {
        driver.navigate().back();
    }

    public void navigateForward() {
        driver.navigate().forward();
    }

    public void refresh() {
        driver.navigate().refresh();
    }

    public void maximize() {
        driver.manage().window().maximize();
    }

    public void minimize() {
        driver.manage().window().minimize();
    }

    public void setPosition(int x, int y) {
        //Point point = new Point(150, 150);
        driver.manage().window().setPosition(new Point(x, y));
    }

    public void setSize(int w, int h) {
        //Dimension d = new Dimension(w, h);
        driver.manage().window().setSize(new Dimension(w, h));
    }

    public void fullScreen() {
        driver.manage().window().fullscreen();
    }

    public void getCurrentUrl() {
        String url = driver.getCurrentUrl();
        System.out.println("Current URL: " + url);
    }

    public void getTitle() {
        String title = driver.getTitle();
        System.out.println("Title is: " + title);
    }

    public void getPageSource() {
        String source = driver.getPageSource();
        System.out.println("Page source is: " + source);
    }

    public void getWindowHandle() {
        String handle = driver.getWindowHandle();
        System.out.println("Current window handle: " + handle);
    }

    public void close() {
        driver.close();
    }

    public void quit() {
        driver.quit();
    }
}
