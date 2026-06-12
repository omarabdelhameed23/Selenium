import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.annotations.Test;

import java.io.File;

public class ElementActions {
    WebDriver driver;
    //WebElement userName = driver.findElement(By.id("")); // stale element reference exception
    //driver.findElements(loginForm).get(0).sendKeys("omar"); // using ByAll method
    //driver.findElements(loginForm).get(1).sendKeys("mohammed"); // using ByAll method
    //By username = By.id("inputUsername");
    By username = new ByChained(By.id("loginForm"), By.id("inputUsername"));
    By password = By.cssSelector("form [placeholder=\"Password\"]");
    By loginButton = RelativeLocator.with(By.id("loginButton")).below(password);
    By loginForm = new ByAll(By.id("inputUsername"), By.cssSelector("form [placeholder=\"Password\"]"));
    By uploadFileInput = By.id("regularFileInput");
    By aboutParagraph = By.cssSelector("section > p");

    @Test
    public void testCase() {
        driver = new EdgeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/index.html");
        type(username, "admin");
        type(password, "admin");
        clicking(loginButton);
    }

    @Test
    public void uploadFileTC() {
        driver = new EdgeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/Pages/uploadFile.html");
        uploadFile(uploadFileInput, "src\\test\\resources\\test.txt");
    }

    @Test
    public void isEnabledTC() {
        driver = new EdgeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/index.html");
        System.out.println(findElement(username).isEnabled());
    }

    @Test
    public void isDisplayedTC() {
        driver = new EdgeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/index.html");
        System.out.println(findElement(username).isDisplayed());
    }

    @Test
    public void getTextTC() {
        driver = new EdgeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/Pages/about.html");
        getText(aboutParagraph);
    }

    @Test
    public void getAttributeTC() {
        driver = new EdgeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/index.html");
        type(username, "admin");
        getAttribute(username, "value");
        getProperty(username, "value");
    }

    @Test
    public void shadowDomTC() {
        driver = new EdgeDriver();
        maximize();
        navigateTo("http://watir.com/examples/shadow_dom.html");
        By input = By.cssSelector("[type=\"text\"]");
        By shadowHost = By.id("shadow_host");
        findElement(shadowHost).getShadowRoot().findElement(input).sendKeys("admin");
    }

    public String getAttribute(By by, String attributeName) {
        String attribute = driver.findElement(by).getDomAttribute(attributeName);
        System.out.println(attribute);
        return attribute;
    }

    public String getProperty(By by, String propertyName) {
        String property = driver.findElement(by).getDomProperty(propertyName);
        System.out.println(property);
        return property;
    }

    public String getText(By by) {
        String text = driver.findElement(by).getText();
        System.out.println(text);
        return text;
    }

    public void clicking(By by) {
        driver.findElement(by).click();
    }

    public void type(By by, String text) {
        clear(by);
        driver.findElement(by).sendKeys(text);
    }

    public void clear(By by) {
        driver.findElement(by).clear();
    }

    public void uploadFile(By by, String filePath) {
        String userDir = System.getProperty("user.dir");
        System.out.println(userDir);
        findElement(by).sendKeys(userDir + File.separator + filePath);
    }

    public WebElement findElement(By by) {
        return driver.findElement(by);
    }

    public void navigateTo(String url) {
        driver.navigate().to(url);
    }

    public void maximize() {
        driver.manage().window().maximize();
    }
}
