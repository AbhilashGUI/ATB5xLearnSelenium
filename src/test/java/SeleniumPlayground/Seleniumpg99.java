package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Seleniumpg99 {

    @Test
    @Description("Diagnose dynamic iframe structure")
    public void dynamiccontentinframe() {

        WebDriver driver = new FirefoxDriver();

        try {
            driver.get("https://qaplayground.com/practice/iframes");
            driver.manage().window().maximize();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            // Locate dynamic outer iframe
            WebElement outerFrame = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//iframe[@data-testid='iframe-dynamic']")));

            driver.switchTo().frame(outerFrame);

            System.out.println("Switched to dynamic outer iframe");

            // Check whether Inner Frame exists here
            int innerFrameCount = driver.findElements(
                    By.xpath("//iframe[@title='Inner Frame']")
            ).size();

            System.out.println("Inner Frame count: " + innerFrameCount);

            // Check all iframe elements in current context
            int totalFrames = driver.findElements(
                    By.xpath("//iframe")
            ).size();

            System.out.println("Total iframe count: " + totalFrames);

        } finally {
            driver.quit();
        }
    }

   }