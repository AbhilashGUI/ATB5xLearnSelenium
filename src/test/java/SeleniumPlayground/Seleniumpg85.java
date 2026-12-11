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

import java.io.File;
import java.time.Duration;

public class Seleniumpg85 {

    @Test
    @Description("Verify the File Upload")
    public void CustomTriggerbutton()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/file-upload");
        driver.manage().window().maximize();

        //<button type="button" data-testid="fu-custom-btn" class="file-upload-module__y8OjNq__customUploadBtn">📎 Choose File</button>
            WebElement choosefile=driver.findElement(By.xpath("//button[@data-testid='fu-custom-btn']"));



        //<input type="file" style="display:none" aria-hidden="true" tabindex="-1">
        WebElement hiddenfileinput=driver.findElement(By.xpath("//input[@type='file'and @aria-hidden='true']"));
        hiddenfileinput.sendKeys("C:\\Users\\Abhilash Sharma\\OneDrive\\Desktop\\Downloads\\Form8.pdf");


        //<span id="result-s07" data-testid="result-s07" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Hidden input received: "Form8.pdf"</span>
        WebElement messagecheck=driver.findElement(By.xpath("//span[@id='result-s07']"));
        Assert.assertEquals(messagecheck.getText(),"Hidden input received: \"Form8.pdf\"");

        driver.quit();

    }


    @Test
    @Description("Verify the same in different browser")
    public void customtriggerbutton()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/file-upload");
        driver.manage().window().maximize();

        //<button type="button" data-testid="fu-custom-btn" class="file-upload-module__y8OjNq__customUploadBtn">📎 Choose File</button>
        WebElement choosefilebutton=driver.findElement(By.xpath("//button[@data-testid='fu-custom-btn']"));

        //<input type="file" style="display:none" aria-hidden="true" tabindex="-1">
        WebElement hidetheinput=driver.findElement(By.xpath("//input[@style='display:none']"));
        hidetheinput.sendKeys("C:\\Users\\Abhilash Sharma\\OneDrive\\Desktop\\Downloads\\Form8.pdf");



        //<span id="result-s07" data-testid="result-s07" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Hidden input received: "Form8.pdf"</span>
        WebElement messagecheck=driver.findElement(By.id("result-s07"));
        Assert.assertEquals(messagecheck.getText(),"Hidden input received: \"Form8.pdf\"");

        driver.quit();
    }


    @Test
    @Description("Verify the hint based scenario")
    public void custombutton()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/file-upload");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        String filepath="C:\\Users\\Abhilash Sharma\\OneDrive\\Desktop\\Downloads\\Form8.pdf";

        File file=new File(filepath);
        Assert.assertTrue(file.exists(),"file does not exist in the specified path");



        //<div data-testid="fu-hidden-zone" class="file-upload-module__y8OjNq__hiddenZone"><p class="text-[11px] text-muted-foreground">The styled button triggers a visually hidden<!-- --> <code>input[type="file"]</code>. The input has<!-- --> <strong>no</strong> <code>data-testid</code>. Target via:<!-- --> <code>[data-testid="fu-hidden-zone"] input[type="file"]</code>.</p><input type="file" style="display:none" aria-hidden="true" tabindex="-1"><button type="button" data-testid="fu-custom-btn" class="file-upload-module__y8OjNq__customUploadBtn">📎 Choose File</button><div class="file-upload-module__y8OjNq__filenameDisplay"><span class="file-upload-module__y8OjNq__fileListIcon">📄</span><span>Resume_Abhilash.pdf</span></div></div>

        WebElement hiddeninput=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@data-testid='fu-hidden-zone']//input[@type='file']")));
        hiddeninput.sendKeys(filepath);

        //<span class="file-upload-module__y8OjNq__fileListIcon">📄</span>
        //<span>Resume_Abhilash.pdf</span>
        WebElement filename=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@data-testid='fu-hidden-zone']//div[contains(@class,'file')]/span[2]")));

        Assert.assertTrue(filename.isDisplayed());
        System.out.println(filename.getText());
        driver.quit();
    }
    }
