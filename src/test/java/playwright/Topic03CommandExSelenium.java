package playwright;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic03CommandExSelenium {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                .setHeadless(false).setSlowMo(50));
        page = browser.newPage();
    }


    @Test
    public void TC_01_Verify_Url() {
        page.navigate("http://live.techpanda.org/");
        page.locator("//div[@class='footer']//a[@title='My Account']").click();
        Assert.assertEquals(page.url(), "http://live.techpanda.org/index.php/customer/account/login/");
        page.locator("//a[@class='button']").click();
        Assert.assertEquals(page.url(), "http://live.techpanda.org/index.php/customer/account/create/");
    }

    @Test
    public void TC_02_Verify_Title() {
        page.navigate("http://live.techpanda.org/");
        page.locator("//div[@class='footer']//a[@title='My Account']").click();
        Assert.assertEquals(page.title(),"Customer Login");

        page.locator("//a[@class='button']").click();
        Assert.assertEquals(page.title(),"Create New Customer Account");
        Assert.assertEquals(page.url(), "http://live.techpanda.org/index.php/customer/account/create/");
        page.goBack();
        Assert.assertEquals(page.url(), "http://live.techpanda.org/index.php/customer/account/login/");
        page.goForward();
        Assert.assertEquals(page.title(),"Create New Customer Account");
    }

    @Test
    public void TC_03_Navigate_Function() {
        page.navigate("http://live.techpanda.org/");
        page.locator("//div[@class='footer']//a[@title='My Account']").click();
        page.locator("//a[@class='button']").click();

    }

    @Test
    public void TC_04_GetPage_SourceCode() {
        page.navigate("http://live.techpanda.org/");
        page.locator("//div[@class='footer']//a[@title='My Account']").click();
        Assert.assertTrue(page.content().contains("Login or Create an Account"));
        page.locator("//a[@class='button']").click();
        Assert.assertTrue(page.content().contains("Create an Account"));
    }
    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}