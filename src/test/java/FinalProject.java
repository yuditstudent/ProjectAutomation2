import PageObject.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FinalProject {
    WebDriver driver;

    @BeforeEach
    public void StartDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void TestOne(){
        //קריאה לדף הלוגין
        LoginPage loginPage = new LoginPage(driver);
        loginPage.Login("standard_user","secret_sauce");
        // קריאה לדף המוצרים
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.AddProductToCart("Sauce Labs Backpack");
        productsPage.AddProductToCart("Sauce Labs Onesie");
        Assertions.assertEquals(2, productsPage.NumberOnCard());
        productsPage.GoToCart();
        // קריאה לדף של העגלה
        YourCartPage yourCartPage = new YourCartPage(driver);
        Assertions.assertEquals(2, yourCartPage.NumberOnCard());
        yourCartPage.GoToCheckoutPage();
        //קריאה לדף של הזנת פרטים לתשלום
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.Pay();
        //קריאה לדף של סיום תשלום
        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutOverviewPage.OrderCompletion();
        //קריאה לדף של סיום ואישור ההזמנה
        CheckoutCompletePage checkoutCompletePage = new CheckoutCompletePage(driver);
        Assertions.assertTrue(checkoutCompletePage.Verification());
//        Assertions.assertTrue(checkoutCompletePage.Verification());
    }

    @Test
    public void TestTow(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.Login("locked_out_user","secret_sauce");
        Assertions.assertEquals("Epic sadface: Sorry, this user has been locked out.", loginPage.LoginError());
        System.out.println("הבדיקבה בוצעה בהצלחה, אין כניסה למערכת באמצעות יוזר נעול וישנה הודעה מתאימה.");
    }

    @AfterEach
    public void TestFinish(){
        driver.close();
    }


}
