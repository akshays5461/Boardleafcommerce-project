package pagePKG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PRODUCTclss {
	WebDriver driver;
	@FindBy(xpath="//a[normalize-space()='Login']")WebElement login;
	@FindBy(xpath="//input[@id='username']")WebElement email;
	@FindBy(name="password")WebElement pass;
	@FindBy(xpath="//*[@id=\"login\"]/form/button")WebElement log;
	@FindBy(xpath ="//body/nav[@id='sectionsNav']/div[@class='container-fluid']/div[@id='left-nav']/ul[@class='nav navbar-nav main-menu']/li[@class='dropdown']/a[1]") WebElement Merchandise;
	@FindBy(xpath="//*[@id=\"sort\"]/div") WebElement order;
	@FindBy(xpath ="//*[@id=\"products\"]/div[1]/div/a/div")WebElement product;
	@FindBy(xpath="//div[@class='color-inner Red']") WebElement colour;
	@FindBy(xpath="//select[@class='selectpicker mobile-device']") WebElement size;
	@FindBy(xpath ="//input[@name='itemAttributes[null]']")WebElement name ;
	@FindBy(xpath="//*[@id=\"product-main-button-panel\"]/div[1]/button") WebElement addtocart;
	@FindBy(xpath="//*[@id=\"product_content\"]/div[2]/div[4]/div[2]/div[2]/form/button/i")WebElement wishlist;
	public PRODUCTclss(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void login(String em,String pss) {
		login .click();
		email.sendKeys(em);
		pass.sendKeys(pss);
		log.click();
	}

	public void verifybuttons() throws InterruptedException{
		Thread.sleep(2000);
	    Merchandise.click();
	    Thread.sleep(2000);
	    order.click();
	    Thread.sleep(2000);
		product.click();
		Thread.sleep(2000);
		colour.click();
		size.click();
	}
	public void sizes() {
		Select s = new Select(size);
		s.selectByValue("M");
	}
	    public void setvalue(String na) {
	    	name.sendKeys(na);
	    }
	    public void verify_clickbuttons() throws InterruptedException {
	    Thread.sleep(2000);
	    name.click();
	    Thread.sleep(2000);
		addtocart.click();
		Thread.sleep(2000);
		wishlist.click();
	
	}

}
