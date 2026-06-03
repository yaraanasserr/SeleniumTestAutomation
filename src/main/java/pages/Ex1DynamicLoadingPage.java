package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ex1DynamicLoadingPage {
    private WebDriver driver ;
    private By startButton = By.xpath("//button[text()='Start']");
    private By helloWolrldText = By.xpath("//h4[text()='Hello World!']");
    private By loadingBar = By.id("loading");

    public Ex1DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickOnStartButton(){
        driver.findElement(startButton).click();
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); **Explicit Wait**
       // wait.until(ExpectedConditions.invisibilityOf(driver.findElement(loadingBar)));

        //**Fluent Wait**
        FluentWait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(5))
                .pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class);
        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(loadingBar)));
    }

    public String getHelloWorldText() {
        return driver.findElement(helloWolrldText).getText();
    }
}
