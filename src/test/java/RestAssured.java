import io.restassured.response.Response;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

public class RestAssured {

    WebDriver driver;
    By hrefElement = By.cssSelector("a[target=\"_blank\"]");
    By srcElement = By.cssSelector("[src=\"hjkl.jpg\"]");

    @Test
    public void checkBrokenLinksTC() throws MalformedURLException, URISyntaxException {
        driver = new EdgeDriver();
        driver.navigate().to("https://the-internet.herokuapp.com/broken_images");
        String href = driver.findElement(hrefElement).getDomProperty("href");
        try {
            URL url = new URI(href).toURL();
            Response response = io.restassured.RestAssured.given().get(url);
            System.out.println("Response Code: " + response.getStatusLine());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void checkBrokenImagesTC() {
        driver = new EdgeDriver();
        driver.navigate().to("https://the-internet.herokuapp.com/broken_images");
        String src = driver.findElement(srcElement).getDomProperty("src");
        try {
            URL url = new URI(src).toURL();
            Response response = io.restassured.RestAssured.given().get(url);
            System.out.println("Response Code: " + response.getStatusLine());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
