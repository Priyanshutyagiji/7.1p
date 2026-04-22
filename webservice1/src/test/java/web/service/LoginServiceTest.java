package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void setDateValue(WebDriver driver, String dateValue) {
        WebElement dobField = driver.findElement(By.id("dob"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1];", dobField, dateValue);
    }

    @Test
    public void testLoginSuccess() {
        System.setProperty("webdriver.chrome.driver",
                "C:/sit333/chromedriver-win64/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.navigate().to("file:///C:/sit333/7.1p/pages/login.html");
        sleep(2);

        WebElement ele = driver.findElement(By.id("username"));
        ele.clear();
        ele.sendKeys("ahsan");

        ele = driver.findElement(By.id("passwd"));
        ele.clear();
        ele.sendKeys("ahsan_pass");

        setDateValue(driver, "2000-01-01");

        ele = driver.findElement(By.cssSelector("[type=submit]"));
        ele.submit();

        sleep(2);

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        Assert.assertEquals("success", title);

        driver.close();
    }

    @Test
    public void testLoginFailWrongPassword() {
        System.setProperty("webdriver.chrome.driver",
                "C:/sit333/chromedriver-win64/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.navigate().to("file:///C:/sit333/7.1p/pages/login.html");
        sleep(2);

        WebElement ele = driver.findElement(By.id("username"));
        ele.clear();
        ele.sendKeys("ahsan");

        ele = driver.findElement(By.id("passwd"));
        ele.clear();
        ele.sendKeys("wrongpass");

        setDateValue(driver, "2000-01-01");

        ele = driver.findElement(By.cssSelector("[type=submit]"));
        ele.submit();

        sleep(2);

        String title = driver.getTitle();
        Assert.assertEquals("fail", title);

        driver.close();
    }

    @Test
    public void testLoginFailWrongDob() {
        System.setProperty("webdriver.chrome.driver",
                "C:/sit333/chromedriver-win64/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.navigate().to("file:///C:/sit333/7.1p/pages/login.html");
        sleep(2);

        WebElement ele = driver.findElement(By.id("username"));
        ele.clear();
        ele.sendKeys("ahsan");

        ele = driver.findElement(By.id("passwd"));
        ele.clear();
        ele.sendKeys("ahsan_pass");

        setDateValue(driver, "1999-01-01");

        ele = driver.findElement(By.cssSelector("[type=submit]"));
        ele.submit();

        sleep(2);

        String title = driver.getTitle();
        Assert.assertEquals("fail", title);

        driver.close();
    }
}