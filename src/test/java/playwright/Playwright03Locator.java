package playwright;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Playwright03Locator {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                .setHeadless(false).setSlowMo(50));
        page = browser.newPage();
        page.navigate("https://opencart.abstracta.us/index.php?route=account/register");
    }


    @Test
    public void TC_01_Role() {
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Continue"));
        page.getByRole(AriaRole.HEADING,new Page.GetByRoleOptions().setName("Account"));
        page.getByRole(AriaRole.RADIO,new Page.GetByRoleOptions().setName("No"));
    }

    @Test
    public void TC_02_Label() {
        page.getByLabel("First Name");
        page.getByLabel("Last Name");
    }

    @Test
    public void TC_03_Placeholder() {
        page.getByPlaceholder("Telephone").fill("05434232");
        page.getByPlaceholder("Password Confirm").fill("Yeeee");

    }

    @Test
    public void TC_04_Text() {
        page.getByText("Your Password");
        page.getByText("First Name");

    }
    //Cách tìm xem có thẻ đó kh: //*[@tilter] //*[@data-testid] //*[@alt]
    @Test
    public void TC_05_AltText() {
        //page.getByAltText("Apple Cinema 30");
    }

    @Test
    public void TC_06_Title() {
        page.getByAltText("My Account");
    }

    @Test
    public void TC_07_TestID() {
        page.getByTestId("login-input");
    }

    @Test
    public void TC_08_XPath() {
        page.locator("//label[contains(string(),'Yes')]/input");
        page.locator("//a[text()='Address Book']");
        page.locator("//input[@id='input-firstname']");
        page.locator("div[@id='content']/h1");
    }

    @Test
    public void TC_09_Css() {
        page.locator("form input#input-firstname");
        page.locator("input[name='agree']");
        page.locator("div#content>h1");
        page.locator("a[href*='account/address']");
        page.locator("input[value='Cotinue']");
    }

    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}