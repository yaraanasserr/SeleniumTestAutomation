package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertsPage {
    private WebDriver driver ;
    private By alertTriggerButton = By.xpath("//button[contains(.,'Alert')]");
    private By confirmTriggerButton = By.xpath("//button[contains(.,'Confirm')]");
    private By promptTriggerButton = By.xpath("//button[contains(.,'Prompt')]");
    private By resultMessage = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void triggerAlertButton() {
        driver.findElement(alertTriggerButton).click();
    }
    public void triggerConfirmButton() {
        driver.findElement(confirmTriggerButton).click();
    }
    public void triggerPromptButton() {
        driver.findElement(promptTriggerButton).click();
    }
    public String getResultMessage () {
        return driver.findElement(resultMessage).getText();
    }

    public void alert_clickToAccept(){
        driver.switchTo().alert().accept();
    }
    public void alert_clickToDismiss(){
        driver.switchTo().alert().dismiss();
    }
    public void alert_clickToSendKeys(String text) {
        driver.switchTo().alert().sendKeys(text);
    }
    public String alert_getText(){
        return driver.switchTo().alert().getText();
    }




}
