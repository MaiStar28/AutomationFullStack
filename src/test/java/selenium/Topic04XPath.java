package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic04XPath {
    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void XPath() {
        driver.get("https://nhanam.vn/account/register");
        //Tiêu chí chọn: duy nhất - id/class/name - giá trị của attribute phải có nghĩa (liên quan tới element đó)
        //Relative Xpath Format: //tagname[@attribute='value']

        //1. Đối với các element che mất/bị ẩn/không nằm trong viewport (nằm phía dưới hoặc phía trên màn hình đang chạy) / không tìm được thuộc tính trong thẻ là duy nhất => Tìm thuộc tính trong element cha của nó
        driver.findElement(By.xpath("//li[@class='li_menu']//a[@title='Về Nhã Nam']")).click();

        //2. Hàm text()
        driver.findElement(By.xpath("//small[text()='(Nhã Nam sẽ gửi tặng bạn mã ưu đãi 25% vào tháng sinh nhật)']"));

        //3. Hàm contains()
        driver.findElement(By.xpath("//a[contains(text(), 'Hỗ trợ khách hàng')]"));
        driver.findElement(By.xpath("//a[contains(@title,'Hệ thống')]"));
        driver.findElement(By.xpath("//a[contains(@title,'Liên hệ')]"));
        driver.findElement(By.xpath("//ul[@class='list-menu']//a[contains(@href,'tuyen')]"));
        driver.findElement(By.xpath("//a[contains(.,'Nhã')]"));
        driver.findElement(By.xpath("//a[contains(string(),'Nhã')]"));

        //4. Hàm concat()
        // Ví dụ: Hello "Mai", What's happened?
        //xpath: //p[text()=concat('Hello "Mai" What',"'s happened?")]

        //6. Hàm AND OR NOT
        driver.findElement(By.xpath("//input[@id='lastName' and @placeholder='Họ']"));
        driver.findElement(By.xpath("//input[@id='lastName' or @name='firstName']"));


    }
    @Test
    public void XPath2(){
        //7. Hàm Inside-Outside
        driver.get("https://live.techpanda.org/index.php/mobile.html");
        driver.findElement(By.xpath("//li[1]//button[@title='Add to Cart']"));
        driver.findElement(By.xpath("(//button[@title='Add to Cart'])[2]"));

    }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}

