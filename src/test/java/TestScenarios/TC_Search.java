package TestScenarios;

import Objects.Search;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class TC_Search extends Test_base {

    //By searchbox = By.xpath("//*[@id=\"twotabsearchtextbox\"]");

    WebElement srchbx;
    SoftAssert softAssert = new SoftAssert();

    Search sss;

    @Test
    public void TC01() throws InterruptedException {


        System.out.println("Begin of TC1");

        sss = new Search(dd);

        srchbx = dd.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));

        srchbx.sendKeys("Dettol");

        srchbx.sendKeys(Keys.ENTER);
        //  sss.srch();

        float number_of_relevant_words = 0;
        for (int i = 1; i < 30; i++) {
            String xpath = "(//span[@class='a-size-base-plus a-color-base'])[" + i + "]";

            WebElement l = dd.findElement(By.xpath(xpath));
            if (l.getText().contains("Dettol")) {
                number_of_relevant_words++;
            }
            //System.out.println(l.getText());

            //  li.add(l.getText());

        }

        float expected_percentage = 0.9f;

        System.out.println(number_of_relevant_words);

        float actual_percentage = number_of_relevant_words / 30;
        System.out.println(actual_percentage);

        softAssert.assertTrue(actual_percentage > expected_percentage);


        softAssert.assertAll();

        System.out.println("End of TC1");


    }

    @Test
    public void TC02() throws InterruptedException {

        srchbx = dd.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));

        srchbx.sendKeys("de");
        dd.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //dd.findElement(By.xpath("(//div[@class='s-suggestion s-suggestion-ellipsis-direction'])[3]")).getText();
        //   dd.findElement(By.xpath("dd"));

        Thread.sleep(6000);
        String s = "";
        for (int i = 1; i < 10; i++) {
            s = dd.findElement(By.xpath("(//div[@class='s-suggestion s-suggestion-ellipsis-direction'])[" + i + "]")).getText();

            System.out.println(s);
            String actual = s.charAt(0) + "" + s.charAt(1);
            System.out.println(actual);
            softAssert.assertTrue(actual.equals("de"));
            softAssert.assertAll();
        }

    }

    @Test
    public void TC03() {

        srchbx = dd.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));

        srchbx.sendKeys("Det");
        srchbx.sendKeys(Keys.ENTER);
        System.out.println("Hello");

        for (int i = 1; i < 10; i++) {
            System.out.println("Begin");

            String xpath = "( //h2[@class='a-size-base-plus a-spacing-none a-color-base a-text-normal'])[" + i + "]";

            WebElement k = dd.findElement(By.xpath(xpath));

            System.out.println(k.getText());
            String txt = k.getText().toLowerCase();
            System.out.println(txt);

            softAssert.assertTrue(txt.contains("det"));

            softAssert.assertAll();
            System.out.println("End");


        }
        //  k.click();

    }

    @Test
    public void TC04() {
        String[] arr = {"Dettol", "laptop", "Mobile"};

        for (int i = 0; i < 3; i++) {

            srchbx = dd.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));
            srchbx.clear();
            srchbx.sendKeys(arr[i]);
            srchbx.sendKeys(Keys.ENTER);
            dd.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
        }


        srchbx = dd.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));

        srchbx.clear();
        srchbx.click();

        for (int i = 1; i <= 3; i++) {
            System.out.println("Begin");

            String xpath1 = "(//div[@class='s-suggestion s-recentSearchDistinct s-suggestion-ellipsis-direction'])[" + i + "]";
            String actual = dd.findElement(By.xpath(xpath1)).getText();
            System.out.println(actual);
            String expected = arr[3 - i].toLowerCase();
            System.out.println(expected);
            softAssert.assertEquals(actual, expected);
            System.out.println("End");
            softAssert.assertAll();
        }

        // dd.navigate().refresh();

    }


}
