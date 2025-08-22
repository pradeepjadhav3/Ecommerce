package utils;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

public class TestListener_Allure implements ITestListener {

    private static String getTestMethodName(ITestResult result) {
        return result.getMethod().getMethodName();
    }

    @Attachment(value = "Screenshot", type = "image/png")
    public byte[] saveScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value = "{0}", type = "text/plain")
    public static String saveTextLog(String message) {
        return message;
    }

    @Override
    public void onTestStart(ITestResult result) {
        saveTextLog("Test Started: " + getTestMethodName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        saveTextLog("Test Passed: " + getTestMethodName(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
    	
        WebDriver driver = ((BaseTest) result.getInstance()).driver;  
        saveScreenshot(driver);
        saveTextLog("Test Failed: " + getTestMethodName(result) + " — Screenshot captured!");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        saveTextLog("Test Skipped: " + getTestMethodName(result));
    }

    @Override
    public void onStart(ITestContext context) {
        saveTextLog("Test Suite Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        saveTextLog("Test Suite Finished: " + context.getName());
    }
}
