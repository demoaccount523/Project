package pages;

import org.openqa.selenium.*;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.ConfigReader;
import utils.ScreenshotUtils;
import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

public class LandingPage 
{
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "wiz-iframe-intent") 
    private WebElement intentIframe;
    
    @FindBy(id = "closeButton")
    private WebElement closePopupButton;
    
    @FindBy(xpath = "//div[@class='flex justify-between items-center relative w-full h-full  block']")
    private WebElement fromFieldContainer;
    
    @FindBy(xpath = "//div[@class='flex flex-grow items-center']/label[text()='From']/following-sibling::input")
    private WebElement fromInput;
      
    @FindBy(xpath = "//div[@class='flex-1 h-full flex flex-col justify-center px-15 py-10 ']//span[text()='To']") 
    private WebElement toFieldContainer;
    
    @FindBy(xpath = "//div[@class='flex flex-grow items-center']//label[text()='To']//following-sibling::input") 
    private WebElement toInput;
       
    @FindBy(xpath = "//div[@class='flex justify-between items-center relative w-full h-[60px] justify-center border-b-4 lg:min-h-[60px] border-transparent']") 
    private WebElement calendarContainer;
    
    @FindBy(xpath = "//div[@class='flex items-center !border-none']") 
    private WebElement travelerContainer;
    
    @FindBy(xpath = "//div[@class='flex gap-10']//div[@class='text-primary hover:bg-neutral-outline-over border-neutral-outline cursor-pointer min-h-30px icon-md body-sm inline-flex items-center font-normal rounded-full px-1 border border-solid'][2]") 
    private WebElement travelerOption;
    
    @FindBy(xpath = "//button[@class='inline-flex justify-center items-center bg-brand-solid text-brand-solid hover:bg-brand-solid-over gap-5px rounded-10 min-h-50px button-lg icon-md px-20 pr-15px rounded-none rounded-r-10 text-2xl w-[160px] pl-[25px]']") 
    private WebElement searchButton;
    
    public LandingPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
        
    }
    

    public void performSearch(String from, String To) throws InterruptedException 
    {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//using implicit wait
    	try 
        {
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(intentIframe));
            wait.until(ExpectedConditions.elementToBeClickable(closePopupButton)).click();
            System.out.println("The First Pop-Up is closed");
            driver.switchTo().defaultContent();
        } 
        catch (Exception e) 
        {
            System.out.println("No Pop-Up appeared");
        	driver.switchTo().defaultContent();
        }
        
        wait.until(ExpectedConditions.elementToBeClickable(fromFieldContainer)).click();
        
        wait.until(ExpectedConditions.visibilityOf(fromInput)).sendKeys(from);   
        
        String from_xpath="(//div[contains(@class,'block truncate')]/p/span[contains(text(),'"+from+"')])[1]";
        
        driver.findElement(By.xpath(from_xpath)).click();
        
        wait.until(ExpectedConditions.visibilityOf(toInput)).sendKeys(To);
       
        String to_xpath="(//div[contains(@class,'block truncate')]/p/span[contains(text(),'"+To+"')])[1]";

        driver.findElement(By.xpath(to_xpath)).click();
        
        String today = String.valueOf(LocalDate.now().getDayOfMonth());//Getting the present Day 
        
        String todayXpath ="//div[@class='react-calendar react-calendar--doubleView px-20 xl:my-0 xl:px-20 xl:pt-10 mt-15']//div[@class='react-calendar__month-view'][1]//div[@class='react-calendar__month-view__days']//abbr[normalize-space()='"+today+"']";
        
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(todayXpath))).click();

        wait.until(ExpectedConditions.elementToBeClickable(travelerContainer)).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(travelerOption)).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
}