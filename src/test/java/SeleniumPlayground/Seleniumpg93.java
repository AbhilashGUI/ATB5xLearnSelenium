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

public class Seleniumpg93 {

    @Test
    @Description("Verify the hint based scenario")
    public void siblingtabbuttons()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/tabs-windows");
        driver.manage().window().maximize();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        String originalwindow=driver.getWindowHandle();

        //<div data-testid="tw-sibling-panel" class="tabs-windows-module__PCTPzW__siblingPanel"><p class="tabs-windows-module__PCTPzW__siblingPanelLabel">Tab Launcher Panel</p><button type="button" aria-label="Open Tab A" class="inline-flex h-8 w-fit items-center gap-1.5 rounded-md border border-input bg-background px-3 text-xs font-medium transition-colors hover:bg-accent">↗ Open Tab A</button><button type="button" aria-label="Open Tab B" class="inline-flex h-8 w-fit items-center gap-1.5 rounded-md border border-input bg-background px-3 text-xs font-medium transition-colors hover:bg-accent">↗ Open Tab B</button><button type="button" aria-label="Open Tab C" class="inline-flex h-8 w-fit items-center gap-1.5 rounded-md border border-input bg-background px-3 text-xs font-medium transition-colors hover:bg-accent">↗ Open Tab C</button></div>
        WebElement panel=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-testid='tw-sibling-panel']//button[normalize-space()='↗ Open Tab B']")));
        panel.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));


        for (String newtab:driver.getWindowHandles())
        {
            if (!newtab.equals(originalwindow))
            {
                driver.switchTo().window(newtab);
                break;
            }
        }
        Assert.assertNotEquals(driver.getWindowHandles(),originalwindow,"New tab was not opened");

        driver.close();
        driver.switchTo().window(originalwindow);

        //<span id="result-s07" data-testid="result-s07" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Open Tab B opened via sibling locator</span>
        WebElement result=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-testid='result-s07']")));
        String message= result.getText();
        Assert.assertEquals(message,"Open Tab B opened via sibling locator");
        driver.quit();
    }
}
