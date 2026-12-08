package tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;


public class SiteCheckerTest extends BaseTest {

	    @Test
	    public void siteOpens() {
	        String title = driver.getTitle();
	        System.out.println("TITLE: " + title);
	       Assert.assertTrue(title.toLowerCase().contains("electronic spices"),
	               "Unexpected title: " + title);
	    }
}
