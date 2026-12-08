package tests;

import java.io.FileInputStream;
import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductsPage;
import pages.SearchResultPage;
import utilspkg.Excelutil;

public class EndToEndTests extends BaseTest {

    @DataProvider(name = "searchData")
    public Object[][] searchData() throws Exception {
        return Excelutil.getData("src/test/resources/SearchData.xlsx", "Sheet1");
    }

    @Test(dataProvider = "searchData")
    public void endToEnd(String keyword) throws Exception {

        // Login
        driver.get("https://electronicspices.com/user/login");
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);

        LoginPage ob = new LoginPage(driver);
        ob.enterEmail(prop.getProperty("email"));
        ob.enterPassword(prop.getProperty("password"));
        ob.clickLogin();

        HomePage hpg = new HomePage(driver);
        String text = hpg.getGreetingText();
        System.out.println("Greeting: " + text);
        Assert.assertTrue(text.contains("Hello"), "Login failed. Greeting text: " + text);

        // Search
        hpg.searchProduct(keyword);

        // Product
        SearchResultPage srp = new SearchResultPage(driver);
        String productName = srp.getFirstProductName();
        System.out.println("Product: " + productName);
        srp.clickFirstProduct();

        // Add to cart
        ProductsPage pp = new ProductsPage(driver);
        pp.addToCart();
        Thread.sleep(2000);
        pp.openCart();
        Thread.sleep(1000);
        pp.clickViewCart();

        // Cart assert
        CartPage cp = new CartPage(driver);
        Assert.assertTrue(cp.isProductInCart(productName), "Product not found in cart: " + productName);
    }
}