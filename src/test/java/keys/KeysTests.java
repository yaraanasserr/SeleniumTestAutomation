package keys;

import base.BaseTests;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class KeysTests extends BaseTests {
    @Test
    public void testBackSpace(){
        var keyPressesPage = homePage.clickOnKeyPressesPage();
        keyPressesPage.setText("a" + Keys.BACK_SPACE);
        assertEquals(keyPressesPage.getText(),"You entered: BACK_SPACE" ,
                "The message is incorrect ") ;
        keyPressesPage.setText(Keys.chord(Keys.SHIFT + "a"));
        assertEquals(keyPressesPage.getText(),"You entered: A" , "The message is incorrect");
    }
}
