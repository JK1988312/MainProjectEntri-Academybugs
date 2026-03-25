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

public class HomePage {

    private WebDriver driver;
    
    // Window handling variables
    private String mainWindowHandle;
    private Set<String> allWindowHandles;

    // XPath Locators
    private By closeTutorial = By.xpath("(//button[@type='button'][normalize-space()='×'])[8]");
    private By siteBrandingLink = By.xpath("(//a[normalize-space()='AcademyBugs.com'])[1]");
    private By typesOfBugsLink = By.xpath("//li[@id='menu-item-1024']//a");
    private By findBugsLink = By.xpath("//li[@id='menu-item-561']//a");
    private By reportBugsLink = By.xpath("//li[@id='menu-item-5687']//a");
    private By questionMarkIcon = By.xpath("//li[@id='menu-item-2363']//a");
    private By firstBugCard = By.xpath("(//h5)[1]");
    private By examplesOfBugsLink = By.xpath("//li[@id='menu-item-5906']//a");
    private By pageBody = By.xpath("//body");
    private By bugCards = By.xpath("//div[contains(@class,'card')]");
    private By socialShareCard = By.xpath("//h5[contains(text(),'Social share')]");
    private By bugDetails = By.xpath("//div[contains(@class,'example')]");
    
    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    
    // ========== WINDOW HANDLING METHODS ==========
    
    /**
     * Store the current window handle before clicking elements that open new windows
     */
    public void storeMainWindowHandle() {
        mainWindowHandle = driver.getWindowHandle();
    }
    
    /**
     * Switch to the newly opened window if it exists
     * If no new window opens, it stays on the current window
     */
    public void switchToNewWindow() {
        try {
            // Wait a bit to see if a new window opens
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
            // No new window opened, continue with current window
            System.out.println("No new window detected, continuing with current window");
        }
    }
    
    /**
     * Check if a new window was actually opened
     */
    public boolean isNewWindowOpened() {
        return driver.getWindowHandles().size() > 1;
    }
    
    /**
     * Switch back to the main window
     */
    public void switchBackToMainWindow() {
        if (mainWindowHandle != null) {
            driver.switchTo().window(mainWindowHandle);
        }
    }
    
    /**
     * Close current window and switch back to main window (only if new window exists)
     */
    public void closeCurrentWindowAndSwitchBack() {
        if (driver.getWindowHandles().size() > 1) {
            driver.close();
            switchBackToMainWindow();
        }
    }
    
    /**
     * Get count of all open windows
     */
    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }
    
    // ========== VERIFICATION METHODS ==========
    
    public boolean isBugDetailDisplayed() {
        return driver.findElements(bugDetails).size() > 0;
    }
    
    public boolean areBugCardsDisplayed() {
        return driver.findElements(bugCards).size() > 0;
    }
    
    // ========== CLICK METHODS ==========
    
    public void clickSocialShareCard() {
        WebElement card = driver.findElement(socialShareCard);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", card);
    }
    
    public void clickOutsideCard() {
        WebElement outside = driver.findElement(pageBody);
        outside.click();
    }
    
    public void clickExamplesOfBugs() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement examples = wait.until(
                ExpectedConditions.presenceOfElementLocated(examplesOfBugsLink));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", examples);
        js.executeScript("arguments[0].click();", examples);
    }
    
    public void clickBugCardByIndex(int index) {
        removeTourOverlay();
        List<WebElement> cards = driver.findElements(bugCards);
        if (cards.size() > index) {
            WebElement card = cards.get(index);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", card);
        }
    }
    
    public void clickFirstBugCard() {
        removeTourOverlay();
        WebElement card = driver.findElement(firstBugCard);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", card);
    }
    
    // ========== GETTER METHODS ==========
    
    public int getExampleTilesCount() {
        return driver.findElements(By.xpath("//div[contains(@class,'card')]")).size();
    }
    
    public int getBugCardsCount() {
        return driver.findElements(bugCards).size();
    }
    
    // ========== NAVIGATION METHODS ==========
    
    public void clickCloseTutorial() {
        driver.findElement(closeTutorial).click();
    }

    public void clickOnSiteBranding() {
        driver.findElement(siteBrandingLink).click();
    }

    public void clickOnExamplesOfBugs() {
        driver.findElement(examplesOfBugsLink).click();
    }

    public void clickOnTypesOfBugs() {
        driver.findElement(typesOfBugsLink).click();
    }

    public void clickOnFindBugs() {
        driver.findElement(findBugsLink).click();
    }

    public void clickOnReportBugs() {
        driver.findElement(reportBugsLink).click();
    }

    public void clickOnQuestionMarkIcon() {
        driver.findElement(questionMarkIcon).click();
    }

    public void removeTourOverlay() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "var element = document.getElementById('TourTipDisabledArea');" +
            "if(element){element.remove();}"
        );
    }

	public void clickOnLogin() {
		// TODO Auto-generated method stub
		
	}
}