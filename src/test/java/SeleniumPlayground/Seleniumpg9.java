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

public class Seleniumpg9 {


    @Test(groups = "QA")
    @Description("Verify the buttons automation practice")
    public void GetButtonColor() throws InterruptedException {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/buttons");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/buttons");
        Assert.assertEquals(driver.getTitle(),"Button Automation Practice | QA Playground | QA Playground");

        //<button id="colorBtn" data-testid="btn-get-color" class="buttons-module___Eoq3G__practiceBtn buttons-module___Eoq3G__btnViolet">Find my color?</button>

        Thread.sleep(2000);
        WebElement findcolorbutton=driver.findElement(By.id("colorBtn"));
        findcolorbutton.click();

        //<span id="result-s03" data-testid="result-s03" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Background: rgb(237, 233, 254)</span>
        WebElement colorspec=driver.findElement(By.tagName("span"));
        Assert.assertTrue(colorspec.isDisplayed());
        //driver.quit();
    }

    @Test(groups = "QA")
    @Description("Verify the same in chrome browser")
    public void getbuttoncolor() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/buttons");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/buttons");
        Assert.assertEquals(driver.getTitle(),"Button Automation Practice | QA Playground | QA Playground");

        //<button id="colorBtn" data-testid="btn-get-color" class="buttons-module___Eoq3G__practiceBtn buttons-module___Eoq3G__btnViolet">Find my color?</button>
        Thread.sleep(2000);
        WebElement findcolorbutton= driver.findElement(By.xpath("//button[@id='colorBtn']"));
        findcolorbutton.click();

        //<span id="result-s03" data-testid="result-s03" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Background: rgb(237, 233, 254)</span>
         WebElement colorspec=driver.findElement(By.xpath("//span[@id='result-s03']"));
         Assert.assertTrue(colorspec.isDisplayed());

        driver.quit();
    }


    @Test
    @Description("Verify the same in firefox browser")
    public void colorcheck()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/buttons");
        driver.manage().window().maximize();

        //<button id="colorBtn" data-testid="btn-get-color" class="buttons-module___Eoq3G__practiceBtn buttons-module___Eoq3G__btnViolet">Find my color?</button>
        WebElement findcolor=driver.findElement(By.id("colorBtn"));

        String backgroundcolor=findcolor.getCssValue("background-color");
        System.out.println("Background color" +backgroundcolor);
        findcolor.click();

        //<span id="result-s03" data-testid="result-s03" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Background: rgb(237, 233, 254)</span>
        WebElement result=driver.findElement(By.xpath("//span[@data-testid='result-s03']"));

        System.out.println(result.getText());
        driver.quit();
    }
}
