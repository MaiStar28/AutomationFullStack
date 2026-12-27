package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic03Locator {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://opencart.abstracta.us/index.php?route=account/register");
    }
    @Test
    public void TC_01_ID() {
        driver.findElement(By.id("input-firstname")).sendKeys("Mai");
        driver.findElement(By.id("input-lastname")).sendKeys("Hoàng");
        driver.findElement(By.id("input-email")).sendKeys("mai@gmail.com");
        driver.findElement(By.id("input-telephone")).sendKeys("0687451254");
    }
    @Test
    public void TC_02_Class() {
        driver.findElement(By.className("form-control"));
        driver.findElement(By.className("btn-primary"));
    }
    @Test
    public void TC_03_Name() {
        driver.findElement(By.name("password")).sendKeys("123456");
        driver.findElement(By.name("confirm")).sendKeys("123456");
    }
    @Test
    public void TC_04_Tagname() {
        int linkSize = driver.findElements(By.tagName("a")).size();
        System.out.println("Tagname a number: " + linkSize );
    }
    @Test
    public void TC_05_Link() {
        driver.findElement(By.linkText("Login"));
        driver.findElement(By.linkText("Register"));
        driver.findElement(By.linkText("Forgotten Password"));
        driver.findElement(By.linkText("My Account"));
    }
    @Test
    public void TC_06_PartialLink() {
        driver.findElement(By.partialLinkText("Recurring"));
        driver.findElement(By.partialLinkText("Reward"));
        driver.findElement(By.partialLinkText("Order"));
        driver.findElement(By.partialLinkText("Book"));
    }
    @Test
    public void TC_07_Css() {
        driver.findElement(By.cssSelector("input#input-firstname"));
        driver.findElement(By.cssSelector("a.agree"));
        driver.findElement(By.cssSelector("input[name='password']"));
        int linkSize = driver.findElements(By.cssSelector("a")).size();
        System.out.println("Tagname a number: " + linkSize );
        driver.findElement(By.cssSelector("a[href='https://opencart.abstracta.us:443/index.php?route=account/login']"));
        driver.findElement(By.cssSelector("a[href*='account/login']"));
    }
    @Test
    public void TC_08_XPath() {
        driver.findElement(By.xpath("//input[@id='input-firstname']"));
        driver.findElement(By.xpath("//a[@class='agree']"));
        driver.findElement(By.xpath("//input[@name='password']"));
        int linkSize = driver.findElements(By.xpath("//a")).size();
        System.out.println("Tagname a number: " + linkSize );
        driver.findElement(By.xpath("//a[@href='https://opencart.abstracta.us:443/index.php?route=account/login']"));
        driver.findElement(By.xpath("//a[text()='Login']"));
        driver.findElement(By.xpath("//a[contains(@href,'account/login')]"));
        driver.findElement(By.xpath("//a[contains(text(),'Reward')]"));
    }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}
