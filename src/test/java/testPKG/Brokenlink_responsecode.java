package testPKG;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import basePKG.BASEClss;

public class Brokenlink_responsecode extends BASEClss {

	int successCount = 0;
	int brokenCount = 0;

	@Test
	public void verify_Links() {
		test = extent.createTest("Broken Link Test");

		List<WebElement> Links = driver.findElements(By.tagName("a"));
		int total_links = Links.size();
		System.out.println("Total Links = " + total_links);

		for (int i = 0; i < total_links; i++) {
			String hrefval = Links.get(i).getAttribute("href");
			verifylink(hrefval);
		}

		System.out.println("=====================================");
		System.out.println("Successful Links : " + successCount);
		System.out.println("Broken Links     : " + brokenCount);
		System.out.println("=====================================");
		test.info("Total Links: " + total_links);
		test.info("Successful Links: " + successCount);
		test.info("Broken Links: " + brokenCount);
	}

	private void verifylink(String hrefval) {
		try {
			if (hrefval == null || hrefval.isEmpty()) {
				System.out.println("Empty/NULL href found");
				brokenCount++;
				return;
			}

			URI uri = new URI(hrefval);
			HttpURLConnection con = (HttpURLConnection) uri.toURL().openConnection();
			con.setRequestMethod("GET");
			con.connect();

			int resCode = con.getResponseCode();

			if (resCode == 200) {
				System.out.println("Success link: " + hrefval);
				successCount++;

			} else {
				System.out.println("Broken link: " + hrefval + " | Code: " + resCode);
				brokenCount++;
			}

		} catch (Exception e) {
			System.out.println("Exception for link: " + hrefval);
			brokenCount++;
		}
	}
}
