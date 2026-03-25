package PageObjects;

import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ExamplesOfBugPage {

    private WebDriver driver;
    
    // Window handling variables
    private String mainWindowHandle;
    private Set<String> allWindowHandles;

    // XPath Locators for Examples of Bugs page
    private By pageTitle = By.xpath("//h1[contains(text(),'Examples of Bugs')]");
    private By bugCards = By.xpath("//div[contains(@class,'card')]");
    private By firstBugCard = By.xpath("(//h5)[1]");
    private By socialShareCard = By.xpath("//h5[contains(text(),'Social share')]");
    private By bugDetails = By.xpath("//div[contains(@class,'example')]");
    private By pageBody = By.xpath("//body");
    private By backButton = By.xpath("//a[contains(text(),'Back')]");
    
    // Constructor
    public ExamplesOfBugPage(WebDriver driver) {
        this.driver = driver;
    }
    
    // ========== WINDOW HANDLING METHODS ==========
    
    public void storeMainWindowHandle() {
        mainWindowHandle = driver.getWindowHandle();
    }
    
    public void switchToNewWindow() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            wait.until(ExpectedConditions.numberOfWindowsToBe(2));
            
            allWindowHandles = driver.getWindowHandles();
            
            for (String windowHandle : allWindowHandles) {
                if (!windowHandle.equals(mainWindowHandle)) {
                    driver.switchTo().window(windowHandle);
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("No new window detected, continuing with current window");
        }
    }
    
    public boolean isNewWindowOpened() {
        return driver.getWindowHandles().size() > 1;
    }
    
    public void switchBackToMainWindow() {
        if (mainWindowHandle != null) {
            driver.switchTo().window(mainWindowHandle);
        }
    }
    
    public void closeCurrentWindowAndSwitchBack() {
        if (driver.getWindowHandles().size() > 1) {
            driver.close();
            switchBackToMainWindow();
        }
    }
    
    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }
    
    // ========== PAGE INTERACTION METHODS ==========
    
    public void clickBugCardByIndex(int index) {
        removeTourOverlay();
        List<WebElement> cards = driver.findElements(bugCards);
        if (cards.size() > index) {
            WebElement card = cards.get(index);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", card);
            js.executeScript("arguments[0].click();", card);
        } else {
            System.out.println("Card index " + index + " is out of bounds. Total cards: " + cards.size());
        }
    }
    
    public void clickFirstBugCard() {
        removeTourOverlay();
        WebElement card = driver.findElement(firstBugCard);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", card);
        js.executeScript("arguments[0].click();", card);
    }
    
    public void clickSocialShareCard() {
        removeTourOverlay();
        WebElement card = driver.findElement(socialShareCard);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", card);
        js.executeScript("arguments[0].click();", card);
    }
    
    public void clickOutsideCard() {
        WebElement outside = driver.findElement(pageBody);
        outside.click();
    }
    
    public void clickBackButton() {
        if (isBackButtonDisplayed()) {
            driver.findElement(backButton).click();
        }
    }
    
    // ========== VERIFICATION METHODS ==========
    
    public boolean areBugCardsDisplayed() {
        return driver.findElements(bugCards).size() > 0;
    }
    
    public boolean isBugDetailDisplayed() {
        return driver.findElements(bugDetails).size() > 0;
    }
    
    public boolean isPageTitleDisplayed() {
        return driver.findElements(pageTitle).size() > 0;
    }
    
    public boolean isBackButtonDisplayed() {
        return driver.findElements(backButton).size() > 0;
    }
    
    public boolean isBugCardPresent(String cardText) {
        By cardLocator = By.xpath("//h5[contains(text(),'" + cardText + "')]");
        return driver.findElements(cardLocator).size() > 0;
    }
    
    // ========== GETTER METHODS ==========
    
    public int getBugCardsCount() {
        return driver.findElements(bugCards).size();
    }
    
    public String getBugCardText(int index) {
        List<WebElement> cards = driver.findElements(bugCards);
        if (cards.size() > index) {
            return cards.get(index).getText();
        }
        return "";
    }
    
    public String getPageTitle() {
        if (isPageTitleDisplayed()) {
            return driver.findElement(pageTitle).getText();
        }
        return "";
    }
    
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    // ========== UTILITY METHODS ==========
    
    public void removeTourOverlay() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(
                "var element = document.getElementById('TourTipDisabledArea');" +
                "if(element){element.remove();}"
            );
        } catch (Exception e) {
            // Overlay not present, continue
        }
    }
    
    public void waitForPageLoad() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(bugCards));
    }
    
    public void scrollToBugCard(int index) {
        List<WebElement> cards = driver.findElements(bugCards);
        if (cards.size() > index) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", cards.get(index));
        }
    }
}