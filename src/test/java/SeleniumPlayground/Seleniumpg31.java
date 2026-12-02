package SeleniumPlayground;

import io.qameta.allure.Description;
import net.bytebuddy.implementation.InvocationHandlerAdapter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Seleniumpg31 {

    @Test(groups = "QA")
    @Description("Verify the links")
    public void BrokenLinks()
    {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/links");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/links");
        Assert.assertEquals(driver.getTitle(),"How to Handle Links in Selenium and Playwright | QA Playground");

        //<a target="_blank" rel="noopener noreferrer" id="link-broken-newtab" data-testid="link-broken-newtab" class="w-fit text-sm text-red-600 underline hover:text-red-800 dark:text-red-400 dark:hover:text-red-300" href="https://the-internet.herokuapp.com/status_codes/500">Broken Link — Opens in New Tab</a>

        WebElement brokenlinkinnewtab=driver.findElement(By.id("link-broken-newtab"));
        brokenlinkinnewtab.click();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(brokenlinkinnewtab.getText());
        driver.quit();

    }

    @Test(groups = "QA")
    @Description("Verfiy the links in different browser")
    public void BrokenLinks2()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/links");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        Assert.assertEquals(driver.getCurrentUrl(),"https://qaplayground.com/practice/links");
        Assert.assertEquals(driver.getTitle(),"How to Handle Links in Selenium and Playwright | QA Playground");

        //<a id="link-broken-same" data-testid="link-broken-same" class="w-fit text-sm text-red-600 underline hover:text-red-800 dark:text-red-400 dark:hover:text-red-300" href="https://the-internet.herokuapp.com/status_codes/500">Broken Link — Same Tab</a>

        WebElement brokenlinksinsametab=driver.findElement(By.xpath("//a[@data-testid='link-broken-same']"));
        brokenlinksinsametab.click();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        driver.quit();
    }

    @Test(groups = "QA")
    @Description("Verify the link in different browser")
    public void BrokenLinks3() throws IOException, InterruptedException {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/links");
        driver.manage().window().maximize();

//<a id="link-broken-same" data-testid="link-broken-same" class="w-fit text-sm text-red-600 underline hover:text-red-800 dark:text-red-400 dark:hover:text-red-300" href="https://the-internet.herokuapp.com/status_codes/500">Broken Link — Same Tab</a>
        WebElement brokenlink=driver.findElement(By.xpath("//a[@data-testid='link-broken-same']"));

        String href=brokenlink.getAttribute("href");
        System.out.println("Broken link url: "+href);

        Assert.assertNotNull(href,"link href should not be null");

        HttpClient httpClient=HttpClient.newHttpClient();

        HttpRequest request= HttpRequest.newBuilder()
                .uri(URI.create(href))
                .GET()
                .build();

        HttpResponse<String> response= httpClient.send(request,HttpResponse.BodyHandlers.ofString());

        int statuscode=response.statusCode();
        System.out.println("HTTP status code:"+statuscode);

        Assert.assertEquals(statuscode,500,"Expected HTTP 500 Internal Server Error");

        driver.quit();
    }
}
