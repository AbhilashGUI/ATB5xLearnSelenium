package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Seleniumpg98 {

    @Test
    @Description("Verify the hint based scenario")
    public void Nestediframes()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/iframes");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        //data-testid="iframe-outer"
        WebElement outerframe=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@data-testid='iframe-outer']")));
        driver.switchTo().frame(outerframe);

       //iframe[title="Inner Frame"]
        WebElement inneframe=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@title='Inner Frame']")));
        driver.switchTo().frame(inneframe);

//data-testid='iframe-inner-input']
        WebElement input=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@data-testid='iframe-inner-input']")));
        input.sendKeys("secret");

        driver.switchTo().parentFrame();

        System.out.println("Successfully returned to the outer iframe");

        driver.switchTo().defaultContent();
        driver.quit();

    }
    }

