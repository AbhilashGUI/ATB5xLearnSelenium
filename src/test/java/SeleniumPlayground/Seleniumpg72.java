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

import java.time.Duration;
import java.util.List;

public class Seleniumpg72 {

    @Test
    @Description("Verify the data table automation practice")
    public void Deletegenere() throws InterruptedException {
        WebDriver driver=new EdgeDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        //<select id="genre-filter-select" data-testid="genre-filter" aria-label="Filter by genre" class="data-table-module__WJUPia__filterSelect"><option value="All" selected="">All Genres</option><option value="Technology">Technology</option><option value="Fantasy">Fantasy</option><option value="Science Fiction">Science Fiction</option><option value="Dystopian">Dystopian</option><option value="Fiction">Fiction</option><option value="Non-Fiction">Non-Fiction</option></select>
        Select selectone= new Select(driver.findElement(By.id("genre-filter-select")));
        selectone.selectByIndex(4);

        //<button type="button" aria-label="Delete 1984" data-book-id="book-006" class="data-table-module__WJUPia__btnDelete">Delete</button>

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement deletebutton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Delete 1984']")));
        deletebutton.click();


   //<div class="data-table-module__WJUPia__dialogBox" data-book-id="book-006"><h2 id="delete-dialog-title" class="data-table-module__WJUPia__dialogTitle">Delete Book</h2><p class="data-table-module__WJUPia__dialogBody"><span data-testid="delete-dialog-book-name">1984</span> will be permanently removed.</p><div class="data-table-module__WJUPia__dialogActions"><button type="button" data-testid="delete-dialog-cancel" class="data-table-module__WJUPia__btnOutline">Cancel</button><button type="button" aria-label="Confirm delete 1984" class="data-table-module__WJUPia__btnDanger">Delete</button></div></div>

        WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement confirmdeletepopup=wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='data-table-module__WJUPia__dialogBox']")));

   //<button type="button" aria-label="Confirm delete 1984" class="data-table-module__WJUPia__btnDanger">Delete</button>

        WebElement confirmdeletebutton=confirmdeletepopup.findElement(By.xpath("//button[@aria-label='Confirm delete 1984']"));
        confirmdeletebutton.click();


//<button type="button" data-testid="btn-reset-table" class="data-table-module__WJUPia__btnReset" title="Restore original 25 books">Reset</button>

        WebElement Resetbutton=driver.findElement(By.xpath("//button[@data-testid='btn-reset-table']"));
        Resetbutton.click();

        Thread.sleep(2000);

        driver.quit();

    }

    @Test
    @Description("Verify the other scenario in different browser")
    public void  Cancelgenere() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        //<select id="genre-filter-select" data-testid="genre-filter" aria-label="Filter by genre" class="data-table-module__WJUPia__filterSelect"><option value="All" selected="">All Genres</option><option value="Technology">Technology</option><option value="Fantasy">Fantasy</option><option value="Science Fiction">Science Fiction</option><option value="Dystopian">Dystopian</option><option value="Fiction">Fiction</option><option value="Non-Fiction">Non-Fiction</option></select>

        Select chooseone=new Select(driver.findElement(By.id("genre-filter-select")));
        chooseone.selectByValue("Science Fiction");

        //<button type="button" aria-label="Delete Ender's Game" data-book-id="book-017" class="data-table-module__WJUPia__btnDelete">Delete</button>
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement deletebutton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Delete']")));
        deletebutton.click();

        //<div class="data-table-module__WJUPia__dialogBox" data-book-id="book-017"><h2 id="delete-dialog-title" class="data-table-module__WJUPia__dialogTitle">Delete Book</h2><p class="data-table-module__WJUPia__dialogBody"><span data-testid="delete-dialog-book-name">Ender's Game</span> will be permanently removed.</p><div class="data-table-module__WJUPia__dialogActions"><button type="button" data-testid="delete-dialog-cancel" class="data-table-module__WJUPia__btnOutline">Cancel</button><button type="button" aria-label="Confirm delete Ender's Game" class="data-table-module__WJUPia__btnDanger">Delete</button></div></div>
        WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement cancelpopup=wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='data-table-module__WJUPia__dialogBox']")));

        //<button type="button" data-testid="delete-dialog-cancel" class="data-table-module__WJUPia__btnOutline">Cancel</button>
        WebElement cancelbutton=cancelpopup.findElement(By.xpath("//button[@data-testid='delete-dialog-cancel']"));
        cancelbutton.click();

        Thread.sleep(2000);

        driver.quit();





    }

    //Locate all td[data-col='book-isbn'] cells
    //Read all texts via allTextContents()
    //Assert each value starts with ISBN-

    @Test
    @Description("Verify book isbn column starts with ISBN")
    public void specficcolumncheck() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //<td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780135957059</td>
        List<WebElement> isbncells = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//td[@data-col='book-isbn']")));

        for (WebElement cell : isbncells) {
            String isbn = cell.getText();
            System.out.println(isbn);

            Assert.assertTrue(isbn.startsWith("ISBN-"), "invalid ISBN value found: " + isbn);

        }

    }

        @Test
        @Description("Clearing the search input restores all rows and resets pagination")
        public void restoringsearchinput()
        {
            WebDriver driver=new FirefoxDriver();
            driver.get("https://qaplayground.com/practice/data-table");
            driver.manage().window().maximize();

            WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

            //<input id="table-search-input" placeholder="Search books…" data-testid="table-search" aria-label="Search books" class="data-table-module__WJUPia__searchInput" type="search" value="1984">
            WebElement searchtext=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-testid='table-search']")));

            //<tbody data-testid="table-body"><tr data-testid="book-row" data-book-id="book-006" data-genre="dystopian" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">6</td><td data-col="book-name" class="data-table-module__WJUPia__td">1984</td><td data-col="book-genre" data-genre-value="Dystopian" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-dystopian" data-testid="genre-badge">Dystopian</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">George Orwell</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780451524935</td><td data-col="book-published" class="data-table-module__WJUPia__td">1949-06-08</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit 1984" data-book-id="book-006" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete 1984" data-book-id="book-006" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-023" data-genre="fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">23</td><td data-col="book-name" class="data-table-module__WJUPia__td">A Farewell to Arms</td><td data-col="book-genre" data-genre-value="Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-fiction" data-testid="genre-badge">Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Ernest Hemingway</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780684801469</td><td data-col="book-published" class="data-table-module__WJUPia__td">1929-09-27</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit A Farewell to Arms" data-book-id="book-023" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete A Farewell to Arms" data-book-id="book-023" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-014" data-genre="non-fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">14</td><td data-col="book-name" class="data-table-module__WJUPia__td">Atomic Habits</td><td data-col="book-genre" data-genre-value="Non-Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-non-fiction" data-testid="genre-badge">Non-Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">James Clear</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780735211292</td><td data-col="book-published" class="data-table-module__WJUPia__td">2018-10-16</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Atomic Habits" data-book-id="book-014" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Atomic Habits" data-book-id="book-014" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-012" data-genre="dystopian" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">12</td><td data-col="book-name" class="data-table-module__WJUPia__td">Brave New World</td><td data-col="book-genre" data-genre-value="Dystopian" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-dystopian" data-testid="genre-badge">Dystopian</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Aldous Huxley</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780060850524</td><td data-col="book-published" class="data-table-module__WJUPia__td">1932-08-18</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Brave New World" data-book-id="book-012" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Brave New World" data-book-id="book-012" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-002" data-genre="technology" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">2</td><td data-col="book-name" class="data-table-module__WJUPia__td">Clean Code</td><td data-col="book-genre" data-genre-value="Technology" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-technology" data-testid="genre-badge">Technology</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Robert C. Martin</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780132350884</td><td data-col="book-published" class="data-table-module__WJUPia__td">2008-08-01</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Clean Code" data-book-id="book-002" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Clean Code" data-book-id="book-002" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr></tbody>
            By rows=By.xpath("//tbody[@data-testid='table-body']/tr");
            searchtext.sendKeys("1984");
            wait.until(d->d.findElements(rows).size()<5);

            //Filtered rows
            List<WebElement> filteredrows=driver.findElements(rows);

            Assert.assertTrue(filteredrows.size()<  5,"search did not filter rows to fewer than 5");
            searchtext.clear();

            //Restored rows
            wait.until(ExpectedConditions.numberOfElementsToBe(rows,5));

            List<WebElement> restoredrows=driver.findElements(rows);
            Assert.assertEquals(restoredrows.size(),5,"Expected 5 rows after clearing search");

//<div class="data-table-module__WJUPia__pagination" data-testid="pagination" aria-label="Table pagination"><button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-prev" aria-label="Previous page" disabled="">‹</button><button type="button" class="data-table-module__WJUPia__pgBtn data-table-module__WJUPia__pgBtnActive" data-testid="pagination-page-1" aria-label="Page 1" aria-current="page">1</button><button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-2" aria-label="Page 2">2</button><button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-3" aria-label="Page 3">3</button><button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-4" aria-label="Page 4">4</button><button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-5" aria-label="Page 5">5</button><button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-6" aria-label="Page 6">6</button><button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-next" aria-label="Next page">›</button><span class="data-table-module__WJUPia__pgRowCount" data-testid="row-count" aria-live="polite">26 books — page 1 of 6</span></div>
            List<WebElement> pagebuttons=driver.findElements(By.xpath("//div[@data-testid='pagination']//button[starts-with(@data-testid,'pagination-page-')]"));

            Assert.assertEquals(pagebuttons.size(),5,"Expected 5 pagination page buttons");
            driver.quit();


        }
    }

