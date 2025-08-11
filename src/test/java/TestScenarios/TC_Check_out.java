package TestScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class TC_Check_out extends Test_base {

    WebElement srchbx;
    SoftAssert softAssert = new SoftAssert();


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

        WebElement proceed_to_buy = dd.findElement(By.name("proceedToRetailCheckout"));
        proceed_to_buy.click();

        WebElement w = dd.findElement(By.tagName("h1"));

        String Actual = w.getText();
        System.out.println(w.getText());

        String expected_txt = "Sign in or create account";
        softAssert.assertEquals(Actual, expected_txt);
        softAssert.assertAll();

    }

    @Test
    public void TC02() throws InterruptedException {
        srchbx = dd.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));

        srchbx.sendKeys("dettol");
        srchbx.sendKeys(Keys.ENTER);

        WebElement item = dd.findElement(By.xpath("(//a[@class='a-link-normal s-line-clamp-4 s-link-style a-text-normal'])[2]"));

        String expected = item.getText();
        System.out.println(expected);
        item.click();

        WebElement add_to_cart = dd.findElement(By.cssSelector("[id='submit.add-to-cart']"));
        add_to_cart.click();

        WebElement proceed_to_buy = dd.findElement(By.name("proceedToRetailCheckout"));
        proceed_to_buy.click();

        WebElement txt_bx = dd.findElement(By.name("email"));
        txt_bx.sendKeys("01007487177");

        WebElement continuee = dd.findElement(By.id("continue"));

        continuee.click();

        WebElement psswd = dd.findElement(By.name("password"));
        psswd.sendKeys("Abcd@123");

        WebElement sign_in = dd.findElement(By.id("signInSubmit"));
        sign_in.click();

        Thread.sleep(4000);

        dd.get("https://www.amazon.eg/-/en/ref=nav_logo");

        WebElement btn = dd.findElement(By.xpath(" (//button[@class='nav-flyout-button nav-icon nav-arrow'])[2]"));

        btn.click();
        WebElement address = dd.findElement(By.xpath("(//span[@class='nav-text'])[4]"));
        address.click();

        WebElement add_address = dd.findElement(By.cssSelector("[id=ya-myab-plus-address-icon]"));
        add_address.click();


        WebElement name = dd.findElement(By.cssSelector("[id=address-ui-widgets-enterAddressFullName]"));
        name.sendKeys("Mohamed");

        dd.manage().timeouts().implicitlyWait(Duration.ofSeconds(4000));

        WebElement tel = dd.findElement(By.cssSelector("[type=tel]"));
        tel.sendKeys("01007487177");
        Thread.sleep(4000);

        WebElement street = dd.findElement(By.cssSelector("[id=address-ui-widgets-enterAddressLine1]"));
        street.sendKeys("AbbasElakad");

        dd.manage().timeouts().implicitlyWait(Duration.ofSeconds(4000));


        WebElement building_number = dd.findElement(By.cssSelector("[id=address-ui-widgets-enter-building-name-or-number]"));
        building_number.sendKeys("99");

        dd.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000));

        WebElement city = dd.findElement(By.xpath("//*[@id='address-ui-widgets-enterAddressCity']"));

        Thread.sleep(4000);

        city.sendKeys("Nasr City");

        Thread.sleep(4000);


        WebElement Nearest_landmark = dd.findElement(By.cssSelector("[id=address-ui-widgets-landmark]"));
        Nearest_landmark.sendKeys("City strars");

        Thread.sleep(4000);


        WebElement district = dd.findElement(By.xpath("//*[@id='address-ui-widgets-enterAddressDistrictOrCounty']"));
        //district.click();
        district.sendKeys("Ard El-Golf");
        Thread.sleep(4000);


        // WebElement dist = dd.findElement(By.xpath("//li[@id='address-ui-widgets-autoCompleteResult-1']"));

        dd.manage().timeouts().implicitlyWait(Duration.ofSeconds(8000));


        WebElement type_of_address = dd.findElement(By.xpath("(//input[@type='radio'])[1]"));
        type_of_address.click();

        dd.manage().timeouts().implicitlyWait(Duration.ofSeconds(8000));


        WebElement add_address_btn = dd.findElement(By.cssSelector("[class=a-button-input]"));
        add_address_btn.click();

        Thread.sleep(4000);

        WebElement h4 = dd.findElement(By.tagName("h4"));
        String actual = h4.getText();
        String expected1 = "Address saved";
        softAssert.assertTrue(actual.contains(expected1));
        softAssert.assertAll();


    }


}
