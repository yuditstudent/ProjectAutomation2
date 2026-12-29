package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        כניסה לאתר
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
//        כניסה עם משתמש רגיל
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
//        הוספת 2 פריטים לעגלה
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket")).click();
//        וידוא של מספר 2 ליד העגלה
        String shoppingCartBadge = driver.findElement(By.className("shopping_cart_badge")).getText();
        System.out.println("כמות הפריטים בעגלה:" + shoppingCartBadge);
//        מעבר לעגלה
        driver.findElement(By.className("shopping_cart_link")).click();
//        וידוא היכנסות לעמוד הבית
        String title = driver.findElement(By.xpath("//span[@class='title']")).getText();
        System.out.println("כעת אני נמצאת בדף:" + title);
//        לחיצה על הכפתור continue-shopping
        driver.findElement(By.id("continue-shopping")).click();
//        הסרת הפריטים מהעגלה
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();
        driver.findElement(By.id("remove-sauce-labs-fleece-jacket")).click();
//        סיום
        System.out.println("סיום");
        driver.close();


    }
}