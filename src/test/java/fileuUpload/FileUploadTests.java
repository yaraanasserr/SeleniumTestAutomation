package fileuUpload;

import base.BaseTests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FileUploadTests extends BaseTests {
    @Test
    public void fileUploadTests() {
        String fileName = "TextFile.txt";
        String filePath = "C:\\Users\\Yara\\Documents\\ITI\\SeleniumWebDriver\\first-selenium\\resources\\"+fileName;
        var fileUplaodPage = homePage.clickOnFileUploadPage();
        fileUplaodPage.uploadFile(filePath);
        fileUplaodPage.clickOnUpdateButton();
        assertEquals(fileUplaodPage.getFileName(),fileName , "File name is incorrect");
    }
}
