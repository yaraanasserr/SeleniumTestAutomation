package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class HoversPage {
    private WebDriver driver ;
    private By figureBox = By.className("figure");
    private By figureCaption = By.className("figcaption");

    public HoversPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     *
    @Param index Starts at 1
     *
     */

    public FigureCaption hoverOverElement(int index) {
        WebElement figure = driver.findElements(figureBox).get(index-1);
        Actions actions = new Actions(driver);
        actions.moveToElement(figure).perform();
        return new FigureCaption(figure.findElement(figureCaption));
    }

    /* ana hena akhdt el figure caption w rg3to ll class elly b3d kda ashan el figure caption method msh htrg3lna page tanya la
    htrg3lna class tanya b web elements f ana lazm arg3homlha f 3mlt return ll figurecaption class w khletha takhod el element elly
     gwa el figure bta3y by el path bta3o w b3deen roht ll class amlt constructor byakod web element */

    public class FigureCaption {
        private WebElement caption ;
        private By header = By.tagName("h5");
        private By link = By.tagName("a");
        public FigureCaption(WebElement caption) {
            this.caption = caption;
        }

        public boolean isCaptionDisplayed () {
            return caption.isDisplayed();
        }

        public String getText() {
            return caption.findElement(header).getText();
        }

        public String getLinkText () {
            return caption.findElement(link).getText();
        }
        public String getLink() {
            return caption.findElement(link).getAttribute("href");
        }
    }
}
