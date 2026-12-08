package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {

    WebDriver driver;

    @FindBy(xpath = "//a[contains(@class,'addtoCart') and contains(.,'Add to Cart')]")
    WebElement addToCartButton;

    @FindBy(xpath = "//*[@id=\"basicDropdownHoverInvoker\"]/i")
    WebElement cartIcon;
    
    @FindBy(xpath = "//*[contains(text(),'View cart')]")
    WebElement viewCartButton;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addToCart() {
        Actions act = new Actions(driver);
        act.scrollByAmount(0, 300).perform();
        addToCartButton.click();
    }
   
    public void openCart() {
        Actions act = new Actions(driver);
        act.scrollByAmount(0, -300).perform();
        cartIcon.click();
    }   

	public void clickViewCart() {
		 viewCartButton.click();
		 		 	
	}     
}