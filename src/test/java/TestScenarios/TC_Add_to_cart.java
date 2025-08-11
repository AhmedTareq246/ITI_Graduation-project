package TestScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class TC_Add_to_cart extends Test_base {

    WebElement srchbx;
    SoftAssert softAssert = new SoftAssert();

    public void openitem() {

    }

    @Test
    public void TC01() {

        srchbx = dd.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));

        srchbx.sendKeys("dettol");
        srchbx.sendKeys(Keys.ENTER);

        WebElement item = dd.findElement(By.xpath("(//a[@class='a-link-normal s-line-clamp-4 s-link-style a-text-normal'])[2]"));

        String expected = item.getText();
        System.out.println(expected);
        item.click();

        WebElement add_to_cart = dd.findElement(By.cssSelector("[id='submit.add-to-cart']"));
        add_to_cart.click();
        WebElement cart = dd.findElement(By.cssSelector("[id=nav-cart-count]"));
        cart.click();
        String actual = dd.findElement(By.cssSelector("[class=a-truncate-cut]")).getText();
        System.out.println(actual);

        softAssert.assertTrue(actual.contains(expected));
        softAssert.assertAll();
    }

    @Test
    public void TC02() {


        srchbx = dd.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));

        srchbx.sendKeys("dettol");
        srchbx.sendKeys(Keys.ENTER);

        WebElement item = dd.findElement(By.xpath("(//a[@class='a-link-normal s-line-clamp-4 s-link-style a-text-normal'])[2]"));


        String expected = item.getText();
        System.out.println(expected);

        item.click();
        WebElement quantity = dd.findElement(By.cssSelector("[class=a-dropdown-label]"));

        quantity.click();
        dd.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        WebElement Q3 = dd.findElement(By.id("quantity_3"));
        Q3.click();
        WebElement add_to_cart = dd.findElement(By.cssSelector("[id='submit.add-to-cart']"));
        add_to_cart.click();
        WebElement cart = dd.findElement(By.cssSelector("[id=nav-cart-count]"));
        cart.click();
        String actual = dd.findElement(By.cssSelector("[class=a-truncate-cut]")).getText();
        System.out.println(actual);

        String actual_quantity = dd.findElement(By.cssSelector(" [data-a-selector='value']")).getText();

        System.out.println(actual_quantity);


        softAssert.assertEquals(actual_quantity, "4");
        softAssert.assertTrue(actual.contains(expected));
        softAssert.assertAll();


    }

    @Test
    public void TC03() {

        srchbx = dd.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));

        srchbx.sendKeys("dettol");
        srchbx.sendKeys(Keys.ENTER);

        WebElement item = dd.findElement(By.xpath("(//a[@class='a-link-normal s-line-clamp-4 s-link-style a-text-normal'])[2]"));

        String expected = item.getText();
        System.out.println(expected);
        item.click();

        WebElement add_to_cart = dd.findElement(By.cssSelector("[id='submit.add-to-cart']"));
        add_to_cart.click();
        WebElement cart = dd.findElement(By.cssSelector("[id=nav-cart-count]"));
        cart.click();
        String actual = dd.findElement(By.cssSelector("[class=a-truncate-cut]")).getText();
        System.out.println(actual);

        WebElement trash = dd.findElement(By.xpath("//span[@class='a-icon a-icon-small-trash']"));

        trash.click();
        String actual1 = dd.findElement(By.xpath("//span[@class='a-size-base']")).getText();

        System.out.println(actual1);
        softAssert.assertTrue(actual1.contains("was removed from Shopping Cart"));

        softAssert.assertAll();
    }

}
