package Objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Page_base {
    protected WebDriver d;

    Page_base(WebDriver driver) {
        PageFactory.initElements(d, this);
        this.d = driver;
    }
}
