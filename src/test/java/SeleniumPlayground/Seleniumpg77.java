package SeleniumPlayground;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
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

public class Seleniumpg77 {

    @Test
    @Description("Verify the data table automation practice")
    public void FindRowByContent() {
        WebDriver driver = new EdgeDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        //<button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-4" aria-label="Page 3">3</button>

        WebElement page4 = driver.findElement(By.xpath("//button[@data-testid='pagination-page-4']"));
        page4.click();

        //<tbody data-testid="table-body"><tr data-testid="book-row" data-book-id="book-016" data-genre="fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">16</td><td data-col="book-name" class="data-table-module__WJUPia__td">The Alchemist</td><td data-col="book-genre" data-genre-value="Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-fiction" data-testid="genre-badge">Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Paulo Coelho</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780061122415</td><td data-col="book-published" class="data-table-module__WJUPia__td">1988-04-25</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit The Alchemist" data-book-id="book-016" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete The Alchemist" data-book-id="book-016" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-017" data-genre="science-fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">17</td><td data-col="book-name" class="data-table-module__WJUPia__td">Ender's Game</td><td data-col="book-genre" data-genre-value="Science Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-science-fiction" data-testid="genre-badge">Science Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Orson Scott Card</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780812550702</td><td data-col="book-published" class="data-table-module__WJUPia__td">1985-01-15</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Ender's Game" data-book-id="book-017" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Ender's Game" data-book-id="book-017" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-018" data-genre="fantasy" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">18</td><td data-col="book-name" class="data-table-module__WJUPia__td">The Name of the Wind</td><td data-col="book-genre" data-genre-value="Fantasy" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-fantasy" data-testid="genre-badge">Fantasy</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Patrick Rothfuss</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780756404741</td><td data-col="book-published" class="data-table-module__WJUPia__td">2007-03-27</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit The Name of the Wind" data-book-id="book-018" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete The Name of the Wind" data-book-id="book-018" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-019" data-genre="science-fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">19</td><td data-col="book-name" class="data-table-module__WJUPia__td">Neuromancer</td><td data-col="book-genre" data-genre-value="Science Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-science-fiction" data-testid="genre-badge">Science Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">William Gibson</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780441569595</td><td data-col="book-published" class="data-table-module__WJUPia__td">1984-07-01</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Neuromancer" data-book-id="book-019" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Neuromancer" data-book-id="book-019" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-020" data-genre="fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">20</td><td data-col="book-name" class="data-table-module__WJUPia__td">Murder on the Orient Express</td><td data-col="book-genre" data-genre-value="Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-fiction" data-testid="genre-badge">Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Agatha Christie</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780062693662</td><td data-col="book-published" class="data-table-module__WJUPia__td">1934-01-01</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Murder on the Orient Express" data-book-id="book-020" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Murder on the Orient Express" data-book-id="book-020" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr></tbody>

        List<WebElement> rows = driver.findElements(By.xpath("//tbody[@data-testid='table-body']//tr[@data-testid='book-row']"));

        for (WebElement Row : rows) {
            if (Row.getText().contains("Orson Scott Card")) {
                System.out.println("Matching Row: ");
                System.out.println(Row.getText());
            }
        }
        driver.quit();
    }


    @Test
    @Description("Verify the same scenario in other browser")
    public void findrowbycontent() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        //<button type="button" class="data-table-module__WJUPia__pgBtn" data-testid="pagination-page-5" aria-label="Page 5">5</button>

        WebElement page5 = driver.findElement(By.xpath("//button[@data-testid='pagination-page-5']"));
        page5.click();

        //<tbody data-testid="table-body"><tr data-testid="book-row" data-book-id="book-021" data-genre="non-fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">21</td><td data-col="book-name" class="data-table-module__WJUPia__td">The Psychology of Money</td><td data-col="book-genre" data-genre-value="Non-Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-non-fiction" data-testid="genre-badge">Non-Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Morgan Housel</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780857197689</td><td data-col="book-published" class="data-table-module__WJUPia__td">2020-09-08</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit The Psychology of Money" data-book-id="book-021" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete The Psychology of Money" data-book-id="book-021" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-022" data-genre="non-fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">22</td><td data-col="book-name" class="data-table-module__WJUPia__td">Good to Great</td><td data-col="book-genre" data-genre-value="Non-Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-non-fiction" data-testid="genre-badge">Non-Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Jim Collins</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780066620992</td><td data-col="book-published" class="data-table-module__WJUPia__td">2001-10-16</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit Good to Great" data-book-id="book-022" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete Good to Great" data-book-id="book-022" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-023" data-genre="fiction" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">23</td><td data-col="book-name" class="data-table-module__WJUPia__td">A Farewell to Arms</td><td data-col="book-genre" data-genre-value="Fiction" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-fiction" data-testid="genre-badge">Fiction</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Ernest Hemingway</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780684801469</td><td data-col="book-published" class="data-table-module__WJUPia__td">1929-09-27</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit A Farewell to Arms" data-book-id="book-023" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete A Farewell to Arms" data-book-id="book-023" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-024" data-genre="fantasy" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">24</td><td data-col="book-name" class="data-table-module__WJUPia__td">The Lord of the Rings</td><td data-col="book-genre" data-genre-value="Fantasy" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-fantasy" data-testid="genre-badge">Fantasy</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">J.R.R. Tolkien</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780618640157</td><td data-col="book-published" class="data-table-module__WJUPia__td">1954-07-29</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit The Lord of the Rings" data-book-id="book-024" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete The Lord of the Rings" data-book-id="book-024" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr><tr data-testid="book-row" data-book-id="book-025" data-genre="technology" class="data-table-module__WJUPia__tr"><td data-col="sr-no" data-testid="cell-sr-no" class="data-table-module__WJUPia__td">25</td><td data-col="book-name" class="data-table-module__WJUPia__td">The Clean Coder</td><td data-col="book-genre" data-genre-value="Technology" class="data-table-module__WJUPia__td"><span class="data-table-module__WJUPia__genreBadge data-table-module__WJUPia__genre-technology" data-testid="genre-badge">Technology</span></td><td data-col="book-author" class="data-table-module__WJUPia__td">Robert C. Martin</td><td data-col="book-isbn" class="data-table-module__WJUPia__td data-table-module__WJUPia__isbnCell">ISBN-9780137081073</td><td data-col="book-published" class="data-table-module__WJUPia__td">2011-05-13</td><td data-col="actions" data-testid="cell-actions" class="data-table-module__WJUPia__td data-table-module__WJUPia__actionsCell"><button type="button" data-testid="btn-edit-book" aria-label="Edit The Clean Coder" data-book-id="book-025" class="data-table-module__WJUPia__btnEdit">Edit</button><button type="button" aria-label="Delete The Clean Coder" data-book-id="book-025" class="data-table-module__WJUPia__btnDelete">Delete</button></td></tr></tbody>

        List<WebElement> rows = driver.findElements(By.xpath("//tbody[@data-testid='table-body']//tr[@data-testid='book-row']"));

        for (WebElement Row : rows) {
            if (Row.getText().contains("Good to Great")) {
                System.out.println("Matching row: ");
                System.out.println(Row.getText());
            }

        }
        driver.quit();
    }


    @Test
    @Description("Verify add book dialog throws a validation errors withoug providing the mandatory fields")
    public void validationcheck() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://qaplayground.com/practice/data-table");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //<button type="button" data-testid="btn-add-book" aria-label="Add new book" class="data-table-module__WJUPia__btnAdd">+ Add Book</button>
        WebElement addbook = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='btn-add-book']")));
        addbook.click();

        //<button type="button" data-testid="add-dialog-save" aria-label="Save new book" class="data-table-module__WJUPia__btnPrimary">Add Book</button>
        WebElement addbookconfirm = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='add-dialog-save']")));
        addbookconfirm.click();

        //<span class="data-table-module__WJUPia__fieldError" data-testid="add-name-error">Book name is required</span>
        String errortext = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-testid='add-name-error']"))).getText();
        System.out.println(errortext);
        Assert.assertEquals(errortext,"Book name is required");

        //<span class="data-table-module__WJUPia__fieldError" data-testid="add-author-error">Author is required</span>
        String errortext2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-testid='add-author-error']"))).getText();
        Assert.assertEquals(errortext2,"Author is required");
        System.out.println(errortext2);

        driver.quit();
    }
}
//Click [data-testid='btn-add-book']
//Leave Book Name and Author blank
//Click [data-testid='add-dialog-save']
//Assert [data-testid='add-name-error'] is visible
//Assert [data-testid='add-author-error'] is visible
//Assert dialog is still open (no premature close)
