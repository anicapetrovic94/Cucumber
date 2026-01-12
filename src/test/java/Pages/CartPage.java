package Pages;

import Steps.StepDefinition;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends StepDefinition {

    public CartPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy (id = "remove-sauce-labs-backpack")
    public WebElement removeButton;

    @FindBy (id = "item_4_title_link")
    public WebElement itemTitleInTheCart;


}
