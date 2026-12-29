package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class YourCartPage {

    WebDriver driver;

    public YourCartPage(WebDriver driver) {this.driver = driver;}

    By byNumberOnCard = By.className("shopping_cart_badge");
    By byCheckout = By.id("checkout");

    public int NumberOnCard(){
        List<WebElement> number = driver.findElements(byNumberOnCard);
        if (number.size()==0)
            return 0;
        return Integer.parseInt(driver.findElement(byNumberOnCard).getText());
    }

    public void GoToCheckoutPage(){
        driver.findElement(byCheckout).click();
    }

}
