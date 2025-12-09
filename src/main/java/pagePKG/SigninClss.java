package pagePKG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SigninClss {
	WebDriver driver;
	@FindBy(xpath ="//a[normalize-space()='Login']") WebElement logo;
	@FindBy(xpath = "//input[@id='customer.emailAddress']") WebElement email;
	@FindBy(xpath="//input[@id='customer.firstName']") WebElement firstname;
	@FindBy(xpath="//input[@id='customer.lastName']") WebElement lastname;
	@FindBy(xpath="//*[@id=\"password\"]")WebElement pass;
	@FindBy(xpath="//input[@id='passwordConfirm']")WebElement confirmpass;
	@FindBy(xpath = "//button[normalize-space()='Register']")WebElement register;

public SigninClss(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements( driver,this);
}
public void iconclick() {
	logo.click();
}
  public void clicks() {
	 // register.click();
  }
public void setvalue(String em,String fi,String la,String pss,String cp) throws InterruptedException {
	email.sendKeys(em);
	firstname.sendKeys(fi);
	lastname.sendKeys(la);
	Thread.sleep(2000);
	pass.sendKeys(pss);
	confirmpass.sendKeys(cp);
}

}


