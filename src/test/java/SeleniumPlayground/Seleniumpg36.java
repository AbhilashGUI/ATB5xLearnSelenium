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

public class Seleniumpg36 {

    @Test(groups = "QA")
    @Description("Verify the Modal windows Automation practice")
    public void SimpleModal()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/modals");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getTitle(),"How to Automate Modal Windows in Selenium and Playwright | QA Playground");
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/modals");


        //<button class="flex h-9 items-center justify-center rounded-md bg-blue-600 px-4 text-sm font-medium text-white hover:bg-blue-700" data-testid="btn-open-simple-modal">Open Simple Modal</button>

        WebElement openmodalbutton=driver.findElement(By.xpath("//button[text()='Open Simple Modal']"));
        openmodalbutton.click();


        Assert.assertTrue(openmodalbutton.isDisplayed(),"Modal should be displayed");

        //<button data-testid="btn-confirm-simple-modal" class="h-9 rounded bg-blue-600 px-4 text-sm font-medium text-white hover:bg-blue-700">Confirm</button>

        WebElement confirmbutton=driver.findElement(By.xpath("//button[@data-testid='btn-confirm-simple-modal']"));
        confirmbutton.click();
        driver.quit();

    }

    @Test(groups = "QA")
    @Description("Verify the same in chrome browser")
    public void simplemodal()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/modals");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getTitle(),"How to Automate Modal Windows in Selenium and Playwright | QA Playground");
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/modals");


        //<button class="flex h-9 items-center justify-center rounded-md bg-blue-600 px-4 text-sm font-medium text-white hover:bg-blue-700" data-testid="btn-open-simple-modal">Open Simple Modal</button>

        WebElement openmodalbutton=driver.findElement(By.xpath("//button[text()='Open Simple Modal']"));
        openmodalbutton.click();
        Assert.assertTrue(openmodalbutton.isDisplayed(),"Modal should be opened");

        //<button data-testid="btn-confirm-simple-modal" class="h-9 rounded bg-blue-600 px-4 text-sm font-medium text-white hover:bg-blue-700">Confirm</button>

        WebElement confirmbutton=driver.findElement(By.xpath("//button[@data-testid='btn-confirm-simple-modal']"));
        confirmbutton.click();
        Assert.assertTrue(openmodalbutton.isDisplayed(),"Modal should be closed");

        //<span id="result-s01" data-testid="result-s01" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Closed</span>

        WebElement messagecheck=driver.findElement(By.xpath("//span[@id='result-s01']"));
        Assert.assertEquals(messagecheck.getText(),"Closed");

        driver.quit();


    }

    @Test
    @Description("Verify the same in firefox browser")
    public void openmodal()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/modals");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        //<button class="flex h-9 items-center justify-center rounded-md bg-blue-600 px-4 text-sm font-medium text-white hover:bg-blue-700" data-testid="btn-open-simple-modal">Open Simple Modal</button>

        WebElement openmodal=driver.findElement(By.xpath("//button[@data-testid='btn-open-simple-modal']"));
        openmodal.click();

        //<div class="modals-module__uJEcWG__modalContent" role="dialog" data-testid="modal-simple"><div class="mb-4 flex items-center justify-between"><h3 class="text-lg font-semibold">Simple Modal</h3><button data-testid="btn-close-simple-modal" class="rounded p-1 hover:bg-gray-100" aria-label="Close modal"><svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="lucide lucide-x" aria-hidden="true"><path d="M18 6 6 18"></path><path d="m6 6 12 12"></path></svg></button></div><p class="mb-6 text-sm text-gray-600">This is a beginner-friendly modal with stable locators.</p><div class="flex justify-end"><button data-testid="btn-confirm-simple-modal" class="h-9 rounded bg-blue-600 px-4 text-sm font-medium text-white hover:bg-blue-700">Confirm</button></div></div>
        WebElement modal=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-testid='modal-simple']")));
        Assert.assertTrue(modal.isDisplayed(),"Simple modal is displayed");

        //<button data-testid="btn-close-simple-modal" class="rounded p-1 hover:bg-gray-100" aria-label="Close modal"><svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="lucide lucide-x" aria-hidden="true"><path d="M18 6 6 18"></path><path d="m6 6 12 12"></path></svg></button>

        WebElement closemodal=driver.findElement(By.xpath("//button[@data-testid='btn-close-simple-modal']"));
        closemodal.click();

        //<div class="modals-module__uJEcWG__modalContent" role="dialog" data-testid="modal-simple"><div class="mb-4 flex items-center justify-between"><h3 class="text-lg font-semibold">Simple Modal</h3><button data-testid="btn-close-simple-modal" class="rounded p-1 hover:bg-gray-100" aria-label="Close modal"><svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="lucide lucide-x" aria-hidden="true"><path d="M18 6 6 18"></path><path d="m6 6 12 12"></path></svg></button></div><p class="mb-6 text-sm text-gray-600">This is a beginner-friendly modal with stable locators.</p><div class="flex justify-end"><button data-testid="btn-confirm-simple-modal" class="h-9 rounded bg-blue-600 px-4 text-sm font-medium text-white hover:bg-blue-700">Confirm</button></div></div>

       wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@data-testid='modal-simple']")));
       System.out.println("Modal closed successfully");
       driver.quit();


    }

}
