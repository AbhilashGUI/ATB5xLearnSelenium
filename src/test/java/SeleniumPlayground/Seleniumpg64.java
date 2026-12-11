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

public class Seleniumpg64 {


    @Test
    @Description("Verify the Form Automation Practice")
    public void Personaldetailsform() throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.get("https://qaplayground.com/practice/forms");
        driver.manage().window().maximize();

        //<input id="firstName" type="text" placeholder="First name" data-testid="input-first-name" class="forms-module__ZLwUJq__input " aria-required="true" name="firstName" value="">

        WebElement firstname = driver.findElement(By.id("firstName"));
        firstname.sendKeys("Abhilash");

        //<input id="lastName" type="text" placeholder="Last name" data-testid="input-last-name" class="forms-module__ZLwUJq__input " aria-required="true" name="lastName" value="">

        WebElement lastname = driver.findElement(By.name("lastName"));
        lastname.sendKeys("Sharma");

        //<input id="phone" type="tel" placeholder="10-digit number" data-testid="input-phone" class="forms-module__ZLwUJq__input " aria-required="true" name="phone" value="">

        WebElement phonenumber = driver.findElement(By.xpath("//input[@placeholder='10-digit number']"));
        phonenumber.sendKeys("2569863147");


        //<input id="dob" type="date" data-testid="input-dob" class="forms-module__ZLwUJq__input " aria-required="true" name="dob" value="">

        WebElement DOB = driver.findElement(By.xpath("//input[@data-testid='input-dob']"));
        DOB.sendKeys("14-07-2021");


        //<input id="gender-male" type="radio" data-testid="radio-gender-male" data-gender="male" class="forms-module__ZLwUJq__radioInput" name="gender" value="male">

        WebElement gender = driver.findElement(By.xpath("//input[@type='radio']"));
        gender.click();


        //<button id="personalSubmitBtn" type="submit" data-testid="btn-personal-submit" class="forms-module__ZLwUJq__submitBtn">Save Details</button>

        WebElement savedetails = driver.findElement(By.xpath("//button[text()='Save Details']"));
        savedetails.click();

        //<div id="personalResult" data-testid="result-personal" class="forms-module__ZLwUJq__successBanner" role="status">Saved: Abhilash Sharma</div>

        WebElement savedtext = driver.findElement(By.xpath("//div[@role='status']"));
        System.out.println(savedtext.getText());
        Assert.assertEquals(savedtext.getText(), "Saved: Abhilash Sharma");

        Thread.sleep(2000);

        driver.quit();

    }

    @Test
    @Description("Verify the invalid scenario")
    public void invalidcheck() throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.get("https://qaplayground.com/practice/forms");
        driver.manage().window().maximize();

        //<input id="firstName" type="text" placeholder="First name" data-testid="input-first-name" class="forms-module__ZLwUJq__input " aria-required="true" name="firstName" value="">

        WebElement firstname = driver.findElement(By.id("firstName"));
        firstname.sendKeys("Abhilash");

        //<input id="lastName" type="text" placeholder="Last name" data-testid="input-last-name" class="forms-module__ZLwUJq__input " aria-required="true" name="lastName" value="">

        WebElement lastname = driver.findElement(By.name("lastName"));
        lastname.sendKeys("Sharma");

        //<input id="phone" type="tel" placeholder="10-digit number" data-testid="input-phone" class="forms-module__ZLwUJq__input " aria-required="true" name="phone" value="">

        WebElement phonenumber = driver.findElement(By.xpath("//input[@placeholder='10-digit number']"));
        phonenumber.sendKeys("2569863147");


        //<input id="dob" type="date" data-testid="input-dob" class="forms-module__ZLwUJq__input " aria-required="true" name="dob" value="">

        WebElement DOB = driver.findElement(By.xpath("//input[@data-testid='input-dob']"));
        DOB.sendKeys("");


        //<input id="gender-male" type="radio" data-testid="radio-gender-male" data-gender="male" class="forms-module__ZLwUJq__radioInput" name="gender" value="male">

        WebElement gender = driver.findElement(By.xpath("//input[@type='radio']"));
        gender.click();


        //<button id="personalSubmitBtn" type="submit" data-testid="btn-personal-submit" class="forms-module__ZLwUJq__submitBtn">Save Details</button>

        WebElement savedetails = driver.findElement(By.xpath("//button[text()='Save Details']"));
        savedetails.click();


        //<span id="dobError" data-testid="error-dob" class="forms-module__ZLwUJq__errorMsg" role="alert">Date of birth is required.</span>
        WebElement errortext = driver.findElement(By.id("dobError"));
        System.out.println(errortext);

        Thread.sleep(2000);

        driver.quit();

    }


    @Test
    @Description("Verify the Form Automation practice")
    public void invalidcheck2() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://qaplayground.com/practice/forms");
        driver.manage().window().maximize();

        //<input id="firstName" type="text" placeholder="First name" data-testid="input-first-name" class="forms-module__ZLwUJq__input " aria-required="true" name="firstName" value="">

        WebElement firstname = driver.findElement(By.id("firstName"));
        firstname.sendKeys("Abhilash");

        //<input id="lastName" type="text" placeholder="Last name" data-testid="input-last-name" class="forms-module__ZLwUJq__input " aria-required="true" name="lastName" value="">

        WebElement lastname = driver.findElement(By.name("lastName"));
        lastname.sendKeys("Sharma");

        //<input id="phone" type="tel" placeholder="10-digit number" data-testid="input-phone" class="forms-module__ZLwUJq__input " aria-required="true" name="phone" value="">

        WebElement phonenumber = driver.findElement(By.xpath("//input[@placeholder='10-digit number']"));
        phonenumber.sendKeys("2569863147");


        //<input id="dob" type="date" data-testid="input-dob" class="forms-module__ZLwUJq__input " aria-required="true" name="dob" value="">

        WebElement DOB = driver.findElement(By.xpath("//input[@data-testid='input-dob']"));
        DOB.sendKeys("14-07-2021");


        //<input id="gender-male" type="radio" data-testid="radio-gender-male" data-gender="male" class="forms-module__ZLwUJq__radioInput" name="gender" value="male">

        WebElement gender = driver.findElement(By.xpath("//input[@type='radio']"));
        gender.click();


        //<button id="personalSubmitBtn" type="submit" data-testid="btn-personal-submit" class="forms-module__ZLwUJq__submitBtn">Save Details</button>

        WebElement savedetails = driver.findElement(By.xpath("//button[text()='Save Details']"));
        savedetails.click();


        Thread.sleep(2000);

        //<button type="button" data-testid="btn-personal-reset" class="forms-module__ZLwUJq__resetBtn">Reset</button>
        WebElement resetbutton = driver.findElement(By.xpath("//button[@data-testid='btn-personal-reset']"));
        resetbutton.click();

        Thread.sleep(2000);

        driver.quit();


    }


    @Test
    @Description("Verify the hint based scenario")
    public void personaldetailsform()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/forms");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        //<input id="firstName" placeholder="First name" data-testid="input-first-name" class="forms-module__ZLwUJq__input " aria-required="true" type="text" value="" name="firstName">
        WebElement firstname=wait.until(ExpectedConditions.elementToBeClickable(By.id("firstName")));
        firstname.sendKeys("Abhilash");

        //<input id="lastName" placeholder="Last name" data-testid="input-last-name" class="forms-module__ZLwUJq__input " aria-required="true" type="text" value="" name="lastName">
        WebElement lastname=wait.until(ExpectedConditions.elementToBeClickable(By.id("lastName")));
        lastname.sendKeys("Vemula");

        //<input id="phone" placeholder="10-digit number" data-testid="input-phone" class="forms-module__ZLwUJq__input " aria-required="true" type="tel" value="" name="phone">
        WebElement phonenumber=wait.until(ExpectedConditions.elementToBeClickable(By.id("phone")));
        phonenumber.sendKeys("54646");

        //<input id="dob" data-testid="input-dob" class="forms-module__ZLwUJq__input " aria-required="true" type="date" value="" name="dob">
        WebElement DOB=wait.until(ExpectedConditions.elementToBeClickable(By.id("dob")));
        DOB.sendKeys("2002-10-12");

        //<div class="forms-module__ZLwUJq__radioGroup" role="radiogroup" aria-labelledby="gender-group-label" data-testid="radio-group-gender"><label for="gender-male" class="forms-module__ZLwUJq__radioLabel"><input id="gender-male" data-testid="radio-gender-male" data-gender="male" class="forms-module__ZLwUJq__radioInput" type="radio" value="male" name="gender" data-gtm-form-interact-field-id="2">Male</label><label for="gender-female" class="forms-module__ZLwUJq__radioLabel"><input id="gender-female" data-testid="radio-gender-female" data-gender="female" class="forms-module__ZLwUJq__radioInput" type="radio" value="female" name="gender">Female</label><label for="gender-other" class="forms-module__ZLwUJq__radioLabel"><input id="gender-other" data-testid="radio-gender-other" data-gender="other" class="forms-module__ZLwUJq__radioInput" type="radio" value="other" name="gender">Other</label></div>

        WebElement gendergroupcard=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-testid='radio-group-gender']")));

        //<input id="gender-male" data-testid="radio-gender-male" data-gender="male" class="forms-module__ZLwUJq__radioInput" type="radio" value="male" name="gender">
        WebElement genderselect=gendergroupcard.findElement(By.xpath("//input[@data-testid='radio-gender-male']"));
        genderselect.click();

        //<button id="personalSubmitBtn" type="submit" data-testid="btn-personal-submit" class="forms-module__ZLwUJq__submitBtn">Save Details</button>
        WebElement savebutton=wait.until(ExpectedConditions.elementToBeClickable(By.id("personalSubmitBtn")));
        savebutton.click();

        //<span id="phoneError" data-testid="error-phone" class="forms-module__ZLwUJq__errorMsg" role="alert">Phone must be exactly 10 digits.</span>
        WebElement errorcheck=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-testid='error-phone']")));
        System.out.println(errorcheck.getText());

        Assert.assertEquals(errorcheck.getText(),"Phone must be exactly 10 digits.");
        driver.quit();


    }

}



