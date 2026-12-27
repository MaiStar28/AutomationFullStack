package playwright;


import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Locale;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Topic03CommandLocator {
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
    public void TC_01_CommandLocator() {
        //Locator Chaining
        Locator footerLink = page.locator("div.footer");
        Locator myAcc = footerLink.locator("footerLink");

        //Loc 1 dong trong table co text la Mai Hoang de click Edit
        Locator row = page.locator("div.oxd-table-row").filter(new Locator.FilterOptions().setHasText("Mai Hoang"));
        row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Edit")).click();

        //Lay phan tu thu n trong danh sach
        Locator rows = page.locator("div.oxd-table-row");
        rows.nth(0); //lay dong dau tien
        rows.first(); //lay dong dau tien
        rows.nth(2); //lay dong thu 3
        rows.nth(3).click(); //chon/click vao dong thu 4
        rows.nth(row.count()-1); //lay dong cuoi cung
        rows.last(); //lay dong cuoi cung
        page.locator("div.delete").first().click(); //click nut Delete cua dong dau tien trong danh sach

        //Lay ra tat ca o input
        List<Locator> textInput = page.locator("//input").all();

        //Lay ra element co class la oxt-save va text Save
        Locator saveButton = page.locator("button.oxt-save").and(page.getByText("Save"));

        //Lay ra element co class la oxt-edit hoac text Delete
        Locator editButton = page.locator("button.oxt-edit").or(page.getByText("Delete"));

        //An phim nao do
        Locator searchBox = page.locator("//input[@id='']");
        searchBox.press("Ctrl + A");
        //Dua checkbox ve trang thai mong muon
        Locator checkBox = page.locator("//input[@id='']");
        checkBox.setChecked(true);
        assertThat(checkBox).isChecked();
        searchBox.inputValue();
        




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