package Objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Search extends Page_base {

    @FindBy(xpath = "//*[@id='twotabsearchtextbox']")
    WebElement srchbx;

    public Search(WebDriver driver) {
        super(driver);

    }

    public void srch() throws InterruptedException {
        System.out.println("Begin of TC1 objects");
        Thread.sleep(3000);
        srchbx.sendKeys("txt");
        // srchbx.sendKeys(Keys.ENTER);
        System.out.println("End of TC1 objects");

    }


}
