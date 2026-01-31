package pages;

import utils.ExcelUtils;
import utils.ScreenshotUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class FlightResultsPage 
{
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;
    JavascriptExecutor js;

    @FindBy(xpath = "//input[@class='absolute opacity-0 w-full h-full inset-0 cursor-pointer z-1' and @value='quickest']") 
    private WebElement clickingFastest;

    @FindBy(xpath = "(//input[@class='absolute opacity-0 w-full h-full inset-0 cursor-pointer' and @value='selectAll'])[2]") 
    private WebElement selectingAllFlights;

    @FindBy(xpath = "((//div[@class='relative flex flex-col justify-center items-center border border-primary rounded-10 px-15 py-10 w-full h-[86px] bg-primary border-primary']//span[contains(@class,'opacity-0')]//following-sibling::div//p[text()='After 6PM']))[1]") 
    private WebElement after6PMLocator;

    @FindBy(xpath = "//p[@class='body-md text-primary truncate max-w-125 airlineTruncate font-medium']") 
    private List<WebElement> flightNamesList;

    @FindBy(xpath = "(//button[@class='inline-flex justify-center items-center bg-brand-solid text-brand-solid hover:bg-brand-solid-over gap-5px rounded-10 min-h-40 button-md icon-md px-15px pc_w132__NX_Rg'])[1]") 
    private WebElement detailsBtn;

    @FindBy(xpath = "//div[@class='flex justify-between gap-40']//div[@class='flex justify-between']") 
    private List<WebElement> flightInfoRows;

    @FindBy(xpath = "//iframe[contains(@src, 'partytown')]") 
    private WebElement adIframe;

    @FindBy(xpath = "//button[@class='inline-flex justify-center items-center text-brand-outline hover:bg-brand-outline-over border-brand-outline border-1.5 border-solid gap-0.5 rounded-5 button-sm min-h-30px icon-md px-2.5 absolute left-1/2 -translate-x-1/2 hover:bg-transparent opacity-0 cursor-pointer OnboardingSheetLottie_OnboardingSheetInternationalButton__CUHff']") 
    private WebElement adCloseButton;
    
    @FindBy(xpath="//div[@class='text-center']//p[@class='body-sm text-secondary']")
    private WebElement time_Duration;

    public FlightResultsPage(WebDriver driver) 
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Reduced wait for popup
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    public void handleAdPopup() 
    {
        try 
        {
            wait.until(ExpectedConditions.elementToBeClickable(adCloseButton)).click();
            driver.switchTo().defaultContent();
            System.out.println("Result page pop up closed successfully");
        } 
        catch (Exception e) 
        {
            System.out.println("No result page pop up appeared or timed out");
            driver.switchTo().defaultContent(); 
        }
    }

    public void applyFiltersAndExport(String sourceCity, String destCity) throws InterruptedException 
    {
    	String flightName = "No Flights Found / Error";
        String duration = "N/A";
        
        try {
     
    	handleAdPopup();
    	
        Thread.sleep(3000);
        //Clicking Select All Flights
        
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//input[@class='absolute opacity-0 w-full h-full inset-0 cursor-pointer' and @value='selectAll'])[2]")));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", selectingAllFlights);
        actions.moveToElement(selectingAllFlights).click().perform();

        //Clicking After 6PM Filter
        
        wait.until(ExpectedConditions.visibilityOf(after6PMLocator));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", after6PMLocator);
        actions.moveToElement(after6PMLocator).click().perform();
        
        //Click Fastest Option (Filter)
    	
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@class='absolute opacity-0 w-full h-full inset-0 cursor-pointer z-1' and @value='quickest']")));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", clickingFastest);
        actions.moveToElement(clickingFastest).click().perform();

        ScreenshotUtils.takeScreenshot(driver, "Filters_Applied_Page");
        
        wait.until(ExpectedConditions.visibilityOfAllElements(flightNamesList));
        wait.until(ExpectedConditions.visibilityOfAllElements(time_Duration));

        if (!flightNamesList.isEmpty()) 
        {
            flightName = flightNamesList.get(0).getText();
            duration = time_Duration.getText();
        }
        
        
    }
    
    catch(Exception e)
    {
    	System.out.println("Test failed for " + sourceCity + " to " + destCity + ": " + e.getMessage());
        flightName = "FAILED / TIMEOUT";
        duration = "FAILED";
    }
    finally
    {
    	// ALWAYS write to Excel, whether it passed or failed
        ExcelUtils.writeToExcel(flightName, duration, sourceCity, destCity);
    }
    }

    public void printConnectingDetails()
    {

    	
    	WebElement first_Button= wait.until(ExpectedConditions.elementToBeClickable(detailsBtn));
    	js.executeScript("arguments[0].scrollIntoView({block: 'center'});", detailsBtn);
    	actions.moveToElement(first_Button).perform();
        first_Button.click();
        
        ScreenshotUtils.takeScreenshot(driver, "Flights_Details_Page");

        wait.until(ExpectedConditions.visibilityOfAllElements(flightInfoRows));
        
        
        System.out.println("--- Flights: Names and Times ---");
        
        for (WebElement flight : flightInfoRows) 
        {
            System.out.println(flight.getText());
        }
    }
}