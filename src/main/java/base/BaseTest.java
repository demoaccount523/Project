package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import java.time.Duration;

public class BaseTest 
{
    protected WebDriver driver;
    protected WebDriverWait wait;

    public void setup() 
    {
        driver = DriverFactory.createDriver();//calling Driver Creation Method here
        driver.manage().window().maximize();
        int timeout = Integer.parseInt(ConfigReader.getProperty("timeout"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    public void tearDown() 
    {
        if (driver != null) {
            driver.quit();
        }
    }
}