package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage {
    private WebDriver driver ;
    private By example1Link = By.partialLinkText("Example 1");
    private By example2Link = By.partialLinkText("Example 2");

    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
    }

    public Ex1DynamicLoadingPage clickOnEx1Link() {
        driver.findElement(example1Link).click();
        return new Ex1DynamicLoadingPage(driver);
    }

    public Ex2DynamicLoadingPage clickOnEx2Link(){
        driver.findElement(example2Link).click();
        return new Ex2DynamicLoadingPage(driver) ;
    }
}
