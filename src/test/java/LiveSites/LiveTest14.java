package LiveSites;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LiveTest14 {

    @Test
    @Description("Verify the products added to cart")
    public void addproductstocart()
    {
        WebDriver driver=new EdgeDriver();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://www.ebay.com/");

        //<a _sp="m570.l2620" href="https://signin.ebay.com/ws/eBayISAPI.dll?SignIn&amp;sgfl=gh&amp;ru=https%3A%2F%2Fwww.ebay.com%2F">Sign in</a>
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Sign in']"))).click();

        //<input id="userid" class="textbox__control" type="text" value="" name="userid" data-testid="userid" maxlength="64" autocomplete="username webauthn" data-viewport="{&quot;trackableId&quot;:&quot;01M5YHVZ90Q3MHHSFYPAWWY17G&quot;}">
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userid"))).sendKeys("abhilashvemula.2@outlook.com");

        //<button class="btn btn--fluid btn--large btn--primary" data-ebayui="" type="button" data-testid="signin-continue-btn" id="signin-continue-btn" name="signin-continue-btn" data-viewport="{&quot;trackableId&quot;:&quot;01M5YJ2AK8PE7JKA0Z9B4XV10D&quot;}" data-interactions="[{&quot;eventFamily&quot;:&quot;IDENTITY&quot;,&quot;eventAction&quot;:&quot;ACTN&quot;,&quot;actionKind&quot;:&quot;CLICK&quot;,&quot;flushImmediately&quot;:false,&quot;eventProperty&quot;:{&quot;sid&quot;:&quot;p2487283.m5021.l46828&quot;},&quot;operationId&quot;:&quot;2487283&quot;}]">Continue</button>
        wait.until(ExpectedConditions.elementToBeClickable(By.id("signin-continue-btn"))).click();

        //<input id="pass" class="textbox__control" type="password" value="" name="pass" data-testid="pass" maxlength="64" autocomplete="current-password" aria-label="Password for abhilashvemula.2@outlook.com" data-viewport="{&quot;trackableId&quot;:&quot;01M5YHEZB5P9Q75PNQ3Y0HZ3HQ&quot;}">
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("pass"))).sendKeys("VAS1933@hyd");

        //<button class="btn btn--fluid btn--large btn--primary" data-ebayui="" type="button" id="sgnBt" name="sgnBt" data-testid="sgnBt" data-viewport="{&quot;trackableId&quot;:&quot;01M5YHEZB5RH2YE8KW0H33X5GJ&quot;}" data-interactions="[{&quot;eventFamily&quot;:&quot;IDENTITY&quot;,&quot;eventAction&quot;:&quot;ACTN&quot;,&quot;actionKind&quot;:&quot;CLICK&quot;,&quot;flushImmediately&quot;:false,&quot;operationId&quot;:2487285,&quot;eventProperty&quot;:{&quot;sid&quot;:&quot;p2487285.m5021.l160982&quot;}}]">Sign in</button>
        wait.until(ExpectedConditions.elementToBeClickable(By.id("sgnBt"))).click();

        System.out.println("Logged-In Successfully");


        //<span class="gh-cart__icon"><svg class="icon icon--20" focusable="false" aria-hidden="true"><use href="#icon-cart-20"></use></svg><span aria-label="Your shopping cart contains 2 items" role="img" class="badge badge--circle gh-badge">2</span></span>
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='gh-cart__icon']"))).click();

        System.out.println("Delivery address is saved");

        //<button aria-disabled="false" class="btn btn--primary btn--large" type="button" data-test-id="cta-top" data-track="[{&quot;eventFamily&quot;:&quot;CART&quot;,&quot;eventAction&quot;:&quot;ACTN&quot;,&quot;flushImmediately&quot;:false,&quot;operationId&quot;:&quot;4451299&quot;,&quot;eventProperty&quot;:{&quot;sid&quot;:&quot;p4451299.m152688.l162377&quot;,&quot;actionKind&quot;:&quot;CLICK&quot;,&quot;pge&quot;:4451299,&quot;ebc&quot;:&quot;27483315786&quot;}}]" data-click="{&quot;eventFamily&quot;:&quot;CART&quot;,&quot;eventAction&quot;:&quot;ACTN&quot;,&quot;flushImmediately&quot;:false,&quot;operationId&quot;:&quot;4451299&quot;,&quot;eventProperty&quot;:{&quot;sid&quot;:&quot;p4451299.m152688.l162377&quot;,&quot;actionKind&quot;:&quot;CLICK&quot;,&quot;pge&quot;:4451299,&quot;ebc&quot;:&quot;27483315786&quot;}}">Go to checkout</button>
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-test-id='cta-top' and text()='Go to checkout']"))).click();


        //<a data-test-id="CART_DETAILS_REMOVE_ITEM" role="button" data-track="{&quot;actionName&quot;:&quot;REMOVE_ITEM&quot;}" class="action-item" href="#" aria-label="Remove Vintage Levis Orange Tab 505 Mens Jeans 38x30 USA Made 1996 Fade Grunge 90s">Remove</a>
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@data-test-id='CART_DETAILS_REMOVE_ITEM'])[1]"))).click();

        System.out.println("3 Products are added to cart");
        driver.quit();

    }

    @Test
    @Description("Verify the deleteproducts")
    public void removeproductsfromcart()
    {
        WebDriver driver=new EdgeDriver();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://www.ebay.com/");

        //<a _sp="m570.l2620" href="https://signin.ebay.com/ws/eBayISAPI.dll?SignIn&amp;sgfl=gh&amp;ru=https%3A%2F%2Fwww.ebay.com%2F">Sign in</a>
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Sign in']"))).click();

        //<input id="userid" class="textbox__control" type="text" value="" name="userid" data-testid="userid" maxlength="64" autocomplete="username webauthn" data-viewport="{&quot;trackableId&quot;:&quot;01M5YHVZ90Q3MHHSFYPAWWY17G&quot;}">
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userid"))).sendKeys("abhilashvemula.2@outlook.com");

        //<button class="btn btn--fluid btn--large btn--primary" data-ebayui="" type="button" data-testid="signin-continue-btn" id="signin-continue-btn" name="signin-continue-btn" data-viewport="{&quot;trackableId&quot;:&quot;01M5YJ2AK8PE7JKA0Z9B4XV10D&quot;}" data-interactions="[{&quot;eventFamily&quot;:&quot;IDENTITY&quot;,&quot;eventAction&quot;:&quot;ACTN&quot;,&quot;actionKind&quot;:&quot;CLICK&quot;,&quot;flushImmediately&quot;:false,&quot;eventProperty&quot;:{&quot;sid&quot;:&quot;p2487283.m5021.l46828&quot;},&quot;operationId&quot;:&quot;2487283&quot;}]">Continue</button>
        wait.until(ExpectedConditions.elementToBeClickable(By.id("signin-continue-btn"))).click();

        //<input id="pass" class="textbox__control" type="password" value="" name="pass" data-testid="pass" maxlength="64" autocomplete="current-password" aria-label="Password for abhilashvemula.2@outlook.com" data-viewport="{&quot;trackableId&quot;:&quot;01M5YHEZB5P9Q75PNQ3Y0HZ3HQ&quot;}">
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("pass"))).sendKeys("VAS1933@hyd");

        //<button class="btn btn--fluid btn--large btn--primary" data-ebayui="" type="button" id="sgnBt" name="sgnBt" data-testid="sgnBt" data-viewport="{&quot;trackableId&quot;:&quot;01M5YHEZB5RH2YE8KW0H33X5GJ&quot;}" data-interactions="[{&quot;eventFamily&quot;:&quot;IDENTITY&quot;,&quot;eventAction&quot;:&quot;ACTN&quot;,&quot;actionKind&quot;:&quot;CLICK&quot;,&quot;flushImmediately&quot;:false,&quot;operationId&quot;:2487285,&quot;eventProperty&quot;:{&quot;sid&quot;:&quot;p2487285.m5021.l160982&quot;}}]">Sign in</button>
        wait.until(ExpectedConditions.elementToBeClickable(By.id("sgnBt"))).click();

        System.out.println("Logged-In Successfully");

        //<span class="gh-cart__icon"><svg class="icon icon--20" focusable="false" aria-hidden="true"><use href="#icon-cart-20"></use></svg><span aria-label="Your shopping cart contains 2 items" role="img" class="badge badge--circle gh-badge">2</span></span>
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='gh-cart__icon']"))).click();

        //<button type="button" class="number-input__delete icon-btn icon-btn--small icon-btn--transparent" aria-label="Remove - Vintage 90s Coach black satchel shoulder bag"><svg class="icon icon--24" xmlns="http://www.w3.org/2000/svg" focusable="false" aria-hidden="true"><use xlink:href="#icon-delete-24"></use></svg></button>
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='number-input__delete icon-btn icon-btn--small icon-btn--transparent']"))).click();

        System.out.println("Your cart is empty");

        driver.quit();

    }



}
