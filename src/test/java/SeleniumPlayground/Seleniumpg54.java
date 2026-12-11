package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.xml.IWeaveXml;

import java.time.Duration;

public class Seleniumpg54 {

    @Test
    @Description("Verify the Multi-select")
    public void RemoveATag()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/multi-select");
        driver.manage().window().maximize();

        //<button type="button" aria-label="Remove Java" class="multi-select-module__ep-fQa__tagRemove">×</button>
        WebElement removejava=driver.findElement(By.xpath("//button[@aria-label='Remove Java']"));
        removejava.click();

        //<button type="button" aria-label="Remove Python" class="multi-select-module__ep-fQa__tagRemove">×</button>

        WebElement removepython=driver.findElement(By.xpath("//button[@aria-label='Remove Python']"));
        removepython.click();

        //<button type="button" aria-label="Remove TypeScript" class="multi-select-module__ep-fQa__tagRemove">×</button>

        WebElement removetypescript=driver.findElement(By.xpath("//button[@aria-label='Remove TypeScript']"));
        removetypescript.click();

        //<button type="button" aria-label="Remove JavaScript" class="multi-select-module__ep-fQa__tagRemove">×</button>

        WebElement removejavascript=driver.findElement(By.xpath("//button[@aria-label='Remove JavaScript']"));
        removejavascript.click();

        //<p class="text-[11px] text-muted-foreground italic">All tags removed.</p>

        WebElement confirmtext=driver.findElement(By.xpath("//p[contains(.,'All tags removed')]"));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        //<button type="button" class="inline-flex h-7 w-fit items-center rounded border border-input bg-background px-3 text-xs font-medium transition-colors hover:bg-accent">↺ Reset Tags</button>

        WebElement Resettag=driver.findElement(By.xpath("//button[text()='↺ Reset Tags']"));
        Resettag.click();

        driver.quit();



    }

    @Test
    @Description("Verify the same in firefox browser")
    public void removetag()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/multi-select");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        //<ul class="multi-select-module__ep-fQa__tagList" data-testid="ms-tag-list" aria-label="Selected tags"><li data-testid="ms-tag" data-tag-value="javascript" class="multi-select-module__ep-fQa__tag">JavaScript<button type="button" aria-label="Remove JavaScript" class="multi-select-module__ep-fQa__tagRemove">×</button></li><li data-testid="ms-tag" data-tag-value="typescript" class="multi-select-module__ep-fQa__tag">TypeScript<button type="button" aria-label="Remove TypeScript" class="multi-select-module__ep-fQa__tagRemove">×</button></li><li data-testid="ms-tag" data-tag-value="python" class="multi-select-module__ep-fQa__tag">Python<button type="button" aria-label="Remove Python" class="multi-select-module__ep-fQa__tagRemove">×</button></li><li data-testid="ms-tag" data-tag-value="java" class="multi-select-module__ep-fQa__tag">Java<button type="button" aria-label="Remove Java" class="multi-select-module__ep-fQa__tagRemove">×</button></li></ul>
        WebElement taglist=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@data-testid='ms-tag-list']")));

        //<li data-testid="ms-tag" data-tag-value="java" class="multi-select-module__ep-fQa__tag">Java<button type="button" aria-label="Remove Java" class="multi-select-module__ep-fQa__tagRemove">×</button></li>
        WebElement removejava=taglist.findElement(By.xpath(".//li[@data-tag-value='java']//button"));
        removejava.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(".//li[@data-testid='ms-tag'][data-tag-value='java']")));


        //<li data-testid="ms-tag" data-tag-value="python" class="multi-select-module__ep-fQa__tag">Python<button type="button" aria-label="Remove Python" class="multi-select-module__ep-fQa__tagRemove">×</button></li>
        WebElement removepython=wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//li[@data-tag-value='python']//button")));
        removepython.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(".//li[@data-testid='ms-tag'] [data-tag-value='python']")));

        //<li data-testid="ms-tag" data-tag-value="typescript" class="multi-select-module__ep-fQa__tag">TypeScript<button type="button" aria-label="Remove TypeScript" class="multi-select-module__ep-fQa__tagRemove">×</button></li>
        WebElement removetypescript=wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//li[@data-tag-value='typescript']//button")));
        removetypescript.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(".//li[@data-testid='ms-tag'][@data-tag-value='typescript']")));

        //<li data-testid="ms-tag" data-tag-value="javascript" class="multi-select-module__ep-fQa__tag">JavaScript<button type="button" aria-label="Remove JavaScript" class="multi-select-module__ep-fQa__tagRemove">×</button></li>
        WebElement removejavascript=wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//li[@data-tag-value='javascript']//button")));
        removejavascript.click();

        //<p class="text-[11px] text-muted-foreground italic">All tags removed.</p>
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='All tags removed.']")));

        //<span id="result-s06" data-testid="result-s06" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">"JavaScript" tag removed — 0 remaining</span>
        WebElement message=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-testid='result-s06']")));
        System.out.println(message.getText());
        Assert.assertTrue(message.isDisplayed());
        driver.quit();


    }
}
