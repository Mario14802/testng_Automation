package org.example.test;


import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;
import java.util.Set;


public class sele {

    @Test
    // navigate
    public void webFormTest() {
        //open browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //navigate
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        //select element
        //web form
        WebElement element = driver.findElement(By.xpath("/html/body/main/div/div/div/h1"));

        //text input
        By text_input = By.id("my-text-id");
        driver.findElement(text_input).click();
        driver.findElement(text_input).sendKeys("mario");



        //password
        By Password=By.name("my-password");
        driver.findElement(Password).click();
        driver.findElement(Password).sendKeys("1234567");
       // Assert.assertTrue(driver.findElement(Password).isEnabled());


        //text area
        By text_area = By.xpath("/html/body/main/div/form/div/div[1]/label[3]/textarea");

        driver.findElement(text_area).click();
        driver.findElement(text_area).sendKeys("mario atef");

        //disapled input
        By disable = By.xpath("/html/body/main/div/form/div/div[1]/label[4]/input");
        Assert.assertFalse(driver.findElement(disable).isEnabled());
    }

    @Test
    public void implicit_test ()
    {
        //open chrome
        WebDriver driver = new ChromeDriver();

        // for impicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //NAVIGATE to the website
        driver.get("https://www.selenium.dev/selenium/web/dynamic.html");
        //find the exact elements
        By BOX = By.id("adder");
        driver.findElement(BOX).click();

        By Red =By.id("box0");
        Assert.assertTrue(driver.findElement(Red).isDisplayed());

    }


    @Test
    public void Explicit_test ()
    {
        //open chrome
        WebDriver driver = new ChromeDriver();


        //NAVIGATE to the website
        driver.get("https://www.selenium.dev/selenium/web/dynamic.html");
        //find the exact elements
        By BOX = By.id("reveal");
        driver.findElement(BOX).click();

        By text_in =By.id("revealed");

        // for Explicit wait
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
        WebElement element =wait.until(ExpectedConditions.elementToBeClickable(By.id("revealed")));
      //  WebElement element =wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("revealed")));
       // Assert.assertTrue(driver.findElement(text_in).isDisplayed());

        driver.findElement(text_in).sendKeys("mario");
    }




}