package Pages;

import Steps.StepDefinition;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage extends StepDefinition {

    public InventoryPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy (id = "add-to-cart-sauce-labs-backpack")
    public WebElement addToCartBackpackButton;

    @FindBy (id = "shopping_cart_container")
    public WebElement shoppingCartButton;

    @FindBy (id = "item_4_title_link")
    public WebElement backpackInventoryName;

    @FindBy (id = "react-burger-menu-btn")
    public WebElement burgerMenuButton;

    @FindBy (id = "logout_sidebar_link")
    public WebElement logOutButton;

    // ---------------

    public void clickOnAddToCartButton() {
        addToCartBackpackButton.click();
    }

    public void clickOnShoppingCartButton() {
        shoppingCartButton.click();
    }

    public void clickOnBurgerMenuButton() {
        burgerMenuButton.click();
    }

    public void clickOnLogOutButton() {
        logOutButton.click();
    }
}
