package SeleniumPlayground;

import io.qameta.allure.Description;
import org.apache.commons.math3.analysis.function.Exp;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Seleniumpg90 {

    @Test
    @Description("Verify the Table and Window")
    public void AssertNewTabUrlAndTitle()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/tabs-windows");
        driver.manage().window().maximize();

        String Mainwindow=driver.getWindowHandle();


        //<a id="tw-assert-tab-btn" data-testid="tw-assert-tab-btn" href="/" target="_blank" rel="noopener noreferrer" data-expected-url-contains="qaplayground" data-expected-title-contains="QA" class="inline-flex h-8 w-fit items-center gap-1.5 rounded-md border border-input bg-background px-3 text-xs font-medium shadow-sm transition-colors hover:bg-accent">↗ Open &amp; Assert URL + Title</a>
        WebElement openurlbutton=driver.findElement(By.id("tw-assert-tab-btn"));
        openurlbutton.click();
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());

        Assert.assertEquals("https://qaplayground.com/practice/tabs-windows",driver.getCurrentUrl());
        Assert.assertEquals("How to Handle Tabs and Windows in Selenium and Playwright | QA Playground",driver.getTitle());

        driver.quit();
    }



    @Test
    @Description("Verify the hint based scenario")
    public void openandasserturl()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/tabs-windows");
        driver.manage().window().maximize();


        String originalwindow=driver.getWindowHandle();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        //<a id="tw-assert-tab-btn" data-testid="tw-assert-tab-btn" href="/" target="_blank" rel="noopener noreferrer" data-expected-url-contains="qaplayground" data-expected-title-contains="QA" class="inline-flex h-8 w-fit items-center gap-1.5 rounded-md border border-input bg-background px-3 text-xs font-medium shadow-sm transition-colors hover:bg-accent">↗ Open &amp; Assert URL + Title</a>
        WebElement openandassert=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-testid='tw-assert-tab-btn']")));
        openandassert.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        String newwindow="";
        for (String window:driver.getWindowHandles())
        {
            if (!window.equals(originalwindow))
            {
                newwindow=window;
                driver.switchTo().window(newwindow);
                break;
            }
        }
        // Wait until the new page has loaded
        wait.until(d -> ((JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));

        String actualurl=driver.getCurrentUrl();
        System.out.println("New tab url: "+ actualurl);

        Assert.assertEquals(actualurl,"https://qaplayground.com/", "New tab url does not match expected url");

        String actualtitle=driver.getTitle();
        System.out.println("New tab title: "+actualtitle);

        Assert.assertTrue(actualtitle.contains("QA Playground"));
        driver.quit();



    }
}
