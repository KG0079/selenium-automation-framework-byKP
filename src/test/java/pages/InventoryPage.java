package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class InventoryPage extends BasePage {
	
	private By backpack=By.id("add-to-cart-sauce-labs-backpack");
	
	private By cart=By.className("shopping_cart_link");
	
	private By ProductsTitle=By.className("title");
	
	
    public InventoryPage(WebDriver driver) {
        super(driver);
    }
    
    public void addBackPackToCart() {
    	click(backpack);
    }
    
    public CartPage openCart() {
    	click(cart);
    	return new CartPage(driver);
    }


    public String getProductsTitle() {
        return getText(ProductsTitle);
    }
}