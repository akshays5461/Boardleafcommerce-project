package testPKG;

import org.testng.annotations.Test;
import basePKG.BASEClss;
import pagePKG.Addtocartpage;

public class Addtocartest extends BASEClss {

    @Test
    public void verifyaddtocart() throws InterruptedException {
        test = extent.createTest("verifyaddtocart");
        Addtocartpage carts = new Addtocartpage(driver);
        test.info("Starting Add to Cart Test");
        carts.login("Rahul@gmail.com", "BC123456");
        test.pass("Login successful");
        carts.verify_buttns();
        test.pass("Buttons verified successfully");
        carts.verifyclk();
        test.pass("Add to cart click verified");
    }


}
