import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class First {


    WebDriver d;

    @Test
    public void login() {
        d = new FirefoxDriver();

    }

}
