package utils;

import org.openqa.selenium.WebDriver;

import java.util.Set;

public class WindowManager {
    private WebDriver driver ;

    public WindowManager(WebDriver driver) {
        this.driver = driver;
    }

    public void goBack(){
        driver.navigate().back();
    }

    public void goForward(){
        driver.navigate().forward();
    }

    public void goToURL(String url){
        driver.navigate().to(url);
    }

    public void refreshPage(){
        driver.navigate().refresh();
    }

    public void switchToNewWindow(String title) {
        Set<String> windowHandles = driver.getWindowHandles();

        for (String windowHandle : windowHandles) {
            driver.switchTo().window(windowHandle) ;// hena hwa hayroo7 to the last tabed window
            if (title.equals(driver.getTitle())) {
                break;
            }

        }
    }
}
