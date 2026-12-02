package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Seleniumpg24 {

    @Test(groups = "QA")
    @Description("Verify the Assert check in edge browser")
    public void AssertChecked()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/radio-checkbox");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getTitle(),"How to Handle Radio Buttons and Checkboxes in Selenium and Playwright | QA Playground");
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/radio-checkbox");

      //<input type="checkbox" id="chk-newsletter" data-testid="chk-newsletter" class="h-4 w-4 cursor-pointer rounded border-gray-300 accent-primary" name="newsletter" checked="">

        WebElement checkassert=driver.findElement(By.id("chk-newsletter"));
        Assert.assertTrue(checkassert.isSelected(),"Check box should be selected initially");

        driver.quit();

    }


    @Test(groups = "QA")
    @Description("Verify the Assert uncheck in chrome browser")
    public void AssertUnchecked()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/radio-checkbox");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getTitle(),"How to Handle Radio Buttons and Checkboxes in Selenium and Playwright | QA Playground");
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/radio-checkbox");

        //<input type="checkbox" id="chk-newsletter" data-testid="chk-newsletter" class="h-4 w-4 cursor-pointer rounded border-gray-300 accent-primary" name="newsletter" checked="">

          WebElement uncheckassert=driver.findElement(By.xpath("//input[@id='chk-newsletter']"));
          uncheckassert.click();
          Assert.assertFalse(uncheckassert.isSelected(),"Checkbox should be unchecked after clicking");
          driver.quit();
    }

    @Test
    @Description("Verify the assert checkanduncheck in Firefox browser")
    public void assertcheckanduncheck()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/radio-checkbox");
        driver.manage().window().maximize();

        //<input id="chk-newsletter" data-testid="chk-newsletter" class="h-4 w-4 cursor-pointer rounded border-gray-300 accent-primary" type="checkbox" checked="" name="newsletter">
        WebElement checkbox=driver.findElement(By.xpath("//input[@data-testid='chk-newsletter']"));

        Assert.assertTrue(checkbox.isSelected(),"Checkbox is pre-selected");

        checkbox.click();

        Assert.assertFalse(checkbox.isSelected(),"checkbox is selected");

        //<span id="result-s04" data-testid="result-s04" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Unchecked (unsubscribed)</span>
        WebElement messagecheck=driver.findElement(By.xpath("//span[@id='result-s04']"));
        System.out.println(messagecheck.getText());
        Assert.assertEquals(messagecheck.getText(),"Unchecked (unsubscribed)");
        driver.quit();
    }


}
