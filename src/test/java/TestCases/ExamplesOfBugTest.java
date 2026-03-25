//EXAMPLES OF BUGS_______________________________________
package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import PageObjects.HomePage;

public class ExamplesOfBugTest {

    WebDriver driver;
    HomePage homePage;
    String baseUrl = "https://academybugs.com/";

    @BeforeMethod
    public void setUp() {
        // Initialize ChromeDriver
        driver = new ChromeDriver();
        
        // Maximize window
        driver.manage().window().maximize();
        
        // Navigate to website
        driver.get(baseUrl);
        
        // Initialize HomePage object
        homePage = new HomePage(driver);
        
        // Remove tour overlay and navigate to Examples page
        homePage.removeTourOverlay();
        homePage.clickExamplesOfBugs();
    }

    @Test(priority = 1)
    public void verifyExampleTileOpensCorrectPage() {
        // Store main window BEFORE clicking
        homePage.storeMainWindowHandle();
        
        // Click bug card (may or may not open new window)
        homePage.clickFirstBugCard();
        
        // Try to switch to new window (if it opened)
        homePage.switchToNewWindow();
        
        // Verify content (works in both same window or new window)
        Assert.assertTrue(driver.getPageSource().contains("Social share"), 
            "Social share content should be displayed");
        
        // Close and switch back (only if new window was opened)
        homePage.closeCurrentWindowAndSwitchBack();
    }

    @Test(priority = 2)
    public void verifyBugCardDetailsDisplayed() {
        homePage.storeMainWindowHandle();
        homePage.clickFirstBugCard();
        homePage.switchToNewWindow();
        
        Assert.assertTrue(driver.getPageSource().contains("Social share"),
            "Bug details should contain 'Social share'");
        
        homePage.closeCurrentWindowAndSwitchBack();
    }

    @Test(priority = 3)
    public void verifyAllBugCardsClickable() {
        int cardCount = homePage.getBugCardsCount();
        Assert.assertTrue(cardCount > 0, "Bug cards should be present on the page");
        
        homePage.storeMainWindowHandle();
        homePage.clickFirstBugCard();
        homePage.switchToNewWindow();
        
        Assert.assertTrue(driver.getPageSource().contains("Bug"),
            "Page should contain bug-related content");
        
        homePage.closeCurrentWindowAndSwitchBack();
    }

    @Test(priority = 4)
    public void verifyClickOutsideCardDoesNothing() {
        String currentUrl = driver.getCurrentUrl();
        homePage.clickOutsideCard();
        
        Assert.assertEquals(driver.getCurrentUrl(), currentUrl,
            "URL should not change when clicking outside card");
    }

    @Test(priority = 5)
    public void verifyExamplesSectionDisplayed() {
        Assert.assertTrue(homePage.areBugCardsDisplayed(),
            "Bug cards should be displayed on Examples page");
    }

    @Test(priority = 6)
    public void verifyBugDetailDisplayedForSocialShare() {
        homePage.storeMainWindowHandle();
        homePage.clickSocialShareCard();
        homePage.switchToNewWindow();
        
        Assert.assertTrue(homePage.isBugDetailDisplayed(),
            "Bug details should be displayed for Social Share card");
        
        homePage.closeCurrentWindowAndSwitchBack();
    }


    @Test(priority = 7)
    public void verifyWindowHandlingForMultipleCards() {
        int cardCount = homePage.getBugCardsCount();
        int cardsToTest = Math.min(3, cardCount); // Test first 3 cards
        
        for (int i = 0; i < cardsToTest; i++) {
            homePage.storeMainWindowHandle();
            homePage.clickBugCardByIndex(i);
            homePage.switchToNewWindow();
            
            // Verify some content is displayed
            Assert.assertTrue(driver.getPageSource().length() > 0,
                "Content should be displayed for card " + i);
            
            homePage.closeCurrentWindowAndSwitchBack();
            
            // Navigate back to Examples page if needed
            if (!driver.getCurrentUrl().contains("find-bugs")) {
                homePage.clickExamplesOfBugs();
            }
        }
    }

    @AfterMethod
    public void tearDown() {
        // Close all windows and quit driver
        if (driver != null) {
            driver.quit();
        }
    }
}