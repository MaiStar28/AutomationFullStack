package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Topic10Alert {
    WebDriver driver;
    Alert alert;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void TC_01_Alert() throws InterruptedException {
        driver.get("http://live.techpanda.org/");
        driver.findElement(By.xpath("//a[text()='Mobile']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[@title='Sony Xperia']/ancestor::div[contains(@class,'product-info')]//a[@class='link-compare']")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//span[text()='The product Sony Xperia has been added to comparison list.']")).isDisplayed());
        driver.findElement(By.cssSelector("a[title='IPhone']~div>div.actions a.link-compare")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//span[text()='The product IPhone has been added to comparison list.']")).isDisplayed());
        driver.findElement(By.xpath("//a[text()='Clear All']")).click();
        //Switch vao Alert
        //alert = driver.switchTo().alert();
        //Cho alert xuat hien trong DOM tree. Ham nay có thể vừa chờ vừa switch alert
        alert = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());
        //Get text ra de verifi text title
        Assert.assertEquals(alert.getText(),"Are you sure you would like to remove all products from your comparison?");
        //accept
        alert.accept();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.xpath("//span[text()='The comparison list was cleared.']")).isDisplayed());

    }
    @Test
    public void TC_02_Alert_09() throws InterruptedException {
        driver.get("https://automationfc.github.io/basic-form/index.html");
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        alert = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());
        Thread.sleep(2000);
        Assert.assertEquals(alert.getText(),"I am a JS prompt");
        alert.sendKeys("Automation");
        alert.accept();
        Assert.assertEquals(driver.findElement(By.id("result")).getText(),"You entered: Automation");
    }
    @Test
    public void TC_03_Alert_11() throws InterruptedException {
        //Cách 1: Truyền user/pass vào thẳng link: user:pass@
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        Assert.assertTrue(driver.findElement(By.xpath("//p[contains(text(),'Congratulations! You must have the proper credentials.')]")).isDisplayed());
    }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}

