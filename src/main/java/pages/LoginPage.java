package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); // Initialize elements
	}

	@FindBy(xpath = "//span[text()=' Login ']")
	WebElement loginclick;

	@FindBy(xpath = "//input[@formcontrolname='username']")
	WebElement txtUsername;

	@FindBy(xpath = "//input[@formcontrolname='password']")
	WebElement txtPassword;

	@FindBy(xpath = "//span[text()='Login']")
	WebElement btnLogin;
	
	@FindBy(xpath="//span[text()=' Book Cart ']") 
    private WebElement bookCart;
	
	@FindBy(xpath="/html/body/app-root/app-nav-bar/mat-toolbar/mat-toolbar-row/div[3]/a[1]/mat-icon[2]")
	private WebElement arrowClick;
	
	@FindBy(xpath="//span[text()='Logout']")
	private WebElement logoutUser;
	
	@FindBy(xpath="")
	private WebElement loginErrorMessage;
	
	
//	public WebElement getLoginClick()
//	{
//		return loginclick;
//	}
//	
//	public WebElement getUserName()
//	{
//		return txtUsername;
//	}
//	
//	public WebElement getPassword()
//	{
//		return txtPassword;
//	}
//	
//	public WebElement getLoginBtn()
//	{
//		return btnLogin;
//	}
	

	public void loginToApp(String uname, String pwd) {
		loginclick.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		txtUsername.sendKeys(uname);
		txtPassword.sendKeys(pwd);
		btnLogin.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	  // Login success check
    public boolean isLoginSuccessful() {
        try {
        	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
             wait.until(ExpectedConditions.visibilityOf(bookCart));
            return bookCart.isDisplayed();
        } catch (Exception e) {
            return false;
        }
        
        
}
    // Logout method
    public void logout() {
        try {
            if (arrowClick.isDisplayed()) {
            	logoutUser.click();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Error message check but error is not showing in UI
    public boolean isErrorMessageDisplayed() {
        try {
            return loginErrorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
