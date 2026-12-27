package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic08DefalutDropdown {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void TC_01_Sauce() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));
        //Dropdown kh phair multiple
        Assert.assertFalse(sortDropdown.isMultiple());
        //Chon
        sortDropdown.selectByIndex(0); //gia tri 1
        //sortDropdown.selectByValue("az");
        //sortDropdown.selectByContainsVisibleText("A to Z");
        //sortDropdown.selectByVisibleText("Quang Lich");
        //Bo chon
        //sortDropdown.deselectAll();
        //sortDropdown.deselectByIndex(0);
        //sortDropdown.deselectByValue("1");
        //sortDropdown.deSelectByContainsVisibleText("Quang");
        //sortDropdown.deselectByVisibleText("Quang Lich");
        //Verify xem chon dung kh
        Assert.assertEquals(new Select(driver.findElement(By.className("product_sort_container"))).getFirstSelectedOption().getText(),"Name (A to Z)");
    }
    @Test
    public void TC_02_Rode() throws InterruptedException {
        driver.get("https://rode.com/en-au/support/where-to-buy");
        Select countryDropdown = new Select(driver.findElement(By.id("country")));
        Assert.assertFalse(countryDropdown.isMultiple());
        countryDropdown.selectByVisibleText("Vietnam");
        driver.findElement(By.id("map_search_query")).sendKeys("Ha Noi");
        driver.findElement(By.xpath("//button[text()='Search']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[text()='Search']")).click();
        //cho cho 13 thang dealer xuat hien trong 13s
        //Lay het cac dealer vao 1 ds
        List<WebElement> dealerList = new WebDriverWait(driver, Duration.ofSeconds(13))
                .until(ExpectedConditions.numberOfElementsToBe(By.xpath("//button[text()='Dealers']/following-sibling::div/h4"),13));
        Assert.assertEquals(dealerList.size(),13);
        for(WebElement dealer : dealerList){
            System.out.println("Dealer name = "+dealer.getText());
        }
    }

    @Test
    public void TC_03_Rode() throws InterruptedException {
        driver.get("https://rode.com/en-au/support/where-to-buy");
        Select countryDropdown = new Select(driver.findElement(By.id("country")));
        Assert.assertFalse(countryDropdown.isMultiple());
        countryDropdown.selectByVisibleText("Vietnam");
        WebElement searchInput = driver.findElement(By.id("map_search_query"));
        searchInput.clear();
        searchInput.sendKeys("Ha Noi");
        driver.findElement(By.xpath("//button[text()='Search']")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        List<WebElement> dealerList = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[contains(@class, 'results')]//h4 | //div[contains(@class, 'dealer')]//h4"))
        );
        System.out.println("Số lượng dealer tìm thấy: " + dealerList.size());
        for(WebElement dealer : dealerList){
            System.out.println("Dealer name = " + dealer.getText());
        }
    }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}

