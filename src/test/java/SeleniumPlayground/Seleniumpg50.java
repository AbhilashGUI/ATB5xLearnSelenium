package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.security.Key;
import java.time.Duration;
import java.util.List;

public class Seleniumpg50 {


    @Test
    @Description("Verify the Multi-select")
    public void SelectMultipleOptions() {
        WebDriver driver = new EdgeDriver();
        driver.get("https://qaplayground.com/practice/multi-select");
        driver.manage().window().maximize();

        //<select multiple="" id="ms-native-select" data-testid="ms-native-select" size="4" class="multi-select-module__ep-fQa__nativeSelect"><option value="playwright">Playwright</option><option value="cypress">Cypress</option><option value="selenium">Selenium</option><option value="webdriverio">WebdriverIO</option></select>

        Select selectmulti = new Select(driver.findElement(By.xpath("//select[@multiple='']")));
        selectmulti.selectByValue("playwright");
        selectmulti.selectByValue("selenium");


        List<WebElement> selectedoptions = selectmulti.getAllSelectedOptions();
        Assert.assertEquals(selectedoptions.get(0).getText(), "Playwright");
        Assert.assertEquals(selectedoptions.get(1).getText(), "Selenium");

    }

    @Test
    @Description("Verify the other elements in chrome browser")
    public void selectmultipleoptions() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://qaplayground.com/practice/multi-select");
        driver.manage().window().maximize();

        //<select multiple="" id="ms-native-select" data-testid="ms-native-select" size="4" class="multi-select-module__ep-fQa__nativeSelect"><option value="playwright">Playwright</option><option value="cypress">Cypress</option><option value="selenium">Selenium</option><option value="webdriverio">WebdriverIO</option></select>

        Select selectrest = new Select(driver.findElement(By.xpath("//select[@multiple='']")));
        selectrest.selectByValue("cypress");
        selectrest.selectByValue("webdriverio");

        List<WebElement> selectedvalues = selectrest.getAllSelectedOptions();
        Assert.assertEquals(selectedvalues.get(0).getText(), "Cypress");
        Assert.assertEquals(selectedvalues.get(1).getText(), "WebdriverIO");

        driver.quit();


    }

    @Test
    @Description("Verify the same in the firefox browser")
    public void multiselect() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/multi-select");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //<select multiple="" id="ms-native-select" data-testid="ms-native-select" size="4" class="multi-select-module__ep-fQa__nativeSelect"><option value="playwright">Playwright</option><option value="cypress">Cypress</option><option value="selenium">Selenium</option><option value="webdriverio">WebdriverIO</option></select>

        Select selectmulti = new Select(driver.findElement(By.xpath("//select[@multiple='']")));

        selectmulti.selectByValue("playwright");
        Actions actions=new Actions(driver);
        actions.keyDown(Keys.CONTROL).perform();//hold
        selectmulti.selectByValue("selenium");
        actions.keyUp(Keys.CONTROL).perform();//release

        List<WebElement> selectedoptions=selectmulti.getAllSelectedOptions();

        Assert.assertEquals(selectedoptions.size(),2);
        Assert.assertEquals(selectedoptions.get(0).getAttribute("value"),"playwright");
        Assert.assertEquals(selectedoptions.get(1).getAttribute("value"),"selenium");

        //<span id="result-s02" data-testid="result-s02" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Playwright, Selenium selected</span>

       WebElement message=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result-s02")));

       System.out.println(message.getText());

       Assert.assertEquals(message.getText(),"Playwright, Selenium selected");
       driver.quit();
    }
}