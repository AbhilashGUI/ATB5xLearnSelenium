package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Seleniumpg14 {

    @Test(groups = "QA")
    @Description("Verify the buttons automation practice")
    public void Rightclickbutton()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/buttons");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getTitle(),"Button Automation Practice | QA Playground | QA Playground");
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/buttons");

        //<button id="rightClickBtn" data-testid="btn-right-click" class="buttons-module___Eoq3G__practiceBtn buttons-module___Eoq3G__btnRose">Right Click Me</button>

        WebElement Rightclick= driver.findElement(By.id("rightClickBtn"));
        Actions actions=new Actions(driver);
        actions.contextClick(Rightclick).perform();

        //<span id="result-s08" data-testid="result-s08" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Context menu triggered!</span>

        WebElement messagecheck= driver.findElement(By.id("result-s08"));
        Assert.assertTrue(messagecheck.isDisplayed());

        driver.quit();
    }

    @Test(groups = "QA")
    @Description("Verify the same in other browser")
    public void rightclickbutton()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/buttons");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getTitle(),"Button Automation Practice | QA Playground | QA Playground");
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/buttons");

        //<button id="rightClickBtn" data-testid="btn-right-click" class="buttons-module___Eoq3G__practiceBtn buttons-module___Eoq3G__btnRose">Right Click Me</button>

           WebElement rightclickbutton= driver.findElement(By.xpath("//button[@id='rightClickBtn']"));

           Actions actions=new Actions(driver);
           actions.contextClick(rightclickbutton).perform();

        //<span id="result-s08" data-testid="result-s08" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Context menu triggered!</span>

        WebElement messagecheck= driver.findElement(By.xpath("//span[@id='result-s08']"));
        Assert.assertTrue(messagecheck.isDisplayed());
        driver.quit();

    }


    @Test
    @Description("Verify the same in firefox browser")
    public void rightclick()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/buttons");
        driver.manage().window().maximize();

        //<button id="rightClickBtn" data-testid="btn-right-click" class="buttons-module___Eoq3G__practiceBtn buttons-module___Eoq3G__btnRose">Right Click Me</button>
        WebElement rightbutton=driver.findElement(By.id("rightClickBtn"));

        // Scroll button into the visible viewport
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                rightbutton
        );


        Actions actions=new Actions(driver);
        actions.contextClick(rightbutton).perform();

        //<span id="result-s08" data-testid="result-s08" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Context menu triggered!</span>
        WebElement messagecheck=driver.findElement(By.id("result-s08"));
        System.out.println(messagecheck.getText());
        Assert.assertTrue(messagecheck.isDisplayed());
        driver.quit();

    }
}



