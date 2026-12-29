package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver){this.driver = driver;}

    By byUser = By.id("user-name");
    By byPassword = By.id("password");
    By byLogin = By.id("login-button");

//    By byTextError = By.xpath("//h3[@data-test='error'");
    By byTextError = By.className("error-message-container error");


    public void Login(String UserName, String Password){
        driver.findElement(byUser).sendKeys(UserName);
        driver.findElement(byPassword).sendKeys(Password);
        driver.findElement(byLogin).click();
    }

    public String LoginError(){
        return driver.findElement(byTextError).getText();
    }


}
