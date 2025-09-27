package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class Checkboxes {
    public static void main(String[] args){
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.linkText("Checkboxes")).click();
        System.out.println(driver.findElement(By.cssSelector("div[class='example'] h3")).getText());
        Assert.assertTrue(driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).isSelected());
        driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
        Assert.assertFalse(driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).isSelected());
        driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
        Assert.assertFalse(driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).isSelected());
        driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
        Assert.assertTrue(driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).isSelected());
        driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();

    }
}
