package testPKG;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import basePKG.BASEClss;
import pagePKG.HOMEclss;

public class HOMEtest extends BASEClss {

    @Test
    public void verify_HOMEpg() throws InterruptedException  {
        test = extent.createTest("verify_HOMEpg Test");
        test.info("Starting Home Page Verification");

        HOMEclss home = new HOMEclss(driver);

        Assert.assertTrue(home.verify_Logo().isDisplayed(), "Logo displayed");
        test.pass("Logo displayed");

        Assert.assertTrue(home.verify_Search().isDisplayed(), "Search is displayed");
        test.pass("Search bar displayed");

        home.setvalues("heat clinic mascot");
        test.pass("Search value entered");

        Assert.assertTrue(home.verify_icon().isDisplayed(), "login is displayed");
        test.pass("Login icon displayed");

        Assert.assertTrue(home.verify_language().isDisplayed(), "language is displayed");
        test.pass("Language icon displayed");

        Assert.assertTrue(home.verify_cart().isDisplayed(), "cart is displayed");
        test.pass("Cart icon displayed");

        home.verify_buttons();
        test.pass("Header buttons verified successfully");
    }
}

	

