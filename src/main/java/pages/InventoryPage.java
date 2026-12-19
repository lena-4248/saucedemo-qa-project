package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;

    //Locator for the "Products" title on the page
    private By pageTitle = By.className("title");
    private By addBackpackToCartBtn = By.id("add-to-cart-sauce-labs-backpack");
    private By removeBackpackBtn = By.id("remove-sauce-labs-backpack");
    private By cartBadge = By.className("shopping_cart_badge");
    private By sortDtropdown = By.className("product_sort_container");
    private By itemPrices = By.className("inventory_item_price");
    private By cartIcon = By.className ("shopping_cart_link");
    private By burgerMenuBtn = By.id("react-burger-menu-btn");
    private By logoutLink = By.id ("logout_sidebar_link");

    public InventoryPage(WebDriver driver){
        this.driver = driver;
    }

    public String getPageTitle(){
        return driver.findElement(pageTitle).getText();
    }

    public void addBackpackToCart(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(addBackpackToCartBtn));

        driver.findElement(addBackpackToCartBtn).click();
    }

    public void removeBackpackFromCart(){
        driver.findElement(removeBackpackBtn).click();
    }

    public String getCartBadgeNumber(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));

        return driver.findElement(cartBadge).getText();
    }

    public boolean isCartBadgeDisplayed(){
        return !driver.findElements(cartBadge).isEmpty();
    }

    public void sortProductsBy (String visibleText){
        Select select = new Select(driver.findElement(sortDtropdown));
        select.selectByVisibleText(visibleText);
    }

    public double getFirstItemPrice (){
        List<WebElement> prices = driver.findElements(itemPrices);

        String priceText = prices.get(0).getText().replace("$", "");
        return Double.parseDouble(priceText);
    }

    public void goToCart(){
        driver.findElement(By.className("shopping_cart_link")).click();
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
    }

    public void logout(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(burgerMenuBtn));
        driver.findElement(burgerMenuBtn).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutLink));
        driver.findElement(logoutLink).click();

        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
    }
}
