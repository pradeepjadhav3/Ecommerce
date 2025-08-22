package tests;


import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pages.LoginPage;
import utils.TestListener_Allure;


@Listeners({TestListener_Allure.class}) // Add Allure listener
@Epic("BookCart Website")
@Feature("Login Module")

public class LoginTest extends BaseTest {

    @Test(description = "Verify valid login")
    @Story("User logs in with valid credentials")
    @Severity(SeverityLevel.BLOCKER)
    public void validLoginTest() {
    	LoginPage loginPage = new LoginPage(driver);
        loginPage.loginToApp("pradeepjadhav3", "Common@2025");
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Valid login failed — user was not logged in successfully.");
        loginPage.logout();
    //  Assert.assertTrue(false);
        // Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed");
    }
    
    @Test(description = "Verify valid invalid login")
    @Story("User logs in with invalid credentials")
    @Severity(SeverityLevel.BLOCKER)
    public void invalidLoginTest() {
    	LoginPage loginPage = new LoginPage(driver);
        loginPage.loginToApp("pradeepjadhav322", "Common@20225");
        Assert.assertFalse(loginPage.isErrorMessageDisplayed(), "inValid login failed — user was not logged in successfully.");
       
    }
}


