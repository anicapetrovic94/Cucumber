package Steps;

import Pages.CartPage;
import Pages.HomePage;
import Pages.InventoryPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class StepDefinition {

    public static WebDriver driver;
    WebDriverWait wait;
    HomePage homePage;
    CartPage cartPage;
    InventoryPage inventoryPage;


    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        homePage = new HomePage();
        cartPage = new CartPage();
        inventoryPage = new InventoryPage();
    }

    @Given ("user is on login page")
    public void userIsOnLoginPage() {
        driver.navigate().to("https://www.saucedemo.com/");
    }

    @When("user inputs username {string}")
    public void userInputsUsername(String username) {
        homePage.inputUsername(username);
    }

    @And("user inputs password {string}")
    public void userInputsPassword(String password) {
        homePage.inputPassword(password);
    }

    @And("user clicks on Login")
    public void userClicksOnLogin() {
        homePage.clickOnLoginButton();
    }

    @Then("user is logged in")
    public void userIsLoggedIn() {
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Given("user is on inventory page")
        public void userIsOnInventoryPage() {
        driver.navigate().to("https://www.saucedemo.com/");
        homePage.inputUsername("standard_user");
        homePage.inputPassword("secret_sauce");
        homePage.clickOnLoginButton();
    }

    @When("user clicks on Add to cart")
    public void userClicksOnAddToCart() {
        inventoryPage.clickOnAddToCartButton();
    }

    @Then("product is added to the cart")
    public void productIsAddedToTheCart() {
        Assert.assertTrue(inventoryPage.shoppingCartButton.getText().equals("1"));
        inventoryPage.clickOnShoppingCartButton();
        Assert.assertTrue(cartPage.removeButton.isDisplayed());
        Assert.assertTrue(cartPage.itemTitleInTheCart.getText().equals(inventoryPage.backpackInventoryName.getText()));
    }


    @When("user clicks on burger button")
    public void userClicksOnBurgerButton() {
        inventoryPage.clickOnBurgerMenuButton();
    }

    @And("user clicks on Logout button")
    public void userClicksOnLogoutButton() {
        inventoryPage.clickOnLogOutButton();
    }

    @Then("user is logged out")
    public void userIsLoggedOut() {
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(homePage.loginButton.isDisplayed());
    }
}
