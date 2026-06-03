package wait;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class WaitTests extends BaseTests {
    @Test
    public void getHelloWorldText() {
        var dynamicLoadingPageynamicPage = homePage.clickOnDynamicPAge();
        var ex1DynamicLoadingPage = dynamicLoadingPageynamicPage.clickOnEx1Link();
        ex1DynamicLoadingPage.clickOnStartButton();
        assertEquals(ex1DynamicLoadingPage.getHelloWorldText(),"Hello World!","The txt is not existing");

    }

    @Test
    public void getHelloWorldText2() {
        var dynamicLoadingPage = homePage.clickOnDynamicPAge();
        var ex2DynamicLoadingPage = dynamicLoadingPage.clickOnEx2Link();
        ex2DynamicLoadingPage.clickOnStartButton();
        assertEquals(ex2DynamicLoadingPage.getHelloWorldText(),"Hello World!","The txt is not existing");

    }
}
