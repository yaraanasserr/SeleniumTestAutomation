package scroll;

import base.BaseTests;
import org.testng.annotations.Test;

public class JavaScriptExecuterTests extends BaseTests {
    @Test
    public void scrollToTable() {
        var largeDeepDomPage = homePage.clickOnLargeDeepDomPage();
        largeDeepDomPage.scrollToTable();
    }

    @Test
    public void scrollToParagraph(){
        var infiniteScrollPage = homePage.clickOnInfiniteScrollPage();
        infiniteScrollPage.scrollToParagraph(5);
    }
}
