package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HerokuLandingpage {
    public static void main(String[] args){
        System.setProperty("WebDriver.chrome.driver", "/Users/hp/Downloads/ChromDriver");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");

        System.out.println(driver.findElement(By.xpath("//h1")).getText());
        System.out.println(driver.findElement(By.xpath("//h2")).getText());

        String[] links = {
                "A/B Testing",
                "Add/Remove Elements",
                "Basic Auth",
                "Broken Images",
                "Challenging DOM",
                "Checkboxes",
                "Context Menu",
                "Digest Authentication",
                "Disappearing Elements",
                "Drag and Drop",
                "Dropdown",
                "Dynamic Content",
                "Dynamic Controls",
                "Dynamic Loading",
                "Entry Ad",
                "Exit Intent",
                "File Download"
        };

        // Use of For each loop.
       for(String landingPage : links){
           driver.findElement(By.linkText(landingPage)).click();
           System.out.println("Opened page: " +landingPage);

           driver.navigate().back();
       }

       driver.quit();
    }
}