package hovers;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class HoversTests extends BaseTests {
    @Test
    public void hoverstests () {
        var hoversPage = homePage.clickOnHoversPage();
        var figureCaption = hoversPage.hoverOverElement(1) ;
        assertTrue(figureCaption.isCaptionDisplayed(),"caption is not displayed" );
        assertEquals(figureCaption.getText(),"name: user1" , "the name is incorrect");
        assertEquals(figureCaption.getLinkText(),"View profile" , "The text is incorrect");
        assertTrue(figureCaption.getLink().endsWith("/users/1"), "The link is incorrect");

    }
}
