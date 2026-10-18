package core;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            ChromeOptions options = new ChromeOptions();
            // mvn test -Dheadless=true  (útil en CI / servidores sin pantalla)
            if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
                options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage",
                        "--window-size=1920,1080");
            }
            driver = new ChromeDriver(options);
            if (!Boolean.parseBoolean(System.getProperty("headless", "false"))) {
                driver.manage().window().maximize();
            }
        }
        return driver;
    }

    /** true si ya hay un navegador abierto. Evita abrir Chrome por accidente desde un hook. */
    public static boolean hasDriver() {
        return driver != null;
    }

    public static byte[] takeScreenshot() {
        return ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
    }

    public static void quit() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
