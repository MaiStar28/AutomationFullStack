package playwright;


import com.microsoft.playwright.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic06Button {
    Playwright playwright;
    Browser browser;
    Page page;

    WebDriver driver;

    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false).setSlowMo(50));
        BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1920, 1080) // Hoặc kích thước màn hình máy bạn đang dùng
        );
        page = context.newPage();
    }

    @Test
    public void TC_01_Button() throws InterruptedException {
        page.navigate("https://www.fahasa.com/customer/account/create");

        // Click tab đăng nhập
        page.locator("li.popup-login-tab-login").click();

        Locator loginBtn = page.locator("button.fhs-btn-login");

        // Kiểm tra nút đăng nhập bị disable
        Assert.assertFalse(loginBtn.isEnabled());

        // Lấy background-color qua JavaScript (Playwright trả về định dạng rgb/rgba) và đổi sang HEX
        String rgbColor = (String) loginBtn.evaluate("el => window.getComputedStyle(el).backgroundColor");
        String loginButtonHexa = rgbToHex(rgbColor);
        Assert.assertEquals(loginButtonHexa, "#000000");

        // Nhập thông tin tài khoản
        page.locator("#login_username").fill("mai@gmail.com");
        page.locator("#login_password").fill("maihoang123@");
        Thread.sleep(3000);

        // Kiểm tra nút đăng nhập đã được enable
        Assert.assertTrue(loginBtn.isEnabled());

        // Kiểm tra mã màu background sau khi enable
        String rgbColorActive = (String) loginBtn.evaluate("el => window.getComputedStyle(el).backgroundColor");
        String loginButtonHexaActive = rgbToHex(rgbColorActive);
        Assert.assertEquals(loginButtonHexaActive, "#C92127");
    }

    // Hàm phụ trợ chuyển đổi chuỗi RGB/RGBA sang HEX
    private String rgbToHex(String rgb) {
        if (rgb != null && rgb.startsWith("rgb")) {
            String[] numbers = rgb.replaceAll("[rgba()\\s]", "").split(",");
            int r = Integer.parseInt(numbers[0]);
            int g = Integer.parseInt(numbers[1]);
            int b = Integer.parseInt(numbers[2]);
            return String.format("#%02X%02X%02X", r, g, b);
        }
        return rgb;
    }

    @Test
    public void TC_02_DefaultCheckbox() throws InterruptedException {
        page.navigate("https://demos.telerik.com/kendo-ui/checkbox/index");
        Thread.sleep(6000);
        Locator dualZoneCheckbox = page.locator("//label[text()='Dual-zone air conditioning']/preceding-sibling::span/input");
        dualZoneCheckbox.click();
        Assert.assertTrue(dualZoneCheckbox.isChecked());
        if(dualZoneCheckbox.isChecked()){
            dualZoneCheckbox.click();
        }
        Assert.assertFalse(dualZoneCheckbox.isChecked());

        page.navigate("https://demos.telerik.com/kendo-ui/radiobutton/index");
        Thread.sleep(6000);
        Locator peTrolRadio = page.locator("input#engine3");
        peTrolRadio.click();
        Assert.assertTrue(peTrolRadio.isChecked());
        if(!peTrolRadio.isChecked()){
            peTrolRadio.click();
        }
    }
    @Test
    public void TC_03_ListCheckbox(){
        page.navigate("https://automationfc.github.io/multiple-fields/");
        List<Locator> checkboxs = page.locator("input[type='checkbox']").all();
        //Kiem tra toan boi chua chon
        for(Locator checkbox : checkboxs){
            Assert.assertFalse(checkbox.isChecked());
        }
        //Chon het toan bo
        for(Locator checkbox : checkboxs){
            checkbox.check();
            //checkbox.setChecked(true);
        }
        //Kiem tra toan boi duoc chon
        for(Locator checkbox : checkboxs){
            Assert.assertTrue(checkbox.isChecked());
        }
        //Bo chon toan bo
        for(Locator checkbox : checkboxs){
            checkbox.uncheck();
            //checkbox.setChecked(false);
        }
        //Chon 1 checkbox nao do trong tat ca
        for(Locator checkbox : checkboxs){
            if(!checkbox.isChecked() && checkbox.getAttribute("value").equals("Heart Attack")){
                checkbox.click();
            }
        }
    }
    @Test
    public void TC_04_DefaultCheckbox_Telerik() throws InterruptedException {
        page.navigate("https://demos.telerik.com/kendo-ui/checkbox/index");
        Locator extraEquipment = page.locator("//label[text()='Dual-zone air conditioning']/preceding-sibling::span/input");
        Thread.sleep(4000);
        extraEquipment.click();
        Assert.assertTrue(extraEquipment.isChecked());
        extraEquipment.click();
        Assert.assertFalse(extraEquipment.isChecked());
        page.navigate("https://demos.telerik.com/kendo-ui/radiobutton/index");
        Locator carEngine = page.locator("//label[text()='2.0 Petrol, 147kW']/preceding-sibling::span/input");
        Thread.sleep(4000);
        carEngine.click();
        if(!carEngine.isChecked()){
            carEngine.click();
        }
    }
    @Test
    public void TC_05_CustomCheckbox_Ubuntu() throws InterruptedException {
        page.navigate("https://login.ubuntu.com/");
        Thread.sleep(3000);
        Locator newUserRadio = page.locator("input#id_new_user");
        Locator acceptCheckbox = page.locator("input#id_accept-tos");
        if(!newUserRadio.isChecked()){
            newUserRadio.dispatchEvent("click");
        }
        Assert.assertTrue(newUserRadio.isChecked());
        if(!acceptCheckbox.isChecked()){
            acceptCheckbox.dispatchEvent("click");
        }
        Assert.assertTrue(acceptCheckbox.isChecked());
    }
    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}