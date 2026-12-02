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

public class Seleniumpg25 {

    @Test(groups = "QA")
    @Description("Verify Radioboxes and checkboxes")
    public void  DisabledControls()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/radio-checkbox");
        driver.manage().window().maximize();
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/radio-checkbox");
        Assert.assertEquals(driver.getTitle(),"How to Handle Radio Buttons and Checkboxes in Selenium and Playwright | QA Playground");

        //<button type="button" class="mt-1 inline-flex h-8 w-fit items-center justify-center rounded-md border border-input bg-background px-3 text-xs font-medium transition-colors hover:bg-accent">Assert disabled state</button>

        WebElement button=driver.findElement(By.xpath("//button[@type='button']"));
        Assert.assertTrue(button.isEnabled(),"Checkboxes are disabled");
        driver.quit();
    }

    @Test
    @Description("Verify the disabled controls in chrome browser")
    public void disabledcontrols()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/radio-checkbox");
        driver.manage().window().maximize();

        //<input id="chk-disabled" data-testid="chk-disabled" disabled="" class="h-4 w-4 cursor-not-allowed rounded border-gray-300 accent-primary opacity-50" type="checkbox" name="disabled_pref">
        WebElement disablecheck1=driver.findElement(By.xpath("//input[@data-testid='chk-disabled']"));
        Assert.assertFalse(disablecheck1.isEnabled());
        //<input id="radio-disabled" data-testid="radio-disabled" disabled="" class="h-4 w-4 cursor-not-allowed accent-primary opacity-50" type="radio" value="locked" name="disabled_radio_group">
        WebElement disablecheck2=driver.findElement(By.xpath("//input[@data-testid='radio-disabled']"));
        Assert.assertFalse(disablecheck2.isEnabled());

        //<button type="button" class="mt-1 inline-flex h-8 w-fit items-center justify-center rounded-md border border-input bg-background px-3 text-xs font-medium transition-colors hover:bg-accent">Assert disabled state</button>
        WebElement button=driver.findElement(By.xpath("//button[text()='Assert disabled state']"));
        button.click();

        //<span id="result-s05" data-testid="result-s05" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Both controls confirmed disabled</span>
        WebElement messagecheck=driver.findElement(By.id("result-s05"));
        System.out.println(messagecheck.getText());
        Assert.assertEquals(messagecheck.getText(),"Both controls confirmed disabled");
        driver.quit();
    }
}
