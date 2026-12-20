package base;

import Utils.ExtentManager;
import Utils.ScreenShotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.*;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
    protected ExtentReports extent;
    protected ExtentTest test;
    protected  BrowserContext context;

    @BeforeMethod
    public void setUp(Method method) {
        extent = ExtentManager.getInstance();
        test = extent.createTest(method.getName());

        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setArgs(List.of("--start-maximized")));
        context=browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
        page = context.newPage();
        page.setDefaultTimeout(4000);
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");


    }

    @AfterMethod
    public void tearDown(ITestResult result) throws IOException {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
            String screenshotPath = ScreenShotUtil.takeSchreenshot(page, result.getName());
            byte[] bytes = Files.readAllBytes(Paths.get(screenshotPath));
            String base64 = Base64.getEncoder().encodeToString(bytes);
            test.addScreenCaptureFromBase64String(base64, "screenshot");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        } else {
            test.skip("Test Skipped");
        }
        extent.flush();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
