package dropdown;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class DropdownTests extends BaseTests {

    @Test
    public void testDropDown() {
        String option = "Option 1";
        var dropDownPage = homePage.clickDropDownPage();
        dropDownPage.selectFromDropDown(option);
        var selectedOptions = dropDownPage.getSelectedOption();
        assertEquals(selectedOptions.size(),1,"The size is incorrect ") ;
        assertTrue(selectedOptions.contains(option),"Option is not selected");
    }
}
