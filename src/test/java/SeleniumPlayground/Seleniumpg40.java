package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Seleniumpg40 {

    @Test(groups = "QA")
    @Description("Verify the Modal window automation practice")
    public void opendynamicmodal() {
        WebDriver driver = new EdgeDriver();
        driver.get("https://qaplayground.com/practice/modals");
        driver.manage().window().maximize();


        //<button class="flex h-9 items-center justify-center rounded-md bg-purple-600 px-4 text-sm font-medium text-white hover:bg-purple-700" data-testid="btn-open-dynamic-modal">Open Dynamic Modal</button>
        WebElement button = driver.findElement(By.xpath("//button[@data-testid='btn-open-dynamic-modal']"));
        button.click();

        //<button id="confirm-modal-2003" class="h-9 rounded bg-purple-600 px-4 text-sm font-medium text-white hover:bg-purple-700">Confirm Action</button>
        WebElement confirmbutton = driver.findElement(By.xpath("//button[contains(@id,'confirm-modal-')]"));
        confirmbutton.click();

        System.out.println("Confirm action button clicked successfully");

        //<span id="result-s03" data-testid="result-s03" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Confirmed</span>
        WebElement message = driver.findElement(By.xpath("//span[@data-testid='result-s03']"));
        System.out.println(message.getText());
        Assert.assertEquals(message.getText(), "Confirmed");
        driver.quit();


    }

    @Test
    @Description("Verify the open challange modal in chrome browser")
    public void openmodalchallenge()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/modals");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        //<button class="flex h-9 items-center justify-center rounded-md border border-gray-300 bg-white px-4 text-sm font-medium text-gray-700 shadow-sm hover:bg-gray-50" data-testid="btn-open-challenge-modal">Open Challenge Modal</button>

        WebElement openmodal=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='btn-open-challenge-modal']")));
        openmodal.click();


        //<button aria-label="Accept terms" class="h-9 rounded bg-black px-4 text-sm font-medium text-white hover:bg-gray-800">Accept</button>
        //<div class="modals-module__uJEcWG__modalContent" role="dialog" aria-labelledby="challenge-modal-title"><h3 id="challenge-modal-title" class="mb-4 text-lg font-semibold">Terms of Service</h3><p class="mb-6 text-sm text-gray-600">Please accept the terms. The buttons lack test ids! Use ARIA or text content.</p><div class="flex justify-end gap-2"><button aria-label="Decline terms" class="h-9 rounded bg-gray-200 px-4 text-sm font-medium text-gray-900 hover:bg-gray-300">Decline</button><button aria-label="Accept terms" class="h-9 rounded bg-black px-4 text-sm font-medium text-white hover:bg-gray-800">Accept</button></div></div>

        WebElement accept=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='dialog']//button[normalize-space()='Accept']")));
        accept.click();

        //<span id="result-s04" data-testid="result-s04" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Accepted</span>
             WebElement result=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result-s04")));
             System.out.println(result.getText());
             Assert.assertEquals(result.getText(),"Accepted");
             driver.quit();
    }
}