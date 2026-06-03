package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EntryAdPage {
    private WebDriver driver ;
    private By entryAdText = By.xpath("//h3[text()='Entry Ad']");
    private By closeButton = By.xpath("//p[text()='Close']");
    private By clickHere = By.id("restart-ad");

    public EntryAdPage(WebDriver driver) {
        this.driver = driver;
    }

    public void closeModalWindow() {
        driver.findElement(closeButton).click();
    }
    public String getText() {
        return driver.findElement(entryAdText).getText();
    }

    public void clickOnCickHere () {
        driver.findElement(clickHere).click();
    }
}
