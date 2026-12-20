package Tests;

import base.BaseTest;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.Loginpage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class loginTest2 extends BaseTest {
    @Test
    public void Login() {
        test.info("Navigating to orange HRM");
        Loginpage loginpage=new Loginpage(page);
        HomePage homePage=new HomePage(page);
        test.info("Sucessfully login to site");
        loginpage.loginButton("Admin","admin123");
        test.info("landing on home page New change");
        homePage.clickTimeLink();

    }
    @Test
    public void LoginSkipeed() {
        test.info("login Test Skipped");
        throw new SkipException("Skipping Test");


    }
    @Test
    public void LoginFail() {
        //test.info("Navigating to orange HRM");
        Loginpage loginpage=new Loginpage(page);
        HomePage homePage=new HomePage(page);
        test.info(" login failed to site");
        loginpage.loginButton("Admin","admin@123");
     //   test.info("landing on home page");
        homePage.clickTimeLink();

    }
}
