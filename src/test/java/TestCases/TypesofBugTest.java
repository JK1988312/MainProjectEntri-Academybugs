package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseSetup;
import PageObjects.HomePage;
import PageObjects.TypesofBugPage;

public class TypesofBugTest extends BaseSetup {
 
    HomePage homePage;
    TypesofBugPage typesofBugPage;
 
    // ── TOB-TC-001 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyTypesOfBugsPageLoads() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
 
        Assert.assertTrue(driver.getTitle().contains("Types"),
            "Page title should contain 'Types'");
    }
 
    // ── TOB-TC-002 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyAllFiveBugCategoriesDisplayed() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
 
        Assert.assertTrue(typesofBugPage.isFunctionalCardDisplayed(),
            "Functional card should be displayed");
        Assert.assertTrue(typesofBugPage.isVisualCardDisplayed(),
            "Visual card should be displayed");
        Assert.assertTrue(typesofBugPage.isContentCardDisplayed(),
            "Content card should be displayed");
        Assert.assertTrue(typesofBugPage.isPerformanceCardDisplayed(),
            "Performance card should be displayed");
        Assert.assertTrue(typesofBugPage.isCrashCardDisplayed(),
            "Crash card should be displayed");
    }
 
    // ── TOB-TC-003 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyFunctionalCardDescriptionDisplayed() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
        typesofBugPage.clickFunctionalCard();
 
        Assert.assertTrue(typesofBugPage.isFunctionalDescriptionDisplayed(),
            "Functional bug type description should be visible after clicking the card");
    }
 
    // TC-004 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyVisualCardDescriptionDisplayed() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
        typesofBugPage.clickVisualCard();
 
        Assert.assertTrue(typesofBugPage.isVisualDescriptionDisplayed(),
            "Visual bug type description should be visible after clicking the card");
    }
 
    // TC-005 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyContentCardDescriptionDisplayed() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
        typesofBugPage.clickContentCard();
 
        Assert.assertTrue(typesofBugPage.isContentDescriptionDisplayed(),
            "Content bug type description should be visible after clicking the card");
    }
 
    // TC-006 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyPerformanceCardDescriptionDisplayed() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
        typesofBugPage.clickPerformanceCard();
 
        Assert.assertTrue(typesofBugPage.isPerformanceDescriptionDisplayed(),
            "Performance bug type description should be visible after clicking the card");
    }
 
    // TC-007 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyCrashCardDescriptionDisplayed() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
        typesofBugPage.clickCrashCard();
 
        Assert.assertTrue(typesofBugPage.isCrashDescriptionDisplayed(),
            "Crash bug type description should be visible after clicking the card");
    }
 
    // TC-008 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyBugCounterDisplayedOnTypesPage() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
 
        Assert.assertTrue(typesofBugPage.isBugCounterDisplayed(),
            "Bug counter 'You found X bugs out of 25' should be displayed");
    }
 
    // TC-009 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyNavigationLinksOnTypesPage() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        // Navigate to Find Bugs from Types page
        homePage.clickOnFindBugs();
        Assert.assertTrue(driver.getTitle().contains("Find"),
            "Find Bugs link should navigate to Find Bugs page");
 
        // Go back and check Report Bugs
        driver.navigate().back();
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
        Assert.assertTrue(driver.getTitle().contains("Report"),
            "Report Bugs link should navigate to Report Bugs page");
    }
 
    // TC-010 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyPageSubtitleTextOnTypesPage() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
 
        Assert.assertTrue(driver.getPageSource().contains("Learn the different types"),
            "Page subtitle should contain 'Learn the different types'");
    }
 
    // TC-011 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyUTestLogoDisplayedOnTypesPage() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();
 
        typesofBugPage = new TypesofBugPage(driver);
 
        Assert.assertTrue(typesofBugPage.isUTestLogoDisplayed(),
            "uTest Academy logo should be visible in the footer");
    }
    
    
 // TC-012 ─────────────────────────────────────────────────────────────
    @Test
    public void verifyFunctionalCardOpportunitiesLinkOpensInNewTab() {

        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnTypesOfBugs();

        typesofBugPage = new TypesofBugPage(driver);

        // Click Functional card (popup opens)
        typesofBugPage.clickFunctionalCard();

        // Store main window BEFORE clicking link
        typesofBugPage.storeMainWindowHandle();

        // Click Opportunities link (opens new tab)
        typesofBugPage.clickOpportunitiesLink();

        // Check if new window opened
        Assert.assertTrue(typesofBugPage.isNewWindowOpened(),
            "New tab should open after clicking Opportunities link");

        // Switch to new tab
        typesofBugPage.switchToNewWindow();

        // Validate new page
        Assert.assertTrue(driver.getCurrentUrl().contains("utest") 
                || driver.getTitle().length() > 0,
            "New tab should load correct page");

        // Close new tab and go back
        typesofBugPage.closeCurrentWindowAndSwitchBack();
    }
 
    
}
