package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage {
    WebDriver driver;

    public CheckoutCompletePage(WebDriver driver) {this.driver = driver;}

    By byDownloadPDF = By.id("generate-pdf-order");
    By byFinalMassage = By.className("complete-header");
    public void DownloadPDF(){
        driver.findElement(byDownloadPDF).click();
    }

    public boolean Verification(){
        String Massage = driver.findElement(byFinalMassage).getText();
        if (Massage=="Checkout: Complete!")
            return true;
        else
            return false;
    }
}
