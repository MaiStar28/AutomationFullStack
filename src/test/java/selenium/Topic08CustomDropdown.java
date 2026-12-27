package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic08CustomDropdown {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }
    public void selectDropdownItem(String parentLocator, String childLocator, String textItem){
        //Click vào dropdown
        driver.findElement(By.cssSelector(parentLocator)).click();
        //Chờ cho tất cả item được load ra
        //Duyet qua het tat car item
        List<WebElement> listItem = new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(childLocator)));
        for (WebElement item : listItem){
            //Kiem tra label text neu dung thi click
            if(item.getText().equals(textItem)){
                item.click();
                break;
            }
        }
    }
    //Hàm để dùng cho dropdown dạng search
    public void editDropdownItem(String parentLocator, String childLocator, String textItem){
        driver.findElement(By.cssSelector(parentLocator)).clear();
        driver.findElement(By.cssSelector(parentLocator)).sendKeys(textItem);

        //Duyet qua het tat car item
        List<WebElement> listItem = new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(childLocator)));
        for (WebElement item : listItem){
            //Kiem tra label text neu dung thi click
            if(item.getText().equals(textItem)){
                item.click();
                break;
            }
        }
    }
    @Test
    public void TC_01_Jquery() {
        driver.get("https://jqueryui.com/resources/demos/selectmenu/default.html");
        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Medium");
        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Slower");
        selectDropdownItem("span#speed-button","ul#speed-menu div.ui-menu-item-wrapper","Faster");
    }
    @Test
    public void TC_02_ReactJS() throws InterruptedException {
        driver.get("https://react.semantic-ui.com/maximize/dropdown-example-selection/");
        selectDropdownItem("div.dropdown","div.item>span.text","Stevie Feliciano");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(), "Stevie Feliciano");
        Thread.sleep(2000);

        selectDropdownItem("div.dropdown","div.item>span.text","Jenny Hess");
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(), "Jenny Hess");
        Thread.sleep(2000);
    }
    @Test
    public void TC_03_VueJS() throws InterruptedException {
        driver.get("https://mikerodham.github.io/vue-dropdowns/");
        selectDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","Third Option");
        Assert.assertEquals(driver.findElement(By.cssSelector("li.dropdown-toggle")).getText(), "Third Option");
        Thread.sleep(2000);

        selectDropdownItem("li.dropdown-toggle","ul.dropdown-menu a","First Option");
        Assert.assertEquals(driver.findElement(By.cssSelector("li.dropdown-toggle")).getText(), "First Option");
        Thread.sleep(2000);
    }

    @Test
    public void TC_04_Editable() throws InterruptedException {
        driver.get("https://react.semantic-ui.com/maximize/dropdown-example-search-selection/");
        editDropdownItem("input.search","div.item>span.text","Albania" );
        Assert.assertEquals(driver.findElement(By.cssSelector("div.divider.text")).getText(), "Albania");
        Thread.sleep(2000);

    }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}

