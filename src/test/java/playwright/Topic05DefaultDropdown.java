package playwright;


import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.SelectOption;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Locale;

public class Topic05DefaultDropdown {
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
    public void TC_01_() {
        page.navigate("https://www.saucedemo.com/");
        page.getByTestId("user-name").fill("standard_user");
        page.getByTestId("password").fill("secret_sauce");
        page.getByTestId("login-button").click();
        Locator productDropdown = page.locator("select.product_sort_container");
        //Value
        productDropdown.selectOption("za");
        //Assert.assertEquals(productDropdown.inputValue(),"za");
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Name (A to Z)");
        //Text
        productDropdown.selectOption("Name (A to Z)");
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Name (A to Z)");
        //Index
        productDropdown.selectOption(new SelectOption().setIndex(0));
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Name (A to Z)");
        //Value
        productDropdown.selectOption(new SelectOption().setValue("za"));
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Name (A to Z)");
        //Label text
        productDropdown.selectOption(new SelectOption().setLabel("Name (A to Z)"));
        Assert.assertEquals(productDropdown.locator("option:checked").textContent(),"Name (A to Z)");
        //Check multi
        Assert.assertNull(productDropdown.getAttribute("multiple"));
        System.out.println("Dropdown is multiple = " + productDropdown.getAttribute("multiple"));
        Assert.assertEquals(productDropdown.getAttribute("multiple"), "null");
        //Check number item trong dropdown
        Locator productDropdownItem = productDropdown.locator("option");
        System.out.println("Dropdown option = " + productDropdownItem.count());
        Assert.assertEquals(productDropdownItem.count(),4);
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