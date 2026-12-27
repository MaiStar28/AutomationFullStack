package playwright;


import com.microsoft.playwright.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Topic03CommandMailChimp {
    Playwright playwright;
    Browser browser;
    Page page;

    // Các điều kiện chưa đạt (not-completed)
    String oneLowercaseF = "//li[@class='lowercase-char not-completed']";
    String oneUppercaseF = "//li[@class='uppercase-char not-completed']";
    String oneNumberF = "//li[@class='number-char not-completed']";
    String oneSpecialF = "//li[@class='special-char not-completed']";
    String eightCharactersF = "//li[@class='8-char not-completed']";

    // Các điều kiện đã đạt (completed)
    String oneLowercaseT = "//li[@class='lowercase-char completed']";
    String oneUppercaseT = "//li[@class='uppercase-char completed']";
    String oneNumberT = "//li[@class='number-char completed']";
    String oneSpecialT = "//li[@class='special-char completed']";
    String eightCharactersT = "//li[@class='8-char completed']";
    String mustNotContainUsernameT = "//li[@class='username-check completed']";

    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                .setHeadless(false).setSlowMo(50));
        page = browser.newPage();
    }


    @Test
    public void TC05_Check_All_Selected_Enable_Displayed() {
        page.navigate("https://login.mailchimp.com/signup/");

        Locator emailInput = page.locator("#email");
        Locator newPass = page.locator("#new_password");

        // Nhập email và bấm TAB để tự động điền username
        emailInput.fill("mai@gmail.com");
        emailInput.press("Tab");

        // 1. Nhập số
        newPass.fill("123");
        newPass.press("Tab");

        assertThat(page.locator(oneLowercaseF)).isVisible();
        assertThat(page.locator(oneUppercaseF)).isVisible();
        assertThat(page.locator(oneNumberT)).isVisible();
        assertThat(page.locator(oneSpecialF)).isVisible();
        assertThat(page.locator(eightCharactersF)).isVisible();
        assertThat(page.locator(mustNotContainUsernameT)).isVisible();
        page.waitForTimeout(3000);

        // 2. Nhập chữ thường (fill() trong Playwright sẽ tự động clear nội dung cũ)
        newPass.fill("abcd");
        newPass.press("Tab");

        assertThat(page.locator(oneLowercaseT)).isVisible();
        assertThat(page.locator(oneUppercaseF)).isVisible();
        assertThat(page.locator(oneNumberF)).isVisible();
        assertThat(page.locator(oneSpecialF)).isVisible();
        assertThat(page.locator(eightCharactersF)).isVisible();
        assertThat(page.locator(mustNotContainUsernameT)).isVisible();
        page.waitForTimeout(3000);

        // 3. Nhập chữ hoa
        newPass.fill("ABCD");
        newPass.press("Tab");

        assertThat(page.locator(oneLowercaseF)).isVisible();
        assertThat(page.locator(oneUppercaseT)).isVisible();
        assertThat(page.locator(oneNumberF)).isVisible();
        assertThat(page.locator(oneSpecialF)).isVisible();
        assertThat(page.locator(eightCharactersF)).isVisible();
        assertThat(page.locator(mustNotContainUsernameT)).isVisible();
        page.waitForTimeout(3000);

        // 4. Nhập kí tự đặc biệt
        newPass.fill("@#$");
        newPass.press("Tab");

        assertThat(page.locator(oneLowercaseF)).isVisible();
        assertThat(page.locator(oneUppercaseF)).isVisible();
        assertThat(page.locator(oneNumberF)).isVisible();
        assertThat(page.locator(oneSpecialT)).isVisible();
        assertThat(page.locator(eightCharactersF)).isVisible();
        assertThat(page.locator(mustNotContainUsernameT)).isVisible();
        page.waitForTimeout(3000);

        // 5. Nhập full
        newPass.fill("Abc123@123");
        newPass.press("Tab");

        assertThat(page.locator(oneLowercaseT)).isHidden();
        assertThat(page.locator(oneUppercaseT)).isHidden();
        assertThat(page.locator(oneNumberT)).isHidden();
        assertThat(page.locator(oneSpecialT)).isHidden();
        assertThat(page.locator(eightCharactersT)).isHidden();
        assertThat(page.locator(mustNotContainUsernameT)).isHidden();
        page.waitForTimeout(3000);
    }

    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}