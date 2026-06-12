import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class CheckAndRadio {
    WebDriver driver;
    By noFanCheckbox = By.id("noClub");
    By alAhlyCheckbox = By.id("Ahly");
    By collegeRadioButton = By.id("radio-button-2");
    By gradSchoolRadio = By.id("radio-button-3");

    @Test
    public void checkboxTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/Pages/checkbox_Radio.html");
        driver.findElement(noFanCheckbox).click();
        /*
        boolean isSelected = driver.findElement(alAhlyCheckbox).isSelected(); // to verify if the checkbox is selected
        System.out.println("isChecked: " + isSelected);
         */
        System.out.println("isChecked: " + driver.findElement(alAhlyCheckbox).isSelected());
    }

    @Test
    public void radioButtonTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/Pages/checkbox_Radio.html");
        System.out.println("isSelected: " + driver.findElement(collegeRadioButton).isSelected());
        driver.findElement(collegeRadioButton).click();
        System.out.println("isSelected: " + driver.findElement(collegeRadioButton).isSelected());
    }
}
