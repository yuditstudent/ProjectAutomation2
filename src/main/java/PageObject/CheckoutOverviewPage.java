package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverviewPage {

    WebDriver driver;

    public CheckoutOverviewPage(WebDriver driver) {this.driver = driver;}

    By byFinish = By.id("finish");

    public void OrderCompletion(){
        driver.findElement(byFinish).click();
    }
}
