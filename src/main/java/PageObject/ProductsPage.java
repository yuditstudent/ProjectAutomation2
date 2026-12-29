package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage {

    WebDriver driver;

    By byNumberOnCard = By.className("shopping_cart_badge");
    By byCart = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void AddProductToCart( String ProductName){
        driver.findElement(By.id("add-to-cart-" +ProductName.toLowerCase().replace(" ","-"))).click();
    }

    public int NumberOnCard(){
        List <WebElement> number = driver.findElements(byNumberOnCard);
        if (number.size()==0)
            return 0;
        return Integer.parseInt(driver.findElement(byNumberOnCard).getText());
    }

    public void GoToCart(){
        driver.findElement(byCart).click();
    }
}
