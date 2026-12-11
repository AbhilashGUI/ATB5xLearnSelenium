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

public class Seleniumpg92 {

    @Test
    @Description("Verify the Tabs and Windows")
    public void WindowPopup()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/tabs-windows");
        driver.manage().window().maximize();

        String Originalwindow=driver.getWindowHandle();
        //<button type="button" id="tw-popup-btn" data-testid="tw-popup-btn" data-popup-url="/practice/tabs-windows" class="inline-flex h-8 w-fit items-center gap-1.5 rounded-md border border-input bg-background px-3 text-xs font-medium shadow-sm transition-colors hover:bg-accent">🪟 Open Popup Window</button>
        WebElement popupbutton=driver.findElement(By.xpath("//button[@data-testid='tw-popup-btn']"));
        popupbutton.click();

        for (String Secondarywindow:driver.getWindowHandles())
        {
            if (!Secondarywindow.equals(Originalwindow))
            {
                driver.switchTo().window(Secondarywindow);
                break;
            }
        }
        Assert.assertTrue(driver.getCurrentUrl().contains("qaplayground"),"Working as expected");
        driver.quit();
    }

    @Test
    @Description("Verify the same scenario in different browser")
    public void windowpopup()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/tabs-windows");
        driver.manage().window().maximize();


        String Originalwindow=driver.getWindowHandle();

        //<button type="button" id="tw-popup-btn" data-testid="tw-popup-btn" data-popup-url="/practice/tabs-windows" class="inline-flex h-8 w-fit items-center gap-1.5 rounded-md border border-input bg-background px-3 text-xs font-medium shadow-sm transition-colors hover:bg-accent">🪟 Open Popup Window</button>

        WebElement popupbutton=driver.findElement(By.id("tw-popup-btn"));
        popupbutton.click();

        for (String Secondarywindow: driver.getWindowHandles())
        {
            if (!Secondarywindow.equals(Originalwindow))
            {
                driver.switchTo().window(Secondarywindow);
                break;
            }
        }

        Assert.assertTrue(driver.getCurrentUrl().contains("qaplayground.com"),"Working as expected");
        driver.quit();
    }



    @Test
    @Description("Verify hint based scenario")
    public void popup()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/tabs-windows");
        driver.manage().window().maximize();

        String mainwindow=driver.getWindowHandle();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        //<button type="button" id="tw-popup-btn" data-testid="tw-popup-btn" data-popup-url="/practice/tabs-windows" class="inline-flex h-8 w-fit items-center gap-1.5 rounded-md border border-input bg-background px-3 text-xs font-medium shadow-sm transition-colors hover:bg-accent">🪟 Open Popup Window</button>

        WebElement popupbutton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='tw-popup-btn']")));
        popupbutton.click();
        
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String popupwindow: driver.getWindowHandles())
        {
            if(!mainwindow.equals(popupwindow))
            {
                driver.switchTo().window(popupwindow);
                break;
            }
        }
        Assert.assertNotEquals(driver.getWindowHandle(),mainwindow,"pop up window was not opened");
        System.out.println("popup url: "+driver.getCurrentUrl());
        System.out.println("pop title: "+driver.getTitle());


        driver.close();

        driver.switchTo().window(mainwindow);

      Assert.assertEquals(driver.getWindowHandles().size(),1,"popup was not closed successfully");

        //<span id="result-s06" data-testid="result-s06" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Popup opened via window.open() → capture with waitForEvent('popup')</span>
        WebElement messagecheck=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-testid='result-s06']")));
        System.out.println(messagecheck.getText());
        Assert.assertTrue(messagecheck.isDisplayed());
        driver.quit();



    }

    }

