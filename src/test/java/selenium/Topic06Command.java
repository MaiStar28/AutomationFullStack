package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Topic06Command {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void TC_01_WebBrowser() {
        driver.get("https://www.facebook.com/"); //Mở ra 1 URL bât kì
        driver.close(); //đóng tab hiện ta
        driver.quit(); //đóng browser
        driver.findElement(By.name("")); //tìm element ở page hiện tại
        driver.findElements(By.name("")); //tìm n element ở page hiện tại
        Assert.assertEquals(driver.getTitle(),"Home"); //lấy ra title của page hiện tại
        driver.getPageSource(); //lấy ra source code của page hiện tại (html/css/js/jquery)
        driver.getCurrentUrl(); //lấy ra url của page hiện tại
        driver.getWindowHandles(); //lấy ra tất cả id của tab window đang có
        driver.getWindowHandle(); //lấy ra id của tab window hiện tại
        driver.manage().window().maximize(); //phong to trinh duyet xuong thanh taskbar
        driver.manage().window().minimize(); //thu nho trinh duyet xuong thanh taskbar
        driver.manage().window().fullscreen(); //toan man hinh
        driver.manage().window().getSize(); //lay ra W, H cuar man hinh
        driver.manage().window().setSize(new Dimension(1920,1080)); //mo browser voi W,H da set 1920x1080
        driver.manage().window().getPosition(); //lay ra vi tri cua browser so voi man hinh
        driver.manage().window().setPosition(new Point(0,0)); //set vi tri cua browser so voi man hinh
        driver.manage().getCookies(); //lay ra cookies cua phien hien tai
        //driver.manage().addCookie(); //gan cookies vao tab hien tai
        //driver.manage().deleteCookie(); //xoa cookies bat kif

        //wait ngầm định để tìm element
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
        driver.manage().timeouts().getImplicitWaitTimeout();

        //wait ngầm định để thực thi JS
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(15));
        driver.manage().timeouts().getScriptTimeout();

        //wait ngầm định để pade load xong
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().getPageLoadTimeout();

        driver.manage().logs().get("");
        driver.manage().logs().getAvailableLogTypes();

    }
    @Test
    public void TC_02_WebElement(){
        WebElement mailTextbox = driver.findElement(By.cssSelector(""));
        mailTextbox.click(); //click vao 1 element
        mailTextbox.clear(); //xoa du lieu dang co truoc khi nhap moi
        mailTextbox.sendKeys("mai@gmail.com"); //nhap du lieu
        mailTextbox.isDisplayed(); //ktra 1 element co dang hien thi hay k, ap dung cho tat ca element
        Assert.assertTrue(mailTextbox.isDisplayed()); //mong muon element nay co hien thi
        Assert.assertFalse(mailTextbox.isDisplayed()); //mong muon element nay k hien thi
        Assert.assertFalse(mailTextbox.isEnabled()); //mong muon element nay co thao tac dc hay k
        Assert.assertFalse(mailTextbox.isSelected()); //xem element nay co duoc chon hay k (Checkbox, Radio, Dropdown)
        mailTextbox.getText(); //tra ve text cua element ke ca element con
        mailTextbox.getAttribute("");
        mailTextbox.getDomAttribute("");
        mailTextbox.getDomProperty("");
        mailTextbox.getCssValue("font-size"); //15px //lay ra dc gia tri trong css cua element do nhu background color/font/size/color

        mailTextbox.getLocation(); //lay ra toa do cua element so voi man hinh
        Point textLocation = mailTextbox.getLocation();
        textLocation.getX();
        textLocation.getY();

        mailTextbox.getRect(); //bao gom ca Dimension va Point
        Rectangle textRect = mailTextbox.getRect();
        textRect.getDimension();
        textRect.getPoint();

        mailTextbox.getSize(); //lay ra kich thuoc cua element (rongxcao)
        Dimension textSize = mailTextbox.getSize();
        textSize.getHeight();
        textSize.getWidth();

        mailTextbox.getTagName(); //lay ra tagname cua element do
        mailTextbox.submit(); //click button





    }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}

