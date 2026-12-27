package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import javax.swing.*;
import java.io.*;
import java.nio.charset.Charset;
import java.time.Duration;
import java.util.List;

public class Topic11Actions {
    WebDriver driver;
    Actions actions;
    JavascriptExecutor javascriptExecutor;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();

        actions = new Actions(driver);

        javascriptExecutor = (JavascriptExecutor) driver;

    }
    @Test
    public void TC_01_Hover() {
        driver.get("http://www.myntra.com/");
        actions.moveToElement(driver.findElement(By.xpath("//div[@class='desktop-navContent']//a[text()='Kids']"))).perform();
        actions.click(driver.findElement(By.xpath("//div[@class='desktop-navContent']//a[text()='Home & Bath']")));
        Assert.assertEquals(driver.findElement(By.cssSelector("span.breadcrumbs-crumb")).getText(),"Kids Home Bath");
    }
    @Test
    public void TC_02_Block() {
        driver.get("https://automationfc.github.io/jquery-selectable/");
        List<WebElement> numbers = driver.findElements(By.cssSelector("ol#selectable>li.ui-state-default"));
        actions.clickAndHold(numbers.get(8)).moveToElement(numbers.get(19)).release().perform();
        Assert.assertEquals(driver.findElements(By.cssSelector("ol#selectable>li.ui-selected")).size(),12);
    }
    @Test
    public void TC_03_Random() {
        driver.get("https://automationfc.github.io/jquery-selectable/");
        List<WebElement> numbers = driver.findElements(By.cssSelector("ol#selectable>li.ui-state-default"));
        actions.keyDown(Keys.CONTROL).perform(); //nhấn ctrl
        actions.click(numbers.get(8)).click(numbers.get(10)).click(numbers.get(12)).perform(); //chọn các số cần click
        actions.keyUp(Keys.CONTROL).perform(); //nhả ctrl ra
        Assert.assertEquals(driver.findElements(By.cssSelector("ol#selectable>li.ui-selected")).size(),3);
    }
    @Test
    public void TC_04_DoubleClick() {
        driver.get("https://automationfc.github.io/basic-form/index.html");
        //Nếu chạy bằng trình duyệt Firefox: element k nằm trong viewport
        javascriptExecutor.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//button[text()='Double click me']")));
        actions.doubleClick(driver.findElement(By.xpath("//button[text()='Double click me']"))).perform();
        Assert.assertEquals(driver.findElement(By.id("demo")).getText(),"Hello Automation Guys!");
    }
    @Test
    public void TC_05_RightClick() {
        driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
        actions.contextClick(driver.findElement(By.xpath("//span[text()='right click me']"))).perform();
        //not hover - visible
        Assert.assertTrue(driver.findElement(By.cssSelector("li.context-menu-icon-quit")).isDisplayed());
        actions.moveToElement(driver.findElement(By.cssSelector("li.context-menu-icon-quit"))).perform();
        //hover - visible
        Assert.assertTrue(driver.findElement(By.cssSelector("li.context-menu-icon-quit.context-menu-visible.context-menu-hover")).isDisplayed());
        //click
        driver.findElement(By.cssSelector("li.context-menu-icon-quit")).click();
        driver.switchTo().alert().accept();
        //not visible
        Assert.assertFalse(driver.findElement(By.cssSelector("li.context-menu-icon-quit")).isDisplayed());
    }
    @Test
    public void TC_06_DragAndDrop_HTML4() {
        driver.get("https://automationfc.github.io/kendo-drag-drop/");
        WebElement sourceCircle = driver.findElement(By.cssSelector("div#draggable"));
        WebElement targetCircle = driver.findElement(By.cssSelector("div#droptarget"));
        actions.dragAndDrop(sourceCircle,targetCircle).pause(Duration.ofSeconds(3)).perform();
        Assert.assertEquals(targetCircle.getText(),"You did great!");
        Assert.assertEquals(Color.fromString(targetCircle.getCssValue("background-color")).asHex().toUpperCase(),"#03A9F4");
    }
    @Test
    public void TC_07_DragAndDrop_HTML5() throws IOException {
        driver.get("https://automationfc.github.io/drag-drop-html5/");
        String jsContent = getContentFile(System.getProperty("user.dir")+"\\DragAndDrop\\dragDrop.js");
        javascriptExecutor.executeScript(jsContent);
        //actions.clickAndHold(source).pause(Duration.ofSeconds(3)).moveToElement(target).release().perform();
        //actions.pause(Duration.ofSeconds(3)).perform();
        Assert.assertEquals(driver.findElement(By.cssSelector("div#column-b>header")).getText(),"A" );
        Assert.assertEquals(driver.findElement(By.cssSelector("div#column-a>header")).getText(),"B" );

    }
    @AfterClass
    public void afterClass() {
        //driver.quit();
    }
    public String getContentFile(String filePath) throws IOException {
        Charset cs = Charset.forName("UTF-8");
        FileInputStream stream = new FileInputStream(filePath);
        try {
            Reader reader = new BufferedReader(new InputStreamReader(stream, cs));
            StringBuilder builder = new StringBuilder();
            char[] buffer = new char[8192];
            int read;
            while ((read = reader.read(buffer, 0, buffer.length)) > 0) {
                builder.append(buffer, 0, read);
            }
            return builder.toString();
        } finally {
            stream.close();
        }
    }
}

