package pagePKG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import basePKG.BASEClss;

public class Addtocartpage extends BASEClss{
    WebDriver driver;
    @FindBy(xpath="//a[normalize-space()='Login']")WebElement login;
	@FindBy(xpath="//input[@id='username']")WebElement email;
	@FindBy(name="password")WebElement pass;
	@FindBy(xpath="//*[@id=\"login\"]/form/button")WebElement log;
	@FindBy(xpath="//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[4]/a/i")WebElement carts;
	@FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[4]/ul/li[3]/a")WebElement view;
	@FindBy(xpath="//*[@id=\"cart\"]/div[3]/div[1]/div[2]/div[5]/div[1]/a")WebElement checkout;


public Addtocartpage(WebDriver driver) {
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

	
}


public void verify_buttns() throws InterruptedException {
	// TODO Auto-generated method stub
	Thread.sleep(2000);
	carts.click();
	view.click();
	carts.click();
	view.click();

	}
	public void verifyclk() throws InterruptedException {
	Thread.sleep(2000);
	checkout.click();
}

}


