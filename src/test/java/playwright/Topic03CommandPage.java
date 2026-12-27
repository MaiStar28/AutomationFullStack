package playwright;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Topic03CommandPage {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                .setHeadless(false).setSlowMo(50));
        page = browser.newPage();
        page.navigate("https://www.facebook.com/");
    }

    @Test
    public void TC_Command_Page(){
        //Navigation
        page.navigate("http://192.168.51.162:5175/external-requests");
        page.reload();
        page.goBack();
        page.goForward();
        page.url();
        page.title();
        page.waitForURL("**/external-requests");

        //Locator
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Continue"));
        page.getByLabel("First Name");
        page.getByPlaceholder("Telephone").fill("05434232");
        page.getByText("Your Password");
        page.getByAltText("Apple Cinema 30");
        page.getByAltText("My Account");
        page.getByTestId("login-input");
        page.locator("//label[contains(string(),'Yes')]/input");
        page.locator("form input#input-firstname");

        //Action
        page.click("//div[@id='content']/h1");
        page.dblclick("//div[@id='content']/h1");
        page.hover("//div[@id='content']/h1");
        page.focus("");
        page.fill("//div[@id='content']/h1","17");
        page.type("//div[@id='content']/h1","17");
        page.check(""); //dung cho radio input
        page.uncheck("");
        page.selectOption("//div[@id='content']/h1", "S1"); //dung cho chọn select box

        page.dragAndDrop("div#id", "div#id");
        page.setInputFiles("//input[@id='id']", Paths.get("a")); //a: duong dan chua file can upload
        page.setInputFiles("//input[@id='id']", new Path[]{
                Paths.get(""),
                Paths.get("")
        });
        page.textContent("//input[@id='id']");
        page.innerText("//input[@id='id']");
        page.innerHTML("//input[@id='id']");
        page.getAttribute("//input[@id='id']","placeholder");
        page.isVisible("");
        page.isEnabled("");
        page.isDisabled("");
        page.isChecked("");
        page.isEditable("");
        page.waitForSelector("//input[@id='id']", new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(100));
        page.waitForTimeout(5000);


        page.isClosed();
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