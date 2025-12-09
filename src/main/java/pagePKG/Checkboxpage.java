package pagePKG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import basePKG.BASEClss;

public class Checkboxpage extends BASEClss {
	 WebDriver driver;
	 @FindBy(xpath="//a[normalize-space()='Login']")WebElement login;
		@FindBy(xpath="//input[@id='username']")WebElement email;
		@FindBy(name="password")WebElement pass;
		@FindBy(xpath="//*[@id=\"login\"]/form/button")WebElement log;
		@FindBy(xpath="//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[4]/a/i")WebElement carts;
		@FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[4]/ul/li[3]/a")WebElement view;
		@FindBy(xpath="//*[@id=\"cart\"]/div[3]/div[1]/div[2]/div[5]/div[1]/a")WebElement checkout;
		@FindBy(id="fullName")WebElement fullname;
		@FindBy(id="addressLine1")WebElement address;
		@FindBy(id="addressLine2")WebElement addresss;
		@FindBy(id="city")WebElement city;
		@FindBy(id="stateProvinceRegion")WebElement state;
		@FindBy(id="postalCode")WebElement code;
		@FindBy(id="phonePrimary")WebElement phno;
		@FindBy(xpath="//*[@id=\"shippingInfo\"]/div/div[2]/div[1]/label/text()")WebElement shipping;
		@FindBy(xpath="//*[@id=\"checkout\"]/div[2]/div/div[1]/div[2]/div[2]/a")WebElement continues;
		


public Checkboxpage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
public void login(String em, String pss) {
	// TODO Auto-generated method stub
	login .click();
	email.sendKeys(em);
	pass.sendKeys(pss);
	log.click();
	carts.click();
	view.click();
	checkout.click();
}
public void setvalue(String fn, String ad, String add, String ci, String co,String ph) {
	// TODO Auto-generated method stub
	fullname.sendKeys(fn);
	address.sendKeys(ad);
	addresss.sendKeys(add);
	city.sendKeys(ci);
	code.sendKeys(co);
	phno.sendKeys(ph);
	
}
public void State() throws InterruptedException {
	Thread.sleep(2000);
	state.click();
	Select s = new Select(state);
	s.selectByValue("AK");
//	Thread.sleep(2000);
//	shipping.click();
	Thread.sleep(5000);
	continues.click();
}
		

}





	



