package entryAd;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class EntreyAdTests extends BaseTests {

    @Test
    public void closeModalTest(){
        var entryAdPAge = homePage.clickOnEntryAdPage();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {e.printStackTrace();}
        entryAdPAge.closeModalWindow();
        assertEquals(entryAdPAge.getText(),"Entry Ad" , "Text is not existed");
        entryAdPAge.clickOnCickHere();
    }
}
