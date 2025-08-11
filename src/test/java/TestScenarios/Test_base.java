package TestScenarios;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class Test_base {
    WebDriver dd;

    @BeforeMethod
    public void setupdriver() {
        dd = new ChromeDriver();
        dd.get("https://www.amazon.eg/-/en/ref=nav_logo");
        dd.manage().window().maximize();
    }


    @AfterMethod
    public void close() {
        dd.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        dd.quit();
    }


}
