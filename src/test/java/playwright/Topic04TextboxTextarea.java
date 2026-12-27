package playwright;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic04TextboxTextarea {
    Playwright playwright;
    Browser browser;
    Page page;
    String firstName, lastName, fullName, pass, userName, phoneNumber, comment;
    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                .setHeadless(false).setSlowMo(50));
        page = browser.newPage();
        firstName = "mai";
        lastName = "mai";
        fullName = firstName + " " + lastName;
        pass = "1234567m";
        userName = "maiimaii1234";
        phoneNumber = "0362646254";
        comment = "Hoàng Mai share cmt\nVery good\nYes";
    }


    @Test
    public void TC_01_OrangeHRM() {
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        page.locator("xpath=//input[@name='username']").fill("Admin");
        page.locator("xpath=//input[@name='password']").fill("admin123");
        page.locator("xpath=//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']").click();

        page.locator("xpath=//span[text()='PIM']").click();
        page.locator("xpath=//a[text()='Add Employee']").click();

        page.locator("xpath=//input[@name='firstName']").fill(firstName);
        page.locator("xpath=//input[@name='lastName']").fill(lastName);

        String employeeID = page.locator("xpath=//label[text()='Employee Id']/parent::div/following-sibling::div/input").inputValue();

        page.locator("xpath=//div[@class='oxd-switch-wrapper']").click();
        page.locator("xpath=//label[text()='Username']/parent::div/following-sibling::div/input").fill(userName);
        page.locator("xpath=//label[text()='Password']/parent::div/following-sibling::div/input").fill(pass);
        page.locator("xpath=//label[text()='Confirm Password']/parent::div/following-sibling::div/input").fill(pass);
        page.locator("xpath=//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']").click();

        page.waitForSelector("xpath=//input[@name='firstName']");

        //Cách 1:
        Assert.assertEquals(page.locator("xpath=//input[@name='firstName']").inputValue(), firstName);
        Assert.assertEquals(page.locator("xpath=//input[@name='lastName']").inputValue(), lastName);
        Assert.assertEquals(page.locator("xpath=//label[text()='Employee Id']/parent::div/following-sibling::div/input").inputValue(), employeeID);

        //Cách 2:


        page.locator("xpath=//a[text()='Immigration']").click();
        page.locator("xpath=//h6[text()='Assigned Immigration Records']/following-sibling::button").click();
        page.locator("xpath=//label[text()='Number']/parent::div/following-sibling::div/input").fill(phoneNumber);
        page.locator("xpath=//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']").fill(comment);
        page.locator("xpath=//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']").click();

        page.locator("xpath=//i[@class='oxd-icon bi-pencil-fill']").click();

        Assert.assertEquals(page.locator("xpath=//label[text()='Number']/parent::div/following-sibling::div/input").inputValue(), phoneNumber);
        Assert.assertEquals(page.locator("xpath=//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']").inputValue(), comment);

        page.locator("xpath=//div[@class='oxd-topbar-header-userarea']").click();
        page.locator("xpath=//a[text()='Logout']").click();

        page.locator("xpath=//input[@name='username']").fill(userName);
        page.locator("xpath=//input[@name='password']").fill(pass);
        page.locator("xpath=//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']").click();

        page.locator("xpath=//span[text()='My Info']").click();

        Assert.assertEquals(page.locator("xpath=//input[@name='firstName']").inputValue(), firstName);
        Assert.assertEquals(page.locator("xpath=//input[@name='lastName']").inputValue(), lastName);
        Assert.assertEquals(page.locator("xpath=//label[text()='Employee Id']/parent::div/following-sibling::div/input").inputValue(), employeeID);

        page.locator("xpath=//a[text()='Immigration']").click();
        page.locator("xpath=//i[@class='oxd-icon bi-pencil-fill']").click();

        Assert.assertEquals(page.locator("xpath=//label[text()='Number']/parent::div/following-sibling::div/input").inputValue(), phoneNumber);
        Assert.assertEquals(page.locator("xpath=//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']").inputValue(), comment);

    }

    @Test
    public void TC_02_() {

    }

    @Test
    public void TC_03_() {

    }

    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}