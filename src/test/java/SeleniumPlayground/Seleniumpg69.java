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

import java.time.Duration;
import java.util.List;

public class Seleniumpg69 {

    @Test
    @Description("Verify the data table automation practice")
    public void datatablepage1() {

        WebDriver driver = new EdgeDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        //<tr data-testid="book-row" data-book-id="book-001" data-genre="technology" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">1</td><td data-col="book-name" class="data-table-module__WJUPia__td">The Pragmatic Programmer</td><td data-col="book-genre" data-genre-value="Technology" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-technology" data-testid="genre-badge">Technology</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Andrew Hunt</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780135957059</td><td data-col="book-published" class="data-table-module__WJUPia__td">1999-10-20</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit The Pragmatic Programmer" data-book-id="book-001" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete The Pragmatic Programmer" data-book-id="book-001" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr>
        //Get all book rows
        List<WebElement> rows = driver.findElements(By.xpath("//tr[@data-testid='book-row']"));

        int rowCount = rows.size();

        //<td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">1</td>
        // Get columns from first book row

        List<WebElement> columns = rows.get(0).findElements(By.xpath("./td"));
        int columnCount = columns.size();

        //Note: .indicates selects the current node
        // / indicates selects the root node


        System.out.println("Number of rows    : " + rowCount);
        System.out.println("Number of columns : " + columnCount);

        driver.quit();

    }

    @Test
    @Description("Verify the same scenario of next page")
    public void datatablepage2() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();


        //<button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-2" aria-label="Page 2">2</button>

        WebElement page2=driver.findElement(By.xpath("//button[@data-testid='pagination-page-2']"));
        page2.click();

        //<tr data-testid="book-row" data-book-id="book-006" data-genre="dystopian" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">6</td><td data-col="book-name" class="data-table-module__WJUPia__td">1984</td><td data-col="book-genre" data-genre-value="Dystopian" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-dystopian" data-testid="genre-badge">Dystopian</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">George Orwell</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780451524935</td><td data-col="book-published" class="data-table-module__WJUPia__td">1949-06-08</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit 1984" data-book-id="book-006" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete 1984" data-book-id="book-006" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr>

        List<WebElement>rows=driver.findElements(By.xpath("//tr[@data-testid='book-row']"));
        int rowcount= rows.size();

        //<td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">6</td>
        List<WebElement>columns=rows.get(1).findElements(By.xpath("./td"));
        int columncount=columns.size();

        System.out.println("No.of rows: "+rowcount);
        System.out.println("No.of columns: "+columncount);

        driver.quit();
    }

    @Test
    @Description("Verify the same scenario of next page")
    public void datatablepage5()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();


        //<button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-5" aria-label="Page 5">5</button>
        WebElement lastpage=driver.findElement(By.xpath("//button[@data-testid='pagination-page-5']"));
        lastpage.click();


        //<tr data-testid="book-row" data-book-id="book-021" data-genre="non-fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">21</td><td data-col="book-name" class="data-table-module__WJUPia__td">The Psychology of Money</td><td data-col="book-genre" data-genre-value="Non-Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-non-fiction" data-testid="genre-badge">Non-Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Morgan Housel</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780857197689</td><td data-col="book-published" class="data-table-module__WJUPia__td">2020-09-08</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit The Psychology of Money" data-book-id="book-021" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete The Psychology of Money" data-book-id="book-021" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr>

        List<WebElement> rows=driver.findElements(By.xpath("//tr[@data-testid='book-row']"));
        int rowcount= rows.size();


        //<td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">21</td>

        List<WebElement> columns=rows.get(2).findElements(By.tagName("td"));
        int columncount=columns.size();

        System.out.println("No.of rows: "+rowcount);
        System.out.println("No.of columns: "+columncount);

        driver.quit();




    }

    @Test
    @Description("Verify row 2 and column 2")
    public void selecteddata()
    {
        WebDriver driver=new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));


        //<table id="dataTable" data-testid="data-table" data-section="book-table" class="data-table-module__WJUPia__table" aria-label="Books data table"><thead data-testid="table-head"><tr><th scope="col" data-testid="col-sr-no" data-col="sr-no" class="data-table-module__WJUPia__th">Sr No.</th><th scope="col" data-testid="col-book-name" data-col="book-name" data-sort="bookName" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book Name<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-book-genre" data-col="book-genre" data-sort="bookGenre" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book Genre<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-book-author" data-col="book-author" data-sort="bookAuthor" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book Author<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-book-isbn" data-col="book-isbn" data-sort="bookIsbn" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book ISBN<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-book-published" data-col="book-published" data-sort="bookPublished" aria-sort="none" class="data-table-module__WJUPia__th data-table-module__WJUPia__thSortable" tabindex="0" role="columnheader"><span class="data-table-module__WJUPia__thContent">Book Published<span aria-hidden="true" class="data-table-module__WJUPia__sortNeutral">⇅</span></span></th><th scope="col" data-testid="col-actions" data-col="actions" class="data-table-module__WJUPia__th">Actions</th></tr></thead><tbody data-testid="table-body"><tr data-testid="book-row" data-book-id="book-001" data-genre="technology" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">1</td><td data-col="book-name" class="data-table-module__WJUPia__td">The Pragmatic Programmer</td><td data-col="book-genre" data-genre-value="Technology" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-technology" data-testid="genre-badge">Technology</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Andrew Hunt</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780135957059</td><td data-col="book-published" class="data-table-module__WJUPia__td">1999-10-20</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit The Pragmatic Programmer" data-book-id="book-001" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete The Pragmatic Programmer" data-book-id="book-001" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-002" data-genre="technology" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">2</td><td data-col="book-name" class="data-table-module__WJUPia__td">Clean Code</td><td data-col="book-genre" data-genre-value="Technology" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-technology" data-testid="genre-badge">Technology</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Robert C. Martin</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780132350884</td><td data-col="book-published" class="data-table-module__WJUPia__td">2008-08-01</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Clean Code" data-book-id="book-002" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Clean Code" data-book-id="book-002" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-003" data-genre="technology" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">3</td><td data-col="book-name" class="data-table-module__WJUPia__td">Design Patterns</td><td data-col="book-genre" data-genre-value="Technology" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-technology" data-testid="genre-badge">Technology</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Erich Gamma</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780201633610</td><td data-col="book-published" class="data-table-module__WJUPia__td">1994-10-31</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Design Patterns" data-book-id="book-003" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Design Patterns" data-book-id="book-003" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-004" data-genre="fantasy" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">4</td><td data-col="book-name" class="data-table-module__WJUPia__td">The Hobbit</td><td data-col="book-genre" data-genre-value="Fantasy" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-fantasy" data-testid="genre-badge">Fantasy</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">J.R.R. Tolkien</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780547928227</td><td data-col="book-published" class="data-table-module__WJUPia__td">1937-09-21</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit The Hobbit" data-book-id="book-004" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete The Hobbit" data-book-id="book-004" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-005" data-genre="science-fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">5</td><td data-col="book-name" class="data-table-module__WJUPia__td">Dune</td><td data-col="book-genre" data-genre-value="Science Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-science-fiction" data-testid="genre-badge">Science Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Frank Herbert</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780441013593</td><td data-col="book-published" class="data-table-module__WJUPia__td">1965-08-01</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Dune" data-book-id="book-005" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Dune" data-book-id="book-005" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr></tbody></table>
        WebElement table=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@data-testid='data-table']")));

        //<tr data-testid="book-row" data-book-id="book-002" data-genre="technology" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">2</td><td data-col="book-name" class="data-table-module__WJUPia__td">Clean Code</td><td data-col="book-genre" data-genre-value="Technology" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-technology" data-testid="genre-badge">Technology</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Robert C. Martin</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780132350884</td><td data-col="book-published" class="data-table-module__WJUPia__td">2008-08-01</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Clean Code" data-book-id="book-002" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Clean Code" data-book-id="book-002" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr>
        WebElement rowdata=table.findElement(By.xpath("//tr[@data-testid='book-row'][@data-book-id='book-002']"));

        //<td data-col="book-name" class="data-table-module__WJUPia__td">Clean Code</td>
        WebElement bookname=rowdata.findElement(By.xpath("//td[text()='Clean Code']"));
        String book=bookname.getText();
        System.out.println(book);
        Assert.assertEquals(book,"Clean Code");
        driver.quit();



    }
}
