package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LargeDeepDomPage {
    private WebDriver driver ;
    private By table = By.id("large-table");

    public LargeDeepDomPage(WebDriver driver) {
        this.driver = driver;
    }

    public void scrollToTable(){
        WebElement tableElement = driver.findElement(table);
        JavascriptExecutor js = (JavascriptExecutor) driver; // interface , casting for the driver
        String script = "arguments[0].scrollIntoView();";
        js.executeScript(script,tableElement);
    }

    public void setAttributeToTable(){
        WebElement tableElement = driver.findElement(table);
        JavascriptExecutor js = (JavascriptExecutor) driver; // interface , casting for the driver
        String script = "arguments[0].setAttribute(arguments[1],arguments[2]);";
        js.executeScript(script,tableElement,"attribute","value");
    }

}
