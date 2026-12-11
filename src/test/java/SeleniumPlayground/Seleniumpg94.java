package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Seleniumpg94 {

    @Test
    @Description("Verify the hint based scenario")
    public void dynamictabregistry()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/tabs-windows");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        //<tr data-tab-id="tab-c"><td>Tab C</td><td><code class="text-[11px]">/practice/links</code></td><td><span class="tabs-windows-module__PCTPzW__tabBadge ">Open</span></td><td><button type="button" aria-label="Focus Tab C" class="inline-flex h-7 items-center rounded border border-input bg-background px-2 text-[11px] font-medium transition-colors hover:bg-accent">Focus</button></td></tr>
        WebElement clicktab=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//tr[@data-tab-id='tab-c']//button[normalize-space()='Focus']")));
        clicktab.click();


        //<span id="result-s08" data-testid="result-s08" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Focused: Tab C (/practice/links)</span>
        WebElement messagecheck=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-testid='result-s08']")));
        System.out.println(messagecheck.getText());
         Assert.assertTrue(messagecheck.isDisplayed(),"Message was not displayed");
        driver.quit();

    }
}
