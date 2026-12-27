package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic05XPathAxesCssSelector {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void TC_01_XpathAxes() throws InterruptedException {
        driver.get("http://live.techpanda.org/index.php/mobile.html");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[text()='Sony Xperia']/parent::h2/following-sibling::div[@class='actions']/button"));
        driver.findElement(By.xpath("//a[text()='Sony Xperia']/ancestor::li"));
        driver.findElement(By.xpath("//a[text()='Search Terms']/parent::li/preceding-sibling::li"));
        driver.findElement(By.xpath("//a[text()='Sony Xperia']/parent::h2/following-sibling::div[@class='actions']/button"));
    }
    @Test
    public void TC_02_CSSSelector() throws InterruptedException {
        driver.get("http://live.techpanda.org/index.php/customer/account/create/");
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("div.customer-name-middlename>div[class='field name-firstname']"));
        driver.findElement(By.cssSelector("div.customer-name-middlename label[for='firstname']"));
        driver.findElement(By.cssSelector("input#firstname"));
        driver.findElement(By.cssSelector("input.input-text"));
        driver.findElement(By.cssSelector("input[title='Last Name']"));
        driver.findElement(By.cssSelector("input[title='Email Address'][id='email_address']"));
        driver.findElement(By.cssSelector("input[title='Confirm Password'],[id='password']"));
        driver.findElement(By.cssSelector("input:not([id='Last Name'])"));
        driver.findElement(By.cssSelector("button[class*='search-button']"));
        driver.findElement(By.cssSelector("input[class^='checkbox']"));
        driver.findElement(By.cssSelector("a[href$='account/login/']"));
        driver.findElement(By.cssSelector("input#confirmation"));
    }

    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}

