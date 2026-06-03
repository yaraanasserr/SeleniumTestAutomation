package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver ;
    private By formAuthentication = By.linkText("Form Authentication");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    public LoginPage clickFormAuthentication() {
        //driver.findElement(formAuthentication).click();
        clickLinkText("Form Authentication");
        return new LoginPage(driver);
    }

    public DropDownPage clickDropDownPage() {
        clickLinkText("Dropdown");
        return new DropDownPage(driver);
    }

    public HoversPage clickOnHoversPage() {
        clickLinkText("Hovers");
        return new HoversPage(driver);
    }

    public KeyPressesPage clickOnKeyPressesPage() {
        clickLinkText("Key Presses");
        return new KeyPressesPage(driver);
    }

    public JavaScriptAlertsPage clickOnJavaScriptAlerts() {
        clickLinkText("JavaScript Alerts");
        return new JavaScriptAlertsPage(driver);
    }

    public FileUploadPage clickOnFileUploadPage() {
        clickLinkText("File Upload");
        return new FileUploadPage(driver);
    }

    public EntryAdPage clickOnEntryAdPage(){
        clickLinkText("Entry Ad");
        return new EntryAdPage(driver);
    }

    public FramesPage clickOnFramesPage() {
        clickLinkText("Frames");
        return new FramesPage(driver) ;
    }

    public DynamicLoadingPage clickOnDynamicPAge(){
        clickLinkText("Dynamic Loading");
        return new DynamicLoadingPage(driver);
    }

    public LargeDeepDomPage clickOnLargeDeepDomPage() {
        clickLinkText("Large & Deep DOM");
        return new LargeDeepDomPage(driver);
    }

    public InfiniteScrollPage clickOnInfiniteScrollPage() {
        clickLinkText("Infinite Scroll");
        return new InfiniteScrollPage(driver);
    }

    public MultipleWindowsPage clickOnMultibleWindowPage() {
        clickLinkText("Multiple Windows");
        return new MultipleWindowsPage(driver);
    }

    private void clickLinkText(String linkText) { //ashan msdsh y3mlha call blghlt kda kda de sabta
        driver.findElement(By.linkText(linkText)).click();
    }

}
