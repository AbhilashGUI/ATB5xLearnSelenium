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
import org.testng.xml.IWeaveXml;

import java.io.File;
import java.time.Duration;

public class Seleniumpg82 {

    @Test
    @Description("Verify the Form Upload")
    public void DragandDropUploadZone()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/file-upload");
        driver.manage().window().maximize();

        //<input data-testid="fu-drop-input" type="file" class="file-upload-module__y8OjNq__dropZoneHidden" tabindex="-1">
        WebElement Dragafile= driver.findElement(By.xpath("//input[@data-testid='fu-drop-input']"));
        Dragafile.sendKeys("C:\\Users\\Abhilash Sharma\\OneDrive\\Desktop\\Downloads\\Testfile.txt");

        driver.quit();
    }


@Test
@Description("Verify the same scenario in different browser")
public void draganddropfile()
{
    WebDriver driver=new ChromeDriver();
    driver.get("https://qaplayground.com/practice/file-upload");
    driver.manage().window().maximize();

    //<input data-testid="fu-drop-input" type="file" class="file-upload-module__y8OjNq__dropZoneHidden" tabindex="-1">
    WebElement draganddrop=driver.findElement(By.xpath("//input[@data-testid='fu-drop-input']"));
    draganddrop.sendKeys("C:\\Users\\Abhilash Sharma\\OneDrive\\Desktop\\Downloads\\Testfile.webp");

    //<span id="result-s04" data-testid="result-s04" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Selected via input: "Testfile.webp"</span>
    WebElement messagecheck= driver.findElement(By.xpath("//span[@id='result-s04']"));
    Assert.assertEquals(messagecheck.getText(),"Selected via input: \"Testfile.webp\"");

    driver.quit();
}


    @Test
    @Description("Verify the hint based scenario")
    public void dragandropafile()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/file-upload");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        String filepath="C:\\Users\\Abhilash Sharma\\OneDrive\\Desktop\\Downloads\\Testfile.webp";

        File file=new File(filepath);
        Assert.assertTrue(file.exists(),"file does not exists at the specified path");

      //<div data-testid="fu-drop-zone" class="file-upload-module__y8OjNq__dropZone "><input data-testid="fu-drop-input" type="file" class="file-upload-module__y8OjNq__dropZoneHidden" tabindex="-1"><span class="file-upload-module__y8OjNq__dropIcon">📂</span><span class="file-upload-module__y8OjNq__dropLabel">Drag &amp; drop a file here</span><span class="file-upload-module__y8OjNq__dropSub">or click to browse · hidden input inside zone</span></div>
        WebElement draganddropclick=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@data-testid='fu-drop-zone']//input[@type='file']")));
        draganddropclick.sendKeys(filepath);

        //<span id="result-s04" data-testid="result-s04" class="flex min-h-8 min-w-[220px] flex-1 items-center rounded-[6px] border px-2.5 py-1.5 font-[family-name:var(--font-ibm-plex-mono)] text-[12.5px] transition-colors max-sm:min-w-full border-[color-mix(in_srgb,var(--success)_25%,transparent)] bg-[color-mix(in_srgb,var(--success)_8%,transparent)] text-[var(--success-readable)]">Selected via input: "Resume_Abhilash.pdf"</span>
        WebElement result=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-testid='result-s04']")));
        String message=result.getText();
        Assert.assertTrue(message.contains("Testfile.webp"),"Testfile.webp is not displayed in the result message");
        System.out.println("Message: "+message);
        driver.quit();
    }

}
