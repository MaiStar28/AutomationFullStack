package playwright;


import com.microsoft.playwright.*;
import com.microsoft.playwright.options.SelectOption;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic05CustomDropdown {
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

    public void selectDropdownItem(String parentLocator, String childLocator, String textItem){
        //Click vào dropdown
        page.locator(parentLocator).click();
        //Duyet qua het tat car item
        Locator allItem = page.locator(childLocator);
        for (int i=0;i<allItem.count();i++){
            Locator item = allItem.nth(i);
            if(item.innerText().equals(textItem)){
                item.click();
                break;
            }
        }
    }
    public void editDropdownItem(String parentLocator, String childLocator, String textItem){
       page.locator(parentLocator).fill(textItem);
        //Duyet qua het tat car item
        Locator listItem = page.locator(childLocator);
        for (int i=0;i<listItem.count();i++){
            Locator item = listItem.nth(i);
            if(item.innerText().equals(textItem)){
                item.click();
                break;
            }
        }
    }
    @Test
    public void TC_01_Jquery() {
        page.navigate("https://jqueryui.com/resources/demos/selectmenu/default.html");
        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Medium");
        Assert.assertEquals(page.locator("span#speed-button>span.ui-selectmenu-text").textContent(),"Medium");
    }
    @Test
    public void TC_02_ReactJS() throws InterruptedException {
        page.navigate("https://react.semantic-ui.com/maximize/dropdown-example-selection/");
        selectDropdownItem("div.dropdown","div.item>span.text","Stevie Feliciano");
        Assert.assertEquals(page.locator("div.divider.text").textContent(), "Stevie Feliciano");
        Thread.sleep(2000);

        selectDropdownItem("div.dropdown","div.item>span.text","Jenny Hess");
        Assert.assertEquals(page.locator("div.divider.text").textContent(), "Jenny Hess");
        Thread.sleep(2000);
    }
    @Test
    public void TC_03_VueJS() throws InterruptedException {
        page.navigate("https://mikerodham.github.io/vue-dropdowns/");
        selectDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","Third Option");
        Assert.assertEquals(page.locator("li.dropdown-toggle").textContent(), "Third Option");
        Thread.sleep(2000);

        selectDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","First Option");
        Assert.assertEquals(page.locator("li.dropdown-toggle").textContent(), "First Option");
        Thread.sleep(2000);
    }

    @Test
    public void TC_04_Editable() throws InterruptedException {
        page.navigate("https://react.semantic-ui.com/maximize/dropdown-example-search-selection/");
        editDropdownItem("input.search","div.item>span.text","Albania" );
        Assert.assertEquals(page.locator("div.divider.text").textContent(), "Albania");
        Thread.sleep(2000);
    }
    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}