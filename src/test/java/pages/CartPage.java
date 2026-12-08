package pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

    WebDriver driver;

    @FindBy(xpath = "//a[@class='text-gray-90' and contains(@href,'/product/')]")
    List<WebElement> productNames;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isProductInCart(String name) {
        for (WebElement p : productNames) {
            if (p.getText().trim().equals(name.trim())) {
                return true;
            }
        }
        return false;
    }
}