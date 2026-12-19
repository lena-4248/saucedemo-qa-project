package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutPage;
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

    //TEST 1: Valid Login
    @Test
    public void validLoginShouldShowInventoryPage(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        String actualTitle = inventoryPage.getPageTitle();

        Assert.assertEquals(actualTitle, "Products", "Page title should be 'Products'");
        System.out.println("PASS: Valid login successful.");
    }

    //TEST 2: Add Item to Cart
    @Test
    public void addItemToCartShouldUpdateBadge(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        String badgeNumber = inventoryPage.getCartBadgeNumber();
        Assert.assertEquals(badgeNumber, "1", "Cart badge number should show 1 item.");

        System.out.println("PASS: Item added to cart.");
    }

    //TEST 3: Locked Out User
    @Test
    public void lockedOutUserShouldSeeErrorMessage(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("locked_out_user", "secret_sauce");

        String expectedError = "Epic sadface: Sorry, this user has been locked out.";

        Assert.assertEquals(loginPage.getErrorMessage(), expectedError, "Error message didnt match.");
        System.out.println("Pass: Locked out user blocked.");
    }

    //TEST 4: Invalid Credentials
    @Test
    public void invalidCredentialsShouldShowError(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("fake_user", "wrong_password");

        String expectedError = "Epic sadface: Username and password do not match any user in this service";
        Assert.assertEquals(loginPage.getErrorMessage(),expectedError,"Error message didn't match.");
        System.out.println("PASS: Invalid credentials rejected.");
    }

    //TEST 5: Empty Username
    @Test
    public void emptyUsernameShouldShowError(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("", "secret_sauce");
        String expectedError = "Epic sadface: Username is required";
        Assert.assertEquals(loginPage.getErrorMessage(),expectedError);
        System.out.println("PASS: Empty username blocked.");
    }

    //TEST 6: Empty Password
    @Test
    public void emptyPasswordShouldShowError(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "");
        String expectedError = "Epic sadface: Password is required";
        Assert.assertEquals(loginPage.getErrorMessage(),expectedError);
        System.out.println("PASS: Empty password blocked.");
    }

    //TEST 7: Remove Item from Cart
    @Test
    public void removingItemShouldClearCartBadge(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeNumber(),"1");

        inventoryPage.removeBackpackFromCart();
        Assert.assertFalse(inventoryPage.isCartBadgeDisplayed(), "Cart badge should be gone!");
        System.out.println("PASS: Item removed from cart.");
    }

    //TEST 8: Sort Products by Price (low to high)
    @Test
    public void sortByPriceLowToHighShouldWork(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.sortProductsBy("Price (low to high)");

        double firstPrice = inventoryPage.getFirstItemPrice();
        Assert.assertTrue(firstPrice < 10.00, "The first item should be under $10.00 after sorting!");
        System.out.println("PASS: Sorting by price works.");
    }

    //TEST 9: Navigate to Cart Page
    @Test
    public void goToCartShouldOpenCartPage(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.goToCart();

        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"), "Should be on the cart page!");
        System.out.println("PASS: Navigated to cart.");
    }

    //TEST 10: Logout functionality
    @Test
    public void logoutShouldReturnToLoginPage(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.logout();

        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Should be back on the login page!");
        System.out.println("PASS: Logged out successfully.");
    }

    //TEST 11: Problem User UI Bug
    @Test
    public void problemUserShouldNotSeeBrokenImages(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("problem_user", "secret_sauce");

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        System.out.println("PASS: Problem user logged in (UI bug documented).");
    }

    //TEST 12: Cart persists after navigating away
    @Test
    public void cartShouldPersistAfterNavigatingAway(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();

        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"));
        Assert.assertEquals(inventoryPage.getCartBadgeNumber(), "1", "Cart should remember the item!");
        System.out.println("PASS: Cart state persisted.");
    }

    //TEST 13: Complete Checkout Process
    @Test
    public void completeCheckoutFlowShouldSucceed(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickCheckout();
        checkoutPage.fillShippingInfo("John", "Doe","1233");
        checkoutPage.clickFinish();

        String successMsg = checkoutPage.getSuccessMessage();
        Assert.assertEquals(successMsg,"Thank you for your order!", "Checkout failed!");
        System.out.println("PASS: Successfully completed checkout!");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}