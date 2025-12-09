package testPKG;

import org.testng.annotations.Test;

import basePKG.BASEClss;
import pagePKG.HOMEclss;
import pagePKG.PRODUCTclss;

public class PRODUCTest extends BASEClss {

    @Test
    public void verifyproduct() throws InterruptedException {
        test = extent.createTest("verifyproduct Test");
        test.info("Starting Product Page Test");

        PRODUCTclss mp = new PRODUCTclss(driver);

        mp.login("Rahul@gmail.com", "BC123456");
        test.pass("Login successful");

        mp.verifybuttons();
        test.pass("Product page buttons verified");

        mp.sizes();
        test.pass("Sizes verified");

        mp.setvalue("Tshirt");
        test.pass("Search value entered successfully");

        mp.verify_clickbuttons();
        test.pass("Product click buttons verified");
    }
}
