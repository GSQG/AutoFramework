package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private final WebDriver driver;

    private final By txtUser = By.xpath("//input[@id='user-name']");
    private final By txtPass = By.xpath("//input[@id='password']");
    private final By btnLogin = By.xpath("//input[@id='login-button']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String url) {
        driver.get(url);
    }

    public void enterUsername(String user) {
        driver.findElement(txtUser).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(txtPass).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(btnLogin).click();
    }
}
