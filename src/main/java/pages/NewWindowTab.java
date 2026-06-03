package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewWindowTab {
    private WebDriver driver ;
    private By newWindowText = By.tagName("h3");
    public NewWindowTab(WebDriver driver) {
        this.driver = driver;
    }

    public String getText() {
        return driver.findElement(newWindowText).getText();
    }
}
