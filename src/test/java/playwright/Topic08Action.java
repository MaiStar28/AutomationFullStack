package playwright;


import com.microsoft.playwright.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.microsoft.playwright.options.MouseButton;

import java.util.Locale;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Topic08Action {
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
    public void TC_01_Hover() {
        page.navigate("https://www.myntra.com/");
        page.locator("//div[@class='desktop-navContent']//a[text()='Kids']").hover();
        page.locator("//div[@class='desktop-navContent']//a[text()='Home & Bath']").click();
        assertThat(page.locator("span.breadcrumbs-crumb")).hasText("Kids Home Bath");
    }

    @Test
    public void TC_02_Block() {
        page.navigate("https://automationfc.github.io/jquery-selectable/");
        Locator numbers = page.locator("ol#selectable>li.ui-state-default");
        numbers.nth(8).hover();
        page.mouse().down();
        numbers.nth(19).hover();
        page.mouse().up();
        assertThat(page.locator("ol#selectable>li.ui-selected")).hasCount(12);
    }

    @Test
    public void TC_03_Random() {
        page.navigate("https://automationfc.github.io/jquery-selectable/");
        Locator numbers = page.locator("ol#selectable>li.ui-state-default");

        page.keyboard().down("Control"); // Nhấn Ctrl
        numbers.nth(8).click();
        numbers.nth(10).click();
        numbers.nth(12).click();
        page.keyboard().up("Control"); // Nhả Ctrl

        assertThat(page.locator("ol#selectable>li.ui-selected")).hasCount(3);
    }

    @Test
    public void TC_04_DoubleClick() {
        page.navigate("https://automationfc.github.io/basic-form/index.html");
        Locator doubleClickBtn = page.locator("//button[text()='Double click me']");
        doubleClickBtn.scrollIntoViewIfNeeded();
        doubleClickBtn.dblclick();
        assertThat(page.locator("#demo")).hasText("Hello Automation Guys!");
    }

    @Test
    public void TC_05_RightClick() {
        page.navigate("http://swisnl.github.io/jQuery-contextMenu/demo.html");
        page.locator("//span[text()='right click me']").click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));

        Locator quitItem = page.locator("li.context-menu-icon-quit");
        // Not hover - visible
        assertThat(quitItem).isVisible();

        quitItem.hover();
        // Hover - visible
        assertThat(page.locator("li.context-menu-icon-quit.context-menu-visible.context-menu-hover")).isVisible();

        // Đăng ký xử lý alert trước khi click
        page.onceDialog(dialog -> dialog.accept());
        quitItem.click();

        // Not visible
        assertThat(quitItem).isHidden();
    }

    @Test
    public void TC_06_DragAndDrop_HTML4() {
        page.navigate("https://automationfc.github.io/kendo-drag-drop/");
        Locator sourceCircle = page.locator("div#draggable");
        Locator targetCircle = page.locator("div#droptarget");

        sourceCircle.dragTo(targetCircle);
        //Cach 2:
        //page.dragAndDrop("div#draggable","div#droptarget");
        page.waitForTimeout(3000);

        assertThat(targetCircle).hasText("You did great!");
        // Kiểm tra màu nền
        String bgColor = targetCircle.evaluate("el => getComputedStyle(el).backgroundColor").toString();
        org.testng.Assert.assertEquals(bgColor, "rgb(3, 169, 244)");
    }

    @Test
    public void TC_07_DragAndDrop_HTML5() {
        page.navigate("https://automationfc.github.io/drag-drop-html5/");

        page.locator("#column-a").dragTo(page.locator("#column-b"));

        assertThat(page.locator("div#column-b>header")).hasText("A");
        assertThat(page.locator("div#column-a>header")).hasText("B");
    }
    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}