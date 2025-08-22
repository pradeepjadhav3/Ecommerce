package tests;

import base.BaseTest;
import model.RegisterData;
import pages.LoginPage;
import pages.RegisterPageObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.JsonUtils;
import utils.LoggerUtils;

public class RegisterTest extends BaseTest {
    @Test(dataProvider = "RegistrationDataFromJson", dataProviderClass = JsonUtils.class)
    public void registerNewUser(RegisterData user) {
    	RegisterPageObject regPage = new RegisterPageObject(driver);
        regPage.register(
            user.FirstName,
            user.LastName,
            user.UserName,
            user.Password,
            user.ConfirmPassword,
            user.Gender
        );
        Assert.assertTrue(regPage.isRegisterButtonDisplayed());
        LoggerUtils.info("User Register succesfully using JSON");   
        LoginPage loginPage=new LoginPage(driver);
        loginPage.logout();
        LoggerUtils.info("User logout succesfully");
    }
}
