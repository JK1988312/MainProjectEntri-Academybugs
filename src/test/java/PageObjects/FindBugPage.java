package PageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class FindBugPage {

private WebDriver driver;
 
    
    private By allProducts        = By.xpath("//li[contains(@class,'product')]");
    private By productImages      = By.xpath("//li[contains(@class,'product')]//img");
 
    private By addToCartButtons   = By.xpath("//a[contains(text(),'ADD TO CART')]");
    private By checkoutNowButtons = By.xpath("//a[contains(text(),'CHECKOUT NOW')]");
    private By selectOptionsBtn   = By.xpath("//a[contains(text(),'Select Options')]");
 
   
    private By sortPriceLowHigh   = By.xpath("//*[normalize-space()='Price Low-High']");
    private By sortPriceHighLow   = By.xpath("//*[normalize-space()='Price High-Low']");
    private By sortTitleAZ        = By.xpath("//*[normalize-space()='Title A-Z']");
    private By viewTen            = By.xpath("//a[normalize-space()='10']");
    private By viewTwentyFive     = By.xpath("//a[normalize-space()='25']");
    private By flamingoTshirt     = By.xpath("//a[contains(text(),'Flamingo Tshirt')]");
 
    private By loginForPricing    = By.xpath("//*[contains(text(),'Login for Pricing')]");
    
    
 
    private By bugTrackerPanel    = By.xpath("//a[normalize-space()='1']");
 
    private By cartSuccessMsg     = By.xpath("//*[contains(text(),'Successfully Added')]");
    
    
 
    
    public FindBugPage(WebDriver driver) {
        this.driver = driver;
    }
 
   
 
    public void removeTourOverlay() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "var element = document.getElementById('TourTipDisabledArea');" +
            "if(element){element.remove();}"
        );
    }
 
    private void jsClick(By locator) {
        WebElement el = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", el);
        js.executeScript("arguments[0].click();", el);
    }
 
    
 
    
    public boolean isPageSubtitleDisplayed() {
        return driver.getPageSource().contains("25 real bugs");
    }
 
    public boolean isProductGridDisplayed() {
      
        return driver.findElements(allProducts).size() > 0;
    }
 
    public int getProductCount() {
        return driver.findElements(allProducts).size();
    }
 
    public boolean areAllProductImagesLoaded() {
        List<WebElement> images = driver.findElements(productImages);
        for (WebElement img : images) {
            String src = img.getAttribute("src");
            if (src == null || src.isEmpty()) return false;
            Boolean loaded = (Boolean) ((JavascriptExecutor) driver)
                    .executeScript("return arguments[0].complete && " +
                                   "arguments[0].naturalWidth > 0;", img);
            if (!loaded) return false;
        }
        return true;
    }
 
    public void clickAddToCartForDnkShoes() {
        jsClick(addToCartButtons);
    }
 
    public boolean isAddToCartSuccessMsgDisplayed() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(cartSuccessMsg))
                .isDisplayed();
    }
 
    public void clickCheckoutNow() {
        jsClick(checkoutNowButtons);
    }
 
    public boolean isOnCartPage() {
        return driver.getCurrentUrl().contains("my-cart");
    }
 
    public boolean isLoginForPricingDisplayed() {
        return driver.findElements(loginForPricing).size() > 0;
    }
 
   
    public boolean isDiscountPriceDisplayed() {
        String src = driver.getPageSource();
        return src.contains("140.00") && src.contains("111.00");
    }
 
    public void selectSortByPriceLowHigh() {
        jsClick(sortPriceLowHigh);
        // Sort triggers page reload — wait for at least one product to appear
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(d -> d.findElements(By.xpath("//li[contains(@class,'product')]")).size() > 0);
    }
 
    public void selectSortByPriceHighLow() {
        jsClick(sortPriceHighLow);
        // Sort triggers page reload — wait for at least one product to appear
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(d -> d.findElements(By.xpath("//li[contains(@class,'product')]")).size() > 0);
    }
 
    public void selectSortByTitleAZ() {
        jsClick(sortTitleAZ);
        // Sort triggers page reload — wait for at least one product to appear
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(d -> d.findElements(By.xpath("//li[contains(@class,'product')]")).size() > 0);
    }
 
    public List<WebElement> getProductTitles() {
        return driver.findElements(By.xpath("//li[contains(@class,'product')]//h3"));
    }
 
    public void clickViewTen() {
        jsClick(viewTen);
    }
 
    public void clickViewTwentyFive() {
        jsClick(viewTwentyFive);
    }
 
    public void clickFlamingoTshirt() {
        jsClick(flamingoTshirt);
    }
 
    public boolean isOnProductDetailPage() {
        return driver.getCurrentUrl().contains("store") ||
               driver.getPageSource().contains("ADD TO CART");
    }
 
    public boolean isBugCounterDisplayed() {
        return driver.getPageSource().contains("You found") &&
               driver.getPageSource().contains("out of 25");
    }
 
    public boolean isBugTrackerPanelDisplayed() {
        return driver.findElements(bugTrackerPanel).size() > 0;
    }
 
    public boolean isSelectOptionsBtnDisplayed() {
        return driver.findElements(selectOptionsBtn).size() > 0;
    }
 
    public boolean isCartDisclaimerDisplayed() {
        return driver.getPageSource().contains("education purposes") ||
               driver.getPageSource().contains("Not a real order");
    }
 
    public void clickFallCoatSelectOptions() {
        jsClick(selectOptionsBtn);
    }
 
    public String getFirstProductTitle() {
        List<WebElement> titles = getProductTitles();
        if (!titles.isEmpty()) return titles.get(0).getText();
        return "";
    }
 
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
 
    public String getPageTitle() {
        return driver.getTitle();
    }
}
