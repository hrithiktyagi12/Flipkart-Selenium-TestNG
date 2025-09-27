package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class RadioButton {
    public static void main(String args[]){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        List<WebElement> radio = driver.findElements(By.xpath("//input[@class='radioButton']"));

        for (WebElement r : radio){
            if(r.isDisplayed() && r.isEnabled()){
                r.click();
            }
        }
    }
}
