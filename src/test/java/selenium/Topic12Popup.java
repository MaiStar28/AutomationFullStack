package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Topic12Popup {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void TC_01_FixedPopup_Template() {
        driver.get("https://ngoaingu24h.vn/");
        By loginPopup = By.xpath("//h2[text()='Đăng nhập']/parent::div");
        //kiểm tra popup k hiển thị lúc đầu
        Assert.assertEquals(driver.findElements(loginPopup).size(),0);
        Assert.assertTrue(driver.findElements(loginPopup).isEmpty());

        //Click Đăng nhập
        driver.findElement(By.xpath("//button[text()='Đăng nhập']")).click();
        //kiểm tra popup hiển thị
        Assert.assertTrue(driver.findElement(loginPopup).isDisplayed());
        Assert.assertEquals(driver.findElements(loginPopup).size(),1);
        Assert.assertFalse(driver.findElements(loginPopup).isEmpty());

        driver.findElement(By.xpath("//input[@placeholder='Tài khoản đăng nhập']")).sendKeys("automation");
        driver.findElement(By.xpath("//input[@placeholder='Mật khẩu']")).sendKeys("automation");

        driver.findElement(By.cssSelector("button.close-btn")).click();
        Assert.assertEquals(driver.findElements(loginPopup).size(),0);
    }

    @Test
    public void TC_02_FixedPopup_Implicit() throws InterruptedException {
        driver.get("https://ngoaingu24h.vn/");
        By loginPopup = By.xpath("//h2[text()='Đăng nhập']/parent::div");
        // Ko hiển thị/ ko xuất hiện => element = 0
        // Mất 5s chờ element ko tìm thấy
        List<WebElement> loginPopupElement = driver.findElements(loginPopup);
        Assert.assertEquals(loginPopupElement.size(), 0);
        Assert.assertTrue(loginPopupElement.isEmpty());

        // Click vào Đăng Nhập
        driver.findElement(By.xpath("//button[text()='Đăng nhập']")).click();
        Thread.sleep(1500);

        // Hiển thị
        Assert.assertTrue(driver.findElement(loginPopup).isDisplayed());

        driver.findElement(By.xpath("//form//button[text()='Đăng nhập']")).click();
        Thread.sleep(1500);

        Assert.assertEquals(driver.findElement(By.xpath("//input[@placeholder='Tài khoản đăng nhập']" +
                "/parent::div/following-sibling::div")).getText(), "Vui lòng nhập trường này!");
        Assert.assertEquals(driver.findElement(By.xpath("//input[@placeholder='Mật khẩu']" +
                "/parent::div/following-sibling::div")).getText(), "Vui lòng nhập trường này!");

        driver.findElement(By.cssSelector("button.close-btn")).click();
    }
    @Test
    public void TC_03_FixedPopup_Explicit(){
        driver.get("https://ngoaingu24h.vn/");
        By loginPopup = By.xpath("//h2[text()='Đăng nhập']/parent::div");
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        //Chờ cho element (popup) ko hiển thị
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(loginPopup));

        // Chờ và click vào button Đăng Nhập
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Đăng nhập']"))).click();

        // Chờ cho element (Popup) hiển thị
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(loginPopup));

        driver.findElement(By.xpath("//form//button[text()='Đăng nhập']")).click();

        // Chờ message lỗi hiển thị
        explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Tài khoản đăng nhập']" +
                "/parent::div/following-sibling::div")));

        Assert.assertEquals(driver.findElement(By.xpath("//input[@placeholder='Tài khoản đăng nhập']" +
                "/parent::div/following-sibling::div")).getText(), "Vui lòng nhập trường này!");
        Assert.assertEquals(driver.findElement(By.xpath("//input[@placeholder='Mật khẩu']" +
                "/parent::div/following-sibling::div")).getText(), "Vui lòng nhập trường này!");

        driver.findElement(By.cssSelector("button.close-btn")).click();

        // Chờ cho element (Popup) ko hiển thị
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(loginPopup));
    }
    @Test
    public void TC_04_RandomPopup_Implicit() throws InterruptedException {
        driver.get("https://www.fahasa.com/");
        // Chỉ dành cho việc tìm element (findElement/ findElements)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        By marketingPopup = By.cssSelector("div.brz-container picture");
        List<WebElement> popups = driver.findElements(marketingPopup);
        if (!popups.isEmpty() &&popups.get(0).isDisplayed()) {
            // Tương tác lên Popup
            System.out.println(driver.findElement(By.cssSelector("div.brz-container picture>img")).getDomProperty("src"));

            // Close đi
            driver.findElement(By.cssSelector("div[aria-label='Close popup']")).click();

            // Popup đã close
            Assert.assertEquals(driver.findElements(marketingPopup).size(), 0);
        }

        // Step tiếp theo: Reader'S Bank Series 6
        driver.findElement(By.cssSelector("input#search_desktop")).sendKeys("Reader'S Bank Series 6");
        driver.findElement(By.cssSelector("span.button-search")).click();
        Thread.sleep(1500);
    }

    @Test
    public void TC_05_Random_Popup_Explicit() throws InterruptedException {
        driver.get("https://www.fahasa.com/");
        By marketingPopup = By.cssSelector("div.brz-container picture");
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean isPopupDisplayed;
        // Điều kiện wait
        try {
            explicitWait.until(ExpectedConditions.visibilityOfElementLocated(marketingPopup));
            isPopupDisplayed = true;
        } catch (Exception e) {
            isPopupDisplayed = false;
        }
        System.out.println("Popup hiển thị: " + isPopupDisplayed);
        // Xử lí close popup
        if (isPopupDisplayed) {
            // Close đi
            driver.findElement(By.cssSelector("div[aria-label='Close popup']")).click();
            // Popup ko còn hiển thị
            explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(marketingPopup));
        }
        // Step tiếp theo: Reader'S Bank Series 6
        driver.findElement(By.cssSelector("input#search_desktop")).sendKeys("Reader'S Bank Series 6");
        explicitWait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.button-search"))).click();
        // Wait icon loading biến mất
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.loadingSearch")));
        Assert.assertEquals(driver.findElement(By.cssSelector("div.search-term-text")).getText(), "Reader'S Bank Series 6 (9 kết quả)");
    }

    @AfterClass
    public void afterClass() {
        driver.quit();
   }
}