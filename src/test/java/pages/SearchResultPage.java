package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultPage {

    WebDriver driver;

    @FindBy(xpath = "(//a[@class='text-blue font-weight-bold'])[1]")
    WebElement firstProduct;

    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getFirstProductName() {
        return firstProduct.getText();
    }

    public void clickFirstProduct() {
        firstProduct.click();
    }
}