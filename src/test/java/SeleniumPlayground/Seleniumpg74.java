package SeleniumPlayground;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.xml.IWeaveXml;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Seleniumpg74 {


    @Test
    @Description("Verify the same scenario in different browser")
    public void Addbook2() {

        WebDriver driver = new ChromeDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        //<button type="button" data-testid="btn-add-book" aria-label="Add new book" class="data-table-module__WJUPia__btnAdd">+ Add Book</button>

        WebElement Addbook = driver.findElement(By.xpath("//button[@data-testid='btn-add-book']"));
        Addbook.click();

        //<input id="add-book-name" placeholder="Enter book title" data-testid="add-input-book-name" aria-required="true" aria-invalid="false" class="data-table-module__WJUPia__fieldInput" type="text" value="" name="bookName">

        WebElement bookname = driver.findElement(By.xpath("//input[@placeholder='Enter book title']"));
        bookname.sendKeys("TestPessimism");


        //<input id="add-book-author" placeholder="Author name" data-testid="add-input-book-author" aria-required="true" aria-invalid="false" class="data-table-module__WJUPia__fieldInput" type="text" value="" name="bookAuthor">

        WebElement bookauthor = driver.findElement(By.name("bookAuthor"));
        bookauthor.sendKeys("Vicky");

        //<select id="add-book-genre" name="bookGenre" data-testid="add-select-genre" class="data-table-module__WJUPia__fieldInput"><option value="Technology">Technology</option><option value="Fantasy">Fantasy</option><option value="Science Fiction">Science Fiction</option><option value="Dystopian">Dystopian</option><option value="Fiction">Fiction</option><option value="Non-Fiction">Non-Fiction</option></select>
        Select select = new Select(driver.findElement(By.xpath("//select[@data-testid='add-select-genre']")));
        select.selectByValue("Technology");


        //<button type="button" data-testid="add-dialog-save" aria-label="Save new book" class="data-table-module__WJUPia__btnPrimary">Add Book</button>
        WebElement savebutton = driver.findElement(By.xpath("//button[@data-testid='add-dialog-save']"));
        savebutton.click();

        //<select id="genre-filter-select" data-testid="genre-filter" aria-label="Filter by genre" class="data-table-module__WJUPia__filterSelect"><option value="All" selected="">All Genres</option><option value="Technology">Technology</option><option value="Fantasy">Fantasy</option><option value="Science Fiction">Science Fiction</option><option value="Dystopian">Dystopian</option><option value="Fiction">Fiction</option><option value="Non-Fiction">Non-Fiction</option></select>
        Select selecttoview = new Select(driver.findElement(By.xpath("//select[@data-testid='genre-filter']")));
        selecttoview.selectByIndex(1);

        //<button type="button" class="data-table-module__WJUPia__pgBtn data-table-module__WJUPia__pgBtnActive" data-testid="pagination-page-2" aria-label="Page 2" aria-current="page">2</button>
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement visibility = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-testid='pagination-page-2']")));
        visibility.click();

        driver.quit();


    }

    @Test
    @Description("Verify the button disable check on page 1 ")
    public void disablebutton() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //<button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-prev" aria-label="Previous page" disabled="">‹</button>

        WebElement disabletoprevious = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-testid='pagination-prev']")));
        Assert.assertFalse(disabletoprevious.isEnabled());

        //<button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-2" aria-label="Page 2">2</button>
        WebElement nextpage = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='pagination-page-2']")));
        nextpage.click();

        WebElement previousbutton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-testid='pagination-prev']")));
        Assert.assertTrue(previousbutton.isEnabled());

        //<button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-next" aria-label="Next page">›</button>
        WebElement nextbutton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-testid='pagination-next']")));
        Assert.assertTrue(nextbutton.isEnabled());

        driver.quit();

    }


    @Test
    @Description("Verify the sorting rows in ascending and descending")
    public void rowssort() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //<th scope="col" data-testid="col-book-name" data-col="book-name" data-sort="bookName" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book Name<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th>
        //<td data-col="book-name" class="data-table-module__WJUPia__td">1984</td>
        By header = By.xpath("//*[@data-testid='col-book-name']");

        //<tbody data-testid="table-body">
        By booknames = By.xpath("//tbody[@data-testid='table-body']/tr/td[@data-col='book-name']");

        wait.until(ExpectedConditions.visibilityOfElementLocated(booknames));
        List<WebElement> orginalcells = driver.findElements(booknames);
        List<String> originalorder = new ArrayList<>();

        for (WebElement cell : orginalcells) {
            originalorder.add(cell.getText().trim());
        }
        System.out.println("Original order: " + originalorder);

        //Ascending check
        wait.until(ExpectedConditions.elementToBeClickable(header)).click();
        wait.until(ExpectedConditions.attributeToBe(header, "aria-sort", "ascending"));
        List<WebElement> ascendingcells = driver.findElements(booknames);
        String firstascending = ascendingcells.get(0).getText().trim();
        System.out.println("First book in ascending order: " + firstascending);

        //first book is alphabetically first
        List<String> Expectedasceding = new ArrayList<>(originalorder);
        Collections.sort(Expectedasceding, String.CASE_INSENSITIVE_ORDER);

        //Assert.assertEquals(firstascending,Expectedasceding.get(0));

        //Descending check
        wait.until(ExpectedConditions.elementToBeClickable(header)).click();
        wait.until(ExpectedConditions.attributeToBe(header, "aria-sort", "descending"));
        System.out.println("Descending order verified");

        //Original  order
        wait.until(ExpectedConditions.elementToBeClickable(header)).click();
        wait.until(ExpectedConditions.attributeToBe(header, "aria-sort", "none"));

        wait.until(d -> {
            List<WebElement> currentcells = d.findElements(booknames);

            if (currentcells.size() != originalorder.size()) {
                return false;

            }

            for (int i = 0; i < currentcells.size(); i++) {
                if (!currentcells.get(i).getText().trim().equals(originalorder.get(i))) {
                    return false;
                }
            }
            return true;
        });

        List<WebElement> restoredcells = driver.findElements(booknames);
        {
            for (int i = 0; i < restoredcells.size(); i++) {
                Assert.assertEquals(restoredcells.get(i).getText().trim(), originalorder.get(i));
            }

            System.out.println("Orginal order restored successfully");
        }

        driver.quit();


    }

    @Test
    @Description("Delete a book using the filter")
    public void deleteabutton() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //<input id="table-search-input" placeholder="Search books…" data-testid="table-search" aria-label="Search books" class="data-table-module__WJUPia__searchInput" type="search" value="Dune">
        WebElement searchtext=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-testid='table-search']")));
        searchtext.sendKeys("Dune");

        //<tr data-testid="book-row" data-book-id="book-005" data-genre="science-fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">5</td><td data-col="book-name" class="data-table-module__WJUPia__td">Dune</td><td data-col="book-genre" data-genre-value="Science Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-science-fiction" data-testid="genre-badge">Science Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Frank Herbert</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780441013593</td><td data-col="book-published" class="data-table-module__WJUPia__td">1965-08-01</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Dune" data-book-id="book-005" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Dune" data-book-id="book-005" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr>
        WebElement deletebutton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//tr[.//td[normalize-space()='Dune']]//button[contains(@aria-label,'Delete')]")));

        Assert.assertTrue(deletebutton.isDisplayed());
        driver.quit();


    }


    @Test
    @Description("Verify the row count check")
    public void rowcount()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));


        //<span class="data-table-module__WJUPia__pgRowCount" data-testid="row-count" aria-live="polite">25 books — page 1 of 5</span>
        By rowcountlocator=By.xpath("//span[@data-testid='row-count']");

        WebElement rowcount=wait.until(ExpectedConditions.visibilityOfElementLocated(rowcountlocator));

        String initialcount=rowcount.getText();

        Assert.assertTrue(initialcount.contains("25 books"),"Initial row count should contain 25 books");

        //<select id="genre-filter-select" data-testid="genre-filter" aria-label="Filter by genre" class="data-table-module__WJUPia__filterSelect"><option value="All">All Genres</option><option value="Technology">Technology</option><option value="Fantasy">Fantasy</option><option value="Science Fiction">Science Fiction</option><option value="Dystopian">Dystopian</option><option value="Fiction">Fiction</option><option value="Non-Fiction">Non-Fiction</option></select>
        WebElement generefilter=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@data-testid='genre-filter']")));

        Select byfilter=new Select(generefilter);
        byfilter.selectByVisibleText("Technology");

        wait.until(d-> !d.findElement(rowcountlocator).getText().equals(initialcount));

        String filteredcount=driver.findElement(rowcountlocator).getText();

        Assert.assertFalse(filteredcount.contains("25 books"),"row count should updated after applying genre filter");
        System.out.println("Initial count: "+initialcount);
        System.out.println("Filtered count: "+filteredcount);

        driver.quit();
    }
}




