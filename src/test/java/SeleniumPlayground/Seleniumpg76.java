package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.xml.IWeaveXml;

import java.time.Duration;
import java.util.List;

public class Seleniumpg76 {

    @Test
    @Description("Verify the data table automation practice")
    public void ReadAllHeaders()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        //<thead data-testid="table-head"><tr><th scope="col" data-testid="col-sr-no" data-col="sr-no" class="data-table-module__WJUPia__th">Sr No.</th><th scope="col" data-testid="col-book-name" data-col="book-name" data-sort="bookName" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book Name<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-book-genre" data-col="book-genre" data-sort="bookGenre" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book Genre<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-book-author" data-col="book-author" data-sort="bookAuthor" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book Author<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-book-isbn" data-col="book-isbn" data-sort="bookIsbn" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book ISBN<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-book-published" data-col="book-published" data-sort="bookPublished" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book Published<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-actions" data-col="actions" class="data-table-module__WJUPia__th">Actions</th></tr></thead>

        List<WebElement> headers=driver.findElements(By.xpath("//thead[@data-testid='table-head']"));

        for (WebElement Header:headers)
        {
            System.out.println(Header.getText());
        }


        //// Selenium WebDriver — read all headers
        //List<WebElement> headers = driver.findElements(
        //  By.cssSelector("#dataTable thead th")
        //);
        //for (WebElement h : headers) {
        //  System.out.println(h.getText());
        //}

        driver.quit();
    }


    @Test
    @Description("Add new book via add book dialog and verify it appears in table")
    public void addbook()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

 //<button type="button" data-testid="btn-add-book" aria-label="Add new book" class="data-table-module__WJUPia__btnAdd">+ Add Book</button>
        WebElement addbook=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='btn-add-book']")));
        addbook.click();

        //<div role="dialog" aria-modal="true" aria-labelledby="add-dialog-title" data-testid="add-book-dialog" class="data-table-module__WJUPia__dialogBackdrop"><div class="data-table-module__WJUPia__dialogBox"><h2 id="add-dialog-title" class="data-table-module__WJUPia__dialogTitle">Add New Book</h2><p class="data-table-module__WJUPia__dialogSubtitle">Entry will be saved and persist across page reloads.</p><div class="data-table-module__WJUPia__dialogFields"><label for="add-book-name" class="data-table-module__WJUPia__fieldLabel">Book Name <span aria-hidden="true" class="data-table-module__WJUPia__fieldRequired">*</span></label><input id="add-book-name" placeholder="Enter book title" data-testid="add-input-book-name" aria-required="true" aria-invalid="false" class="data-table-module__WJUPia__fieldInput" type="text" value="" name="bookName"><label for="add-book-author" class="data-table-module__WJUPia__fieldLabel">Author <span aria-hidden="true" class="data-table-module__WJUPia__fieldRequired">*</span></label><input id="add-book-author" placeholder="Author name" data-testid="add-input-book-author" aria-required="true" aria-invalid="false" class="data-table-module__WJUPia__fieldInput" type="text" value="" name="bookAuthor"><label for="add-book-genre" class="data-table-module__WJUPia__fieldLabel">Genre</label><select id="add-book-genre" name="bookGenre" data-testid="add-select-genre" class="data-table-module__WJUPia__fieldInput"><option value="Technology">Technology</option><option value="Fantasy">Fantasy</option><option value="Science Fiction">Science Fiction</option><option value="Dystopian">Dystopian</option><option value="Fiction">Fiction</option><option value="Non-Fiction">Non-Fiction</option></select><div class="data-table-module__WJUPia__fieldRow"><span class="data-table-module__WJUPia__fieldSpanLabel">ISBN</span><input placeholder="9780000000000" class="data-table-module__WJUPia__fieldInput" type="text" value="" name="isbn_field_new"></div><label for="add-book-published" class="data-table-module__WJUPia__fieldLabel">Published</label><input id="add-book-published" placeholder="YYYY-MM-DD" data-testid="add-input-book-published" class="data-table-module__WJUPia__fieldInput" type="text" value="" name="bookPublished"></div><div class="data-table-module__WJUPia__dialogActions"><button type="button" data-testid="add-dialog-cancel" class="data-table-module__WJUPia__btnOutline">Cancel</button><button type="button" data-testid="add-dialog-save" aria-label="Save new book" class="data-table-module__WJUPia__btnPrimary">Add Book</button></div></div></div>
        WebElement addbookdialog=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-testid='add-book-dialog']")));
        Assert.assertTrue(addbookdialog.isDisplayed());

        //<input id="add-book-name" placeholder="Enter book title" data-testid="add-input-book-name" aria-required="true" aria-invalid="false" class="data-table-module__WJUPia__fieldInput" type="text" value="" name="bookName">
        WebElement bookname=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-testid='add-input-book-name']")));
        bookname.sendKeys("Testingconcepts");

        //<input id="add-book-author" placeholder="Author name" data-testid="add-input-book-author" aria-required="true" aria-invalid="false" class="data-table-module__WJUPia__fieldInput" type="text" value="" name="bookAuthor">
        WebElement authorname=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-testid='add-input-book-author']")));
        authorname.sendKeys("Abhilash");

        //<select id="add-book-genre" name="bookGenre" data-testid="add-select-genre" class="data-table-module__WJUPia__fieldInput"><option value="Technology">Technology</option><option value="Fantasy">Fantasy</option><option value="Science Fiction">Science Fiction</option><option value="Dystopian">Dystopian</option><option value="Fiction">Fiction</option><option value="Non-Fiction">Non-Fiction</option></select>
        Select genre=new Select(driver.findElement(By.xpath("//select[@data-testid='add-select-genre']")));
        genre.selectByVisibleText("Technology");

        //<button type="button" data-testid="add-dialog-save" aria-label="Save new book" class="data-table-module__WJUPia__btnPrimary">Add Book</button>

        WebElement addbookconfirm=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='add-dialog-save']")));
        addbookconfirm.click();
//<button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-6" aria-label="Page 6">6</button>
        WebElement navigating=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='pagination-page-6']")));
        navigating.click();

        //<tr data-testid="book-row"
        WebElement newrow=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//tr[@data-testid='book-row']")));
        Assert.assertTrue(newrow.isDisplayed());



        driver.quit();


    }
}

//Click [data-testid='btn-add-book']
//Assert [data-testid='add-book-dialog'] is visible
//Fill [data-testid='add-input-book-name'] with a unique book title
//Fill [data-testid='add-input-book-author'] with an author name
//Select a genre from [data-testid='add-select-genre']
//Click [data-testid='add-dialog-save']
//Navigate to the last page and assert the new row is visible
//Reload the page and confirm the new book persists (localStorage)