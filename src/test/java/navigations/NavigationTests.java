package navigations;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class NavigationTests extends BaseTests {

    @Test
    public void testnavigation() {
        homePage.clickOnFramesPage().clickOnNestedFramesLink();
        getWindowManager().goBack();
        getWindowManager().goForward();
        getWindowManager().refreshPage();
        getWindowManager().goToURL("https://www.google.com/");

    }

    @Test
    public void newWindowTest() {
        var newWindow = homePage.clickOnMultibleWindowPage().clickClickHereLink();
        getWindowManager().switchToNewWindow("New Window");
        assertEquals(newWindow.getText(),"New Window" , "you are in the wrong window");
    }
}
