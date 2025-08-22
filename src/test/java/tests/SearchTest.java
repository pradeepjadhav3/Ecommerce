package tests;

import base.BaseTest;

import java.time.Duration;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.SearchPage;
import utils.LoggerUtils;

public class SearchTest extends BaseTest {

    @DataProvider(name = "bookKeywords")
    public Object[][] getBookSearchKeywords() {
        return new Object[][] {
            { "Harry Potter and the Chamber of Secrets" },
            { "Harry Potter and the Prisoner of Azkaban" },
            { "Harry Potter and the Goblet of Fire" },
            {"Harry Potter and the Order of the Phoenix"}
        };
    }

    @Test(dataProvider = "bookKeywords", description = "Search books and add all results to cart")
    public void searchAndAddBooks(String keyword) {
        SearchPage searchPage = new SearchPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  
        searchPage.searchForBook(keyword);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));        
        searchPage.addAllBooksToCart();  
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   
        LoggerUtils.info("All book above List Search Successfully and add cart successfully");   
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   
        LoginPage loginPage=new LoginPage(driver);
        loginPage.logout();
        LoggerUtils.info("User logout succesfully");
    }
}
