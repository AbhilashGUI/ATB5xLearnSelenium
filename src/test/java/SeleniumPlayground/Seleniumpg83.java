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

public class Seleniumpg83 {

    @Test
    @Description("Verify the File Upload")
    public void FileTypeRestriction()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/file-upload");
        driver.manage().window().maximize();

        //<input id="fu-type-input" data-testid="fu-type-input" type="file" accept="image/*" class="file-upload-module__y8OjNq__fileInput">
        WebElement selectedfile=driver.findElement(By.xpath("//input[@id='fu-type-input']"));
        selectedfile.sendKeys("C:\\Users\\Abhilash Sharma\\OneDrive\\Desktop\\Downloads\\Testfile.webp");

        driver.quit();

    }

    @Test
    @Description("Verify the same scenario in different browser")
    public void Restrictionfile()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/file-upload");
        driver.manage().window().maximize();


        //<input id="fu-type-input" data-testid="fu-type-input" type="file" accept="image/*" class="file-upload-module__y8OjNq__fileInput">
        WebElement selectedfile=driver.findElement(By.xpath("//input[@id='fu-type-input']"));
        selectedfile.sendKeys("C:\\Users\\Abhilash Sharma\\OneDrive\\Desktop\\Downloads\\Testfile.txt");

        driver.quit();

    }

    @Test
    @Description("Verify the hint based scenario")
    public void restrictedfile()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/file-upload");
        driver.manage().window().maximize();


        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        String filepath="C:\\Users\\Abhilash Sharma\\OneDrive\\Desktop\\Downloads\\Form8.pdf";
        File file=new File(filepath);
        Assert.assertTrue(file.exists(),"file does not exist at the specified path");

        //<input id="fu-type-input" data-testid="fu-type-input" type="file" accept="image/*" class="file-upload-module__y8OjNq__fileInput">
         WebElement uploadbutton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-testid='fu-type-input' and @accept='image/*']")));
         uploadbutton.sendKeys(filepath);

        //<div data-testid="fu-type-error" role="alert" class="file-upload-module__y8OjNq__errorMsg">⚠ "Form8.pdf" is not an image file. Only image/* is accepted.</div>
        WebElement message=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-testid='fu-type-error']")));
        System.out.println(message.getText());
        driver.quit();

    }



}
