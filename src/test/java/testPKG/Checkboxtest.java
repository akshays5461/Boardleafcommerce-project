package testPKG;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import basePKG.BASEClss;
import pagePKG.Checkboxpage;
import utilPKG.EXCELutil;

public class Checkboxtest extends BASEClss {

	@Test
	public void verifyLoginWithValidCred() throws InterruptedException {

		test = extent.createTest("verifyLoginWithValidCred Test");
		test.info("Starting Checkbox Test");

		Checkboxpage box = new Checkboxpage(driver);

		box.login("Rahul@gmail.com", "BC123456");
		test.pass("Login successful");
		box.setvalue("Akshays", "dreen street", "apt 5c", "tvm", "695503", "9087654345");
		test.pass("Form values entered successfully");

		box.State();
		test.pass("State selection successful");
	}
}
