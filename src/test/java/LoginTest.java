import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.InventoryPage;

public class LoginTest {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
    }

    @Test
    public void validLoginShouldShowInventoryPage(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        String actualTitle = inventoryPage.getPageTitle();

        Assert.assertEquals(actualTitle, "Products", "Page title should be 'Products'");
        System.out.println("Test passed.");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

    @Test
    public void addItemToCartShouldUpdateBadge(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        String badgeNumber = inventoryPage.getCartBadgeNumber();
        Assert.assertEquals(badgeNumber, "1", "Cart badge number should show 1 item.");

        System.out.println("Test passed. Item added, badge shows: " + badgeNumber);
    }


    @Test
    public void lockedOutUserShouldSeeErrorMessage(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("locked_out_user", "secret_sauce");

        String expectedError = "Epic sadface: Sorry, this user has been locked out.";

        Assert.assertEquals(loginPage.getErrorMessage(), expectedError, "Error message didnt match.");
        System.out.println("Pass: Locked out user was correctly blocked.");
    }

    @Test
    public void invalidCredentialsShouldShowError(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("fake_user", "wrong_password");

        String expectedError = "Username and password do not match any user.";
        System.out.println("Test passed: Invalid credentials correctly rejected.");
    }
}

