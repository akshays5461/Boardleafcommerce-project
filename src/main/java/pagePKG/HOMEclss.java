package pagePKG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HOMEclss {
	WebDriver driver;
	@FindBy(xpath ="//img[@alt='The Heat Clinic Home']")WebElement logo;
	@FindBy(xpath="//input[@placeholder='search']")WebElement Search;
	@FindBy(xpath="//a[normalize-space()='Login']")WebElement icon;
	@FindBy(xpath="//b[@class='caret']")WebElement language;
	@FindBy(xpath="//a[@data-param='en_US']")WebElement english;
	@FindBy(xpath="//ul[@class='nav navbar-nav navbar-right']//i[@class='material-icons'][normalize-space()='shopping_cart']")WebElement cart;
	@FindBy(xpath ="//*[@id=\"left-nav\"]/ul/li[1]/a")WebElement home;
	@FindBy(xpath="//*[@id=\"left-nav\"]/ul/li[2]/a")WebElement hotsauce;
	@FindBy(xpath="//*[@id=\"left-nav\"]/ul/li[3]/a/span")WebElement merchandise;
	@FindBy(xpath="//*[@id=\"left-nav\"]/ul/li[4]/a")WebElement clearance;
	@FindBy(xpath="//*[@id=\"left-nav\"]/ul/li[5]/a/span")WebElement giftcard;
	@FindBy(xpath="//*[@id=\"carousel-slider-generic\"]/a[2]/i")WebElement nextimage;
	@FindBy( xpath="//span[normalize-space()='About Us']")WebElement Aboutus;
	@FindBy(xpath="//span[normalize-space()='Contact Us']")WebElement contactus;
	@FindBy(xpath="//span[normalize-space()='Privacy Policy']")WebElement policy;
	@FindBy(xpath="//i[@class='fa fa-facebook-official']")WebElement facebook;
	@FindBy(xpath="//div[@aria-label='Close']//i[@class='x1b0d499 x1d69dk1']") WebElement close;
	@FindBy(xpath="/html/body/footer/div[3]/div/a[2]")WebElement instagram;
    @FindBy(xpath="//i[@class='fa fa-linkedin']")WebElement linkedin;
	@FindBy(xpath="//i[@class='fa fa-twitter']")WebElement twitter ;
	@FindBy(xpath="//i[@class='fa fa-youtube-play']")WebElement youtube ;
	@FindBy(xpath="//a[contains(text(),'TV & Audio')]")WebElement TV;
	public HOMEclss(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public WebElement verify_Logo() {
		return logo;
	}
	public WebElement verify_Search() {
		return Search;
	}
	public void setvalues(String se) {
		// TODO Auto-generated method stub
		Search.sendKeys(se);
	}
	public WebElement verify_icon() {
		return icon;
	}
	public WebElement verify_language() {
		return language;
}
	public WebElement verify_cart() {
		return cart;
	}
	
	public void verify_buttons() throws InterruptedException  {
		// TODO Auto-generated method stub
		logo.click();
		Search.click();
		icon.click();
		language.click();
		cart.click();
		home.click();
		hotsauce.click();
		merchandise.click();
		clearance.click();
		giftcard.click();
		home.click();
		nextimage.click();
		Aboutus.click();
	    contactus.click();
		policy.click();
		facebook.click();
		close.click();
		Thread.sleep(2000);
		driver.navigate().back();
		instagram.click();
		driver.navigate().back();
       	linkedin.click();
    	driver.navigate().back();
	    twitter.click();
		driver.navigate().back();
		youtube.click();
		driver.navigate().back();
		logo.click();
		
		
	}
	
		
	}
		
	
