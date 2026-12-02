package SeleniumPlayground;

import io.qameta.allure.Description;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;


public class Seleniumpg37 {

    @Test(groups = "QA")
    @Description("Verify the Modal window automation practice")
    public void ModalFromRepeatedCard() {
        WebDriver driver = new EdgeDriver();
        driver.get("https://qaplayground.com/practice/modals");
        driver.manage().window().maximize();
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        Assert.assertEquals(driver.getCurrentUrl(), "https://qaplayground.com/practice/modals");
        Assert.assertEquals(driver.getTitle(), "How to Automate Modal Windows in Selenium and Playwright | QA Playground");


        //<button class="modals-module__uJEcWG__cardBtn" data-testid="btn-open-course">Details</button>

        WebElement wrongbutton = driver.findElement(By.xpath("//button[text()='Details']"));
        wrongbutton.click();

        //<span id="result-s02" data-testid="result-s02" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Wrong card clicked</span>

        WebElement messagecheck = driver.findElement(By.xpath("//span[@id='result-s02']"));
        Assert.assertEquals(messagecheck.getText(), "Wrong card clicked");

        driver.quit();
    }



    @Test
    @Description("Verify the same in chrome browser")
    public void modalfromrepeatedcard()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/modals");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

       //<article class="modals-module__uJEcWG__card" data-testid="card-course"><h4 class="text-sm font-semibold">Advanced Locators</h4><p class="mb-3 text-xs text-gray-500">Hard course</p><button class="modals-module__uJEcWG__cardBtn" data-testid="btn-open-course">Details</button></article>
        List<WebElement> coursecards=driver.findElements(By.xpath("//article[@data-testid='card-course']"));
        WebElement requiredcard=null;

        for(WebElement card: coursecards)
        {
            if (card.getText().contains("Advanced Locators"))
            {
                requiredcard =card;
                break;
            }
        }
        Assert.assertNotNull(requiredcard,"Required course card was not found");

//<button class="modals-module__uJEcWG__cardBtn" data-testid="btn-open-course">Details</button>
        WebElement openbutton=requiredcard.findElement(By.xpath(".//button[@data-testid='btn-open-course']"));
        openbutton.click();

        //<div class="modals-module__uJEcWG__modalContent" role="dialog" data-testid="modal-card"><h3 class="mb-2 text-lg font-semibold">Advanced Locators</h3><p class="mb-6 text-sm text-gray-600">Course details go here...</p><div class="flex justify-end gap-2"><button data-testid="btn-close-course" class="h-9 rounded bg-gray-200 px-4 text-sm font-medium text-gray-900 hover:bg-gray-300">Close</button></div></div>
        WebElement modal=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-testid='modal-card']")));

        Assert.assertTrue(modal.isDisplayed(),"Course modal should be displayed");

        //<button data-testid="btn-close-course" class="h-9 rounded bg-gray-200 px-4 text-sm font-medium text-gray-900 hover:bg-gray-300">Close</button>
        WebElement closebutton=driver.findElement(By.xpath("//button[@data-testid='btn-close-course']"));
        closebutton.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@data-testid='modal-card']")));
        driver.quit();

    }
    }