package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage {
    public SecureAreaPage(WebDriver driver) {
        this.driver = driver;
    }
    private By welcomeMessage = By.id("flash");
    private WebDriver driver;

    public String getText () {
       return driver.findElement(welcomeMessage).getText();

    }
}
