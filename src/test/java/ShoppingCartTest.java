import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Random;

public class ShoppingCartTest {
    Random rand = new Random();

    WebDriver driver;

    @BeforeEach
    public void StartDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

    @AfterEach
    public void FinishDriver() {
        driver.close();
    }

    //    בדיקה 1
//    בדיקה האם קימים 6 פריטים למכירה
    @Test
    public void SixItemInCart() {
        List<WebElement> Count_item_state = driver.findElements(By.xpath("//button[text()='Add to cart']"));
        if (Count_item_state.size() == 6)
            System.out.println("6 פריטים מוצעים למכירה");
        else
            System.out.println("אין 6 פריטים שמוצעים למכירה");
    }

    //    בדיקה 2
//    הכנסת שלוש פריטים רנדומליים לעלגה ווידוא כי העגלה מלאה בשלושה פריטים
    @Test
    public void ThreeItem() {
//        הכנסת שלושה פריטים רנדומליים לעגלה
        List<WebElement> Count_item_state = driver.findElements(By.xpath("//button[text()='Add to cart']"));
        for (int i = 0; i < 3; i++) {
            int a = rand.nextInt(0,6);
            Count_item_state.get(a).click();
        }
//        מעבר לעגלת קניות
        driver.findElement(By.className("shopping_cart_link")).click();
//        בדיקה כי העגלה מלאה בשלושה פריטים
        List<WebElement> Count_item_in_cart = driver.findElements(By.xpath("//button[text()='Remove']"));
        if (Count_item_in_cart.size() == 3)
            System.out.println("3 פריטים נמצאים בעגלה");
        else
            System.out.println("אין 3 פריטים בעגלה");
//        הסרת הפריטים אחד לאחד
        for (int i = 0; i < Count_item_in_cart.size(); i++) {
            driver.findElement(By.xpath("//button[text()='Remove']")).click();
        }
//        בדיקה כי העגלה ריקה
        Count_item_in_cart = driver.findElements(By.xpath("//button[text()='Remove']"));
        if (Count_item_in_cart.size() == 0)
            System.out.println("העגלה ריקה");
        else
            System.out.println("שגיאה העגלה מכילה פריטים");
    }

    //    בדיקה 3
    @Test
    public void ItemOfPrice() {
        List<WebElement> ItemName = driver.findElements(By.className("inventory_item_name"));
        List<WebElement> ItemPrice = driver.findElements(By.className("inventory_item_price"));
        for (int i = 0; i < ItemName.size(); i++) {
            System.out.println("שם המוצר: " + ItemName.get(i).getText() + " ומחירו: " + ItemPrice.get(i).getText());
        }
    }
}
