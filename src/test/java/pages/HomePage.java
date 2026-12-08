package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    @FindBy(xpath = "//strong[contains(text(),'Hello')]")
    WebElement greeting;

    @FindBy(id = "searchproduct-item")
    WebElement searchBox;

    @FindBy(id = "searchProduct1")
    WebElement searchButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getGreetingText() {
        return greeting.getText();
   }

    public void searchProduct(String keyword) {
        searchBox.sendKeys(keyword);
        searchButton.click();
    }
}
