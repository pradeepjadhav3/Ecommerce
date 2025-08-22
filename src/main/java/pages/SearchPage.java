package pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class SearchPage {
    WebDriver driver;

    @FindBy(xpath = "//input[@placeholder='Search books or authors']")
    WebElement searchInput;

    // List of book cards
    @FindBy(xpath = "//app-book-card")
    List<WebElement> bookCards;

    // List of book titles
    @FindBy(xpath = "//app-book-card//a")
    List<WebElement> bookTitles;

    // List of Add to Cart buttons (one for each visible book card)
    @FindBy(xpath = "//app-addtocart")
    List<WebElement> addToCartButtons;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void searchForBook(String keyword) {
        //searchInput.clear();
        searchInput.sendKeys(keyword);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        searchInput.sendKeys(Keys.ENTER);
    }

    public void addAllBooksToCart() {
        for (int i = 0; i < addToCartButtons.size(); i++) {
            String book = bookTitles.get(i).getText();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            addToCartButtons.get(i).click();
            System.out.println("Added to cart: " + book);
        }
    }
}
