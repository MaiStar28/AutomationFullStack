package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class Topic13ShadowDOM {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void TC_01_() {
        driver.get("https://automationfc.github.io/shadow-dom/");
        // Main
        String linkText = driver.findElement(By.xpath("//a[text()='scroll.html']")).getText();
        System.out.println(linkText);
        // Shadow 1
        WebElement shadowhost = driver.findElement(By.cssSelector("div#shadow_host"));
        SearchContext shadowRoot = shadowhost.getShadowRoot();
        String nestedText = shadowRoot.findElement(By.cssSelector("a[href='scroll.html']")).getText();
        System.out.println(nestedText);
        // Shadow 2
        WebElement nestedShadowHost = shadowRoot.findElement(By.cssSelector("div#nested_shadow_host"));
        SearchContext nestedShadowRoot = nestedShadowHost.getShadowRoot();
        System.out.println(nestedShadowRoot.findElement(By.cssSelector("div#nested_shadow_content>div")).getText());
        // nested text
        System.out.println(shadowRoot.findElement(By.cssSelector("span#shadow_content>span.info")).getText());
        // some text
        System.out.println(driver.findElement(By.xpath("//a[text()='scroll.html']")).getText());
        // scroll.html
        Assert.assertFalse(shadowRoot.findElement(By.cssSelector("input[type='checkbox']")).isSelected());
    }
    @Test
    public void TC_02_() {
        driver.get("https://shop.polymer-project.org/");
        WebElement shopAppElement = driver.findElement(By.xpath("//shop-app"));
        SearchContext shopAppShadowRoot = shopAppElement.getShadowRoot();
        WebElement shopHomeElement = shopAppShadowRoot.findElement(By.cssSelector("shop-home.iron-selected"));
        SearchContext shopHomeShadowRoot = shopHomeElement.getShadowRoot();
        //Get text Show Now
        String menOuterText = shopHomeShadowRoot.findElement(By.cssSelector("div.item>shop-button>a")).getText();
        System.out.println(menOuterText); // Shop Now
        //Đếm button Show Now
        List<WebElement> shopNowButton = shopHomeShadowRoot.findElements(By.cssSelector("div.item>shop-button>a"));
        System.out.println(shopNowButton.size());
        //Click vào 1 button Show Now bất kì
        shopHomeShadowRoot.findElement(By.cssSelector("div.item>shop-button>a[aria-label=\"Men's Outerwear Shop Now\"]")).click();
    }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}

