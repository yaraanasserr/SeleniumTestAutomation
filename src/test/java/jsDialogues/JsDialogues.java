package jsDialogues;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class JsDialogues extends BaseTests {
    @Test
    public void testsAlerts() {
        var javaScriptAlertsPage = homePage.clickOnJavaScriptAlerts();
        javaScriptAlertsPage.triggerAlertButton();
        javaScriptAlertsPage.alert_clickToAccept();
        assertEquals(javaScriptAlertsPage.getResultMessage(),"You successfully clicked an alert","The message is incorrect");
    }

    @Test
    public void testConfirm(){
        var javaScriptAlertsPage = homePage.clickOnJavaScriptAlerts();
        javaScriptAlertsPage.triggerConfirmButton();
        assertEquals(javaScriptAlertsPage.alert_getText(),"I am a JS Confirm","The message is incorrect");
        javaScriptAlertsPage.alert_clickToDismiss();
        assertEquals(javaScriptAlertsPage.getResultMessage(),"You clicked: Cancel","The message is incorrect");
    }

    @Test
    public void testPrompt(){
        String text = "yara";
        var javaScriptAlertsPage = homePage.clickOnJavaScriptAlerts();
        javaScriptAlertsPage.triggerPromptButton();
        javaScriptAlertsPage.alert_clickToSendKeys(text);
        javaScriptAlertsPage.alert_clickToAccept();
        assertEquals(javaScriptAlertsPage.getResultMessage(),"You entered: " + text , "The error message is incorrect");
    }
}
