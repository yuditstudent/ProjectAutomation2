package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {this.driver = driver;}

    By byFirstName = By.id("first-name");
    By byLastName = By.id("last-name");
    By byPostalCodee = By.id("postal-code");
    By byContinue = By.id("continue");

    public void Pay(){
        driver.findElement(byFirstName).sendKeys("Yehudit");
        driver.findElement(byLastName).sendKeys("Yakobovich");
        driver.findElement(byPostalCodee).sendKeys("718027");
        driver.findElement(byContinue).click();
    }

}
