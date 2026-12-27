package playwright;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Topic07Alert {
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
    public void TC_01_Alert() throws InterruptedException {
        page.navigate("http://live.techpanda.org/");
        page.locator("//a[text()='Mobile']").click();
        Thread.sleep(5000);
        page.locator("//a[@title='Sony Xperia']/ancestor::div[contains(@class,'product-info')]//a[@class='link-compare']").click();
        Assert.assertTrue(page.locator("//span[text()='The product Sony Xperia has been added to comparison list.']").isVisible());
        page.locator("a[title='IPhone']~div>div.actions a.link-compare").click();
        Assert.assertTrue(page.locator("//span[text()='The product IPhone has been added to comparison list.']").isVisible());

        //Viet code xu li alert truoc roi moi click cho alert xuat hien
        page.onceDialog( alert ->{
            //verify la Alert Confirm
            Assert.assertEquals(alert.type(),"confirm");
            //verify message
            Assert.assertEquals(alert.message(),"Are you sure you would like to remove all products from your comparison?");
            //accept alert
            alert.accept();

            //alert.type(); //alert/confirm/prompt
            //alert.message(); //title/text cua alert
            //alert.dismiss(); //cancel alert
            //alert.accept(); //acp alert/confirm
            //alert.accept(""); //acp prompt
            //alert.defaultValue(); //lay ra gia tri mac dinh trong prompt alert
        });

        page.locator("//a[text()='Clear All']").click();
        Thread.sleep(2000);
        Assert.assertTrue(page.locator("//span[text()='The comparison list was cleared.']").isVisible());

    }

    @Test
    public void TC_02_Alert_09() throws InterruptedException {
        page.navigate("https://automationfc.github.io/basic-form/index.html");
        page.onceDialog( alert ->{
            Assert.assertEquals(alert.message(),"I am a JS prompt");

            alert.accept("Automation");
            Assert.assertEquals(page.locator("p#result").textContent(),"You entered: Automation");
        });
        page.locator("//button[text()='Click for JS Prompt']").click();
    }
    @Test
    public void TC_03_Alert_11() throws InterruptedException {
        //Cách 1: Truyền user/pass vào thẳng link: user:pass@
        page.navigate("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        Assert.assertTrue(page.locator("//p[contains(text(),'Congratulations! You must have the proper credentials.')]").isVisible());
    }
    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}