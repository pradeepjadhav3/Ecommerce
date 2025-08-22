package tests;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.RegisterPageObject;
import utils.ExcelUtils;
import utils.LoggerUtils;

public class RegisterAndLoginTest  extends BaseTest {

    @Test(priority=1,description="this is test case used to to the registration.",dataProvider = "RegistrationData", dataProviderClass = ExcelUtils.class)
    public void registerNewUser(String firstName, String lastName, String userName, String password, String confirmPassword, String gender) {
        RegisterPageObject regPage = new RegisterPageObject(driver);
     //   LoginPage loginPage=new LoginPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        regPage.register(firstName, lastName, userName, password, confirmPassword, gender);
        Assert.assertTrue(regPage.isRegisterButtonDisplayed());
        LoggerUtils.info("User Register succesfully"); 
//        loginPage.logout();
//        LoggerUtils.info("User logout succesfully");
    }
    
    @Test(priority=2,dependsOnMethods = "registerNewUser",description="this test case used for checking valid username and password",dataProvider = "loginData", dataProviderClass = ExcelUtils.class)
    public void loginToApp(String username, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginToApp(username, password);
        Assert.assertEquals(driver.getTitle(), "Login");
        LoggerUtils.info("User login succesfully");
        loginPage.logout();
        LoggerUtils.info("User logout succesfully");
        
    }    
    
    }
    

    