package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import org.openqa.selenium.support.Color;

import java.awt.*;
import java.time.Instant;
import java.util.List;

import static java.awt.Color.*;

public class Topic09Button {
    WebDriver driver;
    JavascriptExecutor jSExecutor;
    private org.openqa.selenium.support.ui.ExpectedConditions ExpectedConditions;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        jSExecutor = (JavascriptExecutor) driver;
        driver.manage().window().maximize();
    }
    @Test
    public void TC_01_Button() {
        driver.get("https://www.fahasa.com/customer/account/create");
        driver.findElement(By.cssSelector("li.popup-login-tab-login")).click();
        By loginBtnBy = By.cssSelector("button.fhs-btn-login");
        Assert.assertFalse(driver.findElement(loginBtnBy).isEnabled());
        String loginButtonBrg = driver.findElement(loginBtnBy).getCssValue("background-color");
        Color loginButtonColor = Color.fromString(loginButtonBrg);
        String loginButtonHexa = loginButtonColor.asHex().toUpperCase();
        Assert.assertEquals(loginButtonHexa, "#000000");
        driver.findElement(By.id("login_username")).sendKeys("mai@gmail.com");
        driver.findElement(By.id("login_password")).sendKeys("maihoang123@");
        Assert.assertTrue(driver.findElement(loginBtnBy).isEnabled());
        Assert.assertEquals(Color.fromString(driver.findElement(loginBtnBy).getCssValue("background-color")).asHex().toUpperCase(),"#C92127");
    }
    @Test
    public void TC_02_DefaultCheckbox() throws InterruptedException {
        driver.get("https://demos.telerik.com/kendo-ui/checkbox/index");
        Thread.sleep(6000);
        By dualZoneCheckbox = By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::span/input");
        driver.findElement(dualZoneCheckbox).click();
        Assert.assertTrue(driver.findElement(dualZoneCheckbox).isSelected());
        if(driver.findElement(dualZoneCheckbox).isSelected()){
            driver.findElement(dualZoneCheckbox).click();
        }
        Assert.assertFalse(driver.findElement(dualZoneCheckbox).isSelected());

        driver.get("https://demos.telerik.com/kendo-ui/radiobutton/index");
        Thread.sleep(6000);
        By peTrolRadio = By.cssSelector("input#engine3");
        driver.findElement(peTrolRadio).click();
        Assert.assertTrue(driver.findElement(peTrolRadio).isSelected());
        if(!driver.findElement(peTrolRadio).isSelected()){
            driver.findElement(peTrolRadio).click();
        }
    }
    @Test
    public void TC_03_ListCheckbox(){
        driver.get("https://automationfc.github.io/multiple-fields/");
        List<WebElement> checkboxs = driver.findElements(By.cssSelector("input[type='checkbox']"));
        //Kiem tra toan boi chua chon
        for(WebElement checkbox : checkboxs){
            Assert.assertFalse(checkbox.isSelected());
        }
        //Chon het toan bo
        for(WebElement checkbox : checkboxs){
            if(!checkbox.isSelected()){
                checkbox.click();
            }
        }
        //Kiem tra toan boi duoc chon
        for(WebElement checkbox : checkboxs){
            Assert.assertTrue(checkbox.isSelected());
        }
        //Bo chon toan bo
        for(WebElement checkbox : checkboxs){
            if(checkbox.isSelected()){
                checkbox.click();
            }
        }
        //Chon 1 checkbox nao do trong tat ca
        for(WebElement checkbox : checkboxs){
            if(!checkbox.isSelected() && checkbox.getDomProperty("value").equals("Heart Attack")){
                checkbox.click();
            }
        }
    }
    @Test
    public void TC_04_DefaultCheckbox_Telerik() throws InterruptedException {
        driver.get("https://demos.telerik.com/kendo-ui/checkbox/index");
        By extraEquipment = By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::span/input");
        Thread.sleep(4000);
        driver.findElement(extraEquipment).click();
        Assert.assertTrue(driver.findElement(extraEquipment).isSelected());
        driver.findElement(extraEquipment).click();
        Assert.assertFalse(driver.findElement(extraEquipment).isSelected());
        driver.get("https://demos.telerik.com/kendo-ui/radiobutton/index");
        By carEngine = By.xpath("//label[text()='2.0 Petrol, 147kW']/preceding-sibling::span/input");
        Thread.sleep(4000);
        driver.findElement(carEngine).click();
        if(!driver.findElement(carEngine).isSelected()){
            driver.findElement(carEngine).click();
        }
    }
    @Test
    public void TC_05_CustomCheckbox_Ubuntu() throws InterruptedException {
        driver.get("https://login.ubuntu.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By newUserRadio = By.cssSelector("input#id_new_user");
        By acceptCheckbox = By.cssSelector("input#id_accept-tos");
        if(!driver.findElement(newUserRadio).isSelected()){
            jSExecutor.executeScript("arguments[0].click();", driver.findElement(newUserRadio));
        }

        Assert.assertTrue(driver.findElement(newUserRadio).isSelected());
        if(!driver.findElement(acceptCheckbox).isSelected()){
            jSExecutor.executeScript("arguments[0].click();", driver.findElement(acceptCheckbox));
        }
        Assert.assertTrue(driver.findElement(acceptCheckbox).isSelected());
    }
    @Test
    public void TC_06_CustomCheckbox_GGDox(){
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSfiypnd69zhuDkjKgqvpID9kwO29UCzeCVrGGtbNPZXQok0jA/viewform");
        By canTho = By.xpath("//div[@aria-label='Cần Thơ']");
        Assert.assertEquals(driver.findElement(canTho).getDomAttribute("aria-checked"), "false");
        driver.findElement(canTho).click();
        Assert.assertEquals(driver.findElement(canTho).getDomAttribute("aria-checked"), "true");
    }
    @AfterClass
    public void afterClass() {
        //driver.quit();
    }
}

