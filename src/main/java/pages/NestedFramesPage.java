package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFramesPage {
    private WebDriver driver ;
    String topFrame = "frame-top";
    String leftFrame = "frame-left" ;
    String bottomFrame = "frame-bottom";
    private By body = By.tagName("body");

    public NestedFramesPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getleftFrameText() {
        driver.switchTo().frame(topFrame);
        driver.switchTo().frame(leftFrame);
        String leftText = driver.findElement(body).getText();
        driver.switchTo().defaultContent();
        return leftText ;
    }

    public String getBottomFrameText(){
        driver.switchTo().frame(bottomFrame);
        String bottomText = driver.findElement(body).getText();
        driver.switchTo().parentFrame();
        return bottomText;
    }


}
