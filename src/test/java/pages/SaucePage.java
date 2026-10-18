package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SaucePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//input[@id='user-name']")
    private WebElement txtUser;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement txtPass;

    @FindBy(xpath = "//input[@id='login-button']")
    private WebElement btnLogin;

    @FindBy(xpath = "//div[@class='app_logo']")
    private WebElement sidebarLink;

    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Bike Light']")
    private WebElement productoBikeLight;

    @FindBy(xpath = "//button[@id='add-to-cart']")
    private WebElement addCarrito;

    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    private WebElement verCarrito;

    @FindBy(xpath = "//button[@id='checkout']")
    private WebElement checkoutButton;

    @FindBy(xpath = "//input[@id='first-name']")
    private WebElement fieldNombres;

    @FindBy(xpath = "//input[@id='last-name']")
    private WebElement fieldApellidos;

    @FindBy(xpath = "//input[@id='postal-code']")
    private WebElement fieldZipPostal;

    @FindBy(xpath = "//input[@id='continue']")
    private WebElement buttonFinish;

    public SaucePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }


    public void open(String url) {
        driver.get(url);
    }

    public void enterUsername(String user) {
        txtUser.sendKeys(user);
    }

    public void enterPassword(String pass) {
        txtPass.sendKeys(pass);
    }

    public void clickLogin() {
        btnLogin.click();
    }

    public void validoIngresoSauce() {
        wait.until(ExpectedConditions.visibilityOf(sidebarLink));
    }

    public void seleccionoElProductoSauceLabsBikeLight() {
        productoBikeLight.click();
    }

    public void seleccionoAgregarCarro() {
        addCarrito.click();
        verCarrito.click();
    }

    public void seleccionoCheckout() {
        checkoutButton.click();
    }

    public void escriboMiNombre(String arg0) {
        fieldNombres.sendKeys(arg0);
    }

    public void escriboMiApellido(String arg0) {
        fieldApellidos.sendKeys(arg0);
    }

    public void escriboMiZipPostal(String arg0) {
        fieldZipPostal.sendKeys(arg0);
    }

    public void SeleccionoContinuar() {
        buttonFinish.click();
    }
}