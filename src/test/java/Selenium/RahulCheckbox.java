package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;

public class RahulCheckbox {
    public static void main(String args[]){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        /*List<WebElement> chek = driver.findElements(By.xpath("//input[@type='checkbox']"));
        for(WebElement c : chek){
            if(c.isDisplayed() && c.isEnabled()){
                c.click(); */
        /*Assert.assertFalse(driver.findElement(By.cssSelector("input[value='option1']")).isSelected());
        driver.findElement(By.cssSelector("input[value='option1']")).click();
        Assert.assertTrue(driver.findElement(By.cssSelector("input[value='option1']")).isSelected());
        driver.findElement(By.cssSelector("input[value='option1']")).click();
        Assert.assertFalse(driver.findElement(By.cssSelector("input[value='option2']")).isSelected());
        driver.findElement(By.cssSelector("input[value='option2']")).click();
        Assert.assertTrue(driver.findElement(By.cssSelector("input[value='option2']")).isSelected());
        driver.findElement(By.cssSelector("input[value='option2']")).click();
        Assert.assertFalse(driver.findElement(By.cssSelector("input[value='option3']")).isSelected());
        driver.findElement(By.cssSelector("input[value='option3']")).click();
        Assert.assertTrue(driver.findElement(By.cssSelector("input[value='option3']")).isSelected());
        driver.findElement(By.cssSelector("input[value='option3']")).click(); */

        List<WebElement> chec = driver.findElements(By.xpath("//input[contains(@id, 'checkBoxOption')]"));
        for (int i = 0; i < chec.size(); i++) {
            chec.get(i).click();
            chec.get(i).click();

        }     //a[text()='Gaming']/preceding-sibling::a[text()='Computer Peripherals']//parent::object//child::a[text()='Computer Peripherals']
        }     //Source pai jake phle pause karenge fir xpath nikalenge.
              ////div[@class='_16rZTH']/descendant::a[text()='Audio']


            }
       // }
    //}
//}
