package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class DropDownPage {
    private WebDriver driver;
    public DropDownPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectFromDropDown (String option) {
        findDropDownElement().selectByVisibleText(option);
        //Select dropdown = findDropDownElement(); //new Select(driver.findElement(By.id("dropdown")));
        //dropdown.selectByVisibleText(option);
    }

    private Select findDropDownElement() {
        return new Select(driver.findElement(By.id("dropdown")));
    }

    public List<String> getSelectedOption() {
        List<WebElement> optionElements = findDropDownElement().getAllSelectedOptions();
        List<String> optionText = new ArrayList<>() ;
        for(WebElement element : optionElements) {
            optionText.add(element.getText());

        }
        return optionText;
    }
}
