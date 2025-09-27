package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoLogin {

    public static void main(String[] args){
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.evershop.io/account/login");
        driver.findElement(By.linkText("Create an account")).click();
        driver.findElement(By.xpath("//input[@name='full_name']")).sendKeys("Hrithik Tyagi");
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("avnsrsec19@gmail.com");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("abcd@123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
}
