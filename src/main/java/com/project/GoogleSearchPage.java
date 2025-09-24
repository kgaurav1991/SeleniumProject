package com.project;

import com.google.common.annotations.VisibleForTesting;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchPage {
   public WebDriver driver = new ChromeDriver();

   @Test
   public void googleSearch(){
       try {
           driver.get("https://www.google.com");
           driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("Selenium");
           driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys(Keys.TAB);
           driver.findElement(By.xpath("(//input[@value='Google Search'])[2]")).click();
           System.out.println("Click on Google Search button is Successful");
       }catch (Exception e){
           System.out.println(e);
       }finally {
           driver.quit();
       }
   }

}
