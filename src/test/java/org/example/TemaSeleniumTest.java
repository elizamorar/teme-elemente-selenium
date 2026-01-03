package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class TemaSeleniumTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testOrangeHRMEmployeeContactUpdate() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//span[text()='PIM']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//label[text()='Employee Name']/../..//input")).sendKeys("Linda");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);

        driver.findElement(By.cssSelector(".oxd-table-row div a")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//a[text()='Contact Details']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//label[text()='Mobile']/../..//input")).clear();
        driver.findElement(By.xpath("//label[text()='Mobile']/../..//input")).sendKeys("0722000000");

        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);

        driver.quit();
    }
}

