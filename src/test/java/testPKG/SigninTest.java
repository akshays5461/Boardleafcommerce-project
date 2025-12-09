package testPKG;

import org.openqa.selenium.Alert;
import org.testng.annotations.Test;

import basePKG.BASEClss;
import pagePKG.SigninClss;
import utilPKG.EXCELutil;

public class SigninTest extends BASEClss {

    @Test
    public void verifyLoginWithValidCred() throws InterruptedException {

        test = extent.createTest("verifyLoginWithValidCred - SignUp Test");
        test.info("Starting SignUp Test with Excel Data");

        SigninClss signup = new SigninClss(driver);

        String xl = "C:\\Users\\aksha\\Downloads\\Untitled spreadsheet (4).xlsx";
        String Sheet = "Sheet1";

        int rowCount = EXCELutil.getRowCount(xl, Sheet);
        test.info("Total rows found in Excel: " + rowCount);

        System.out.println(rowCount);

        for (int i = 1; i <= rowCount; i++) {

            Thread.sleep(2000);
            signup.iconclick();
            test.pass("Clicked sign-in icon");

            Thread.sleep(2000);
            signup.clicks();
            test.pass("Clicked Create Account button");

            int cellCount1 = EXCELutil.getCellCount(xl, Sheet, i);
            System.out.println("Cell Count = " + cellCount1);

            String email = EXCELutil.getCellValue(xl, Sheet, i, 0);
            String firstname = EXCELutil.getCellValue(xl, Sheet, i, 1);
            String lastname = EXCELutil.getCellValue(xl, Sheet, i, 2);
            String pass = EXCELutil.getCellValue(xl, Sheet, i, 3);
            String confirmpass = EXCELutil.getCellValue(xl, Sheet, i, 4);

            test.info("Reading Excel Row: " + i);
            test.info("Email: " + email);

            signup.setvalue(firstname, lastname, email, pass, confirmpass);
            test.pass("Form filled for: " + firstname + " " + lastname);

            Thread.sleep(2000);
            Thread.sleep(2000);

            driver.navigate().refresh();
            test.pass("Page refreshed for next iteration");
        }
    }
}
