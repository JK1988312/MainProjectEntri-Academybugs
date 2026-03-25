package TestCases;
 
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseSetup;
import PageObjects.HomePage;
import PageObjects.ReportBugPage;
 
public class ReportBugsTest extends BaseSetup {
 
    
    HomePage homePage;
    ReportBugPage reportBugPage;
 
    // TC-001 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyReportBugsPageLoads() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isPageLoaded(),
            "Report Bugs page should load successfully");
    }
 
    // TC-002 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyPageSubtitleDisplayed() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isPageSubtitleDisplayed(),
            "Page subtitle 'Practice creating professional bug reports' should be visible");
    }
 
    // TC-003 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyFivePracticeBugFormsPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.hasFivePracticeBugs(),
            "Report Bugs page should contain 5 practice bug scenarios");
    }
 
   
 
    // TC-004 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyIssueTitleDropdownPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isIssueTitleDropdownPresent(),
            "Issue Title dropdown should be present in the first bug report form");
    }
 
    // TC-005 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyIssueTypeSectionPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isIssueTypeSectionPresent(),
            "Issue Type section should be present");
        Assert.assertTrue(reportBugPage.isIssueTypeContentOptionPresent(),
            "Issue Type should include 'Content' option");
        Assert.assertTrue(reportBugPage.isIssueTypeFunctionalOptionPresent(),
            "Issue Type should include 'Functional' option");
        Assert.assertTrue(reportBugPage.isIssueTypeVisualOptionPresent(),
            "Issue Type should include 'Visual' option");
    }
 
    // TC-006 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyFrequencySectionPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isFrequencySectionPresent(),
            "Frequency section should be present");
        Assert.assertTrue(reportBugPage.isFrequencyEveryTimeOptionPresent(),
            "Frequency should include 'Every Time' option");
    }
 
    // TC-007 ──────────────────────────────────────────────────────────────

    @Test
    public void verifyPrioritySectionPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isPrioritySectionPresent(),
            "Priority section should be present (NOTE: field is 'Priority' not 'Severity')");
        Assert.assertTrue(reportBugPage.isPriorityHighOptionPresent(),
            "Priority should include 'High' option");
        Assert.assertTrue(reportBugPage.isPriorityCriticalOptionPresent(),
            "Priority should include 'Critical' option");
    }
 
    // TC-008 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyActionPerformedSectionPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isActionPerformedSectionPresent(),
            "Action Performed section should be present");
    }
 
    // TC-009 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyExpectedResultDropdownPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isExpectedResultDropdownPresent(),
            "Expected Result dropdown should be present");
    }
 
    // TC-010 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyActualResultDropdownPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isActualResultDropdownPresent(),
            "Actual Result dropdown should be present");
    }
 
    // TC-011 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyAttachmentsSectionPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isAttachmentsSectionPresent(),
            "Attachments section should be present");
        Assert.assertTrue(reportBugPage.isScreenshotSectionPresent(),
            "Screenshot attachment option should be present");
        Assert.assertTrue(reportBugPage.isScreenRecordingSectionPresent(),
            "Screen recording attachment option should be present");
    }
 
    // TC-012 ──────────────────────────────────────────────────────────────
    @Test
    public void verifySubmitButtonPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isSubmitButtonPresent(),
            "'Submit Issue' button should be present on the Report Bugs form");
    }
 
    // TC-013 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyErrorMessageSectionPresent() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
 
        Assert.assertTrue(reportBugPage.isErrorMessageSectionPresent(),
            "Error Message section should be present in the bug report form");
    }
 
    // TC-014 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyTermsAndConditionsLinkInFooter() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
        reportBugPage.clickTermsLink();
 
        Assert.assertTrue(
            driver.getCurrentUrl().contains("terms") ||
            driver.getTitle().contains("Terms"),
            "Terms & Conditions link should navigate to uTest Terms page");
    }
 
    // TC-015 ──────────────────────────────────────────────────────────────
    @Test
    public void verifyPrivacyPolicyLinkInFooter() {
 
        homePage = new HomePage(driver);
        homePage.removeTourOverlay();
        homePage.clickOnReportBugs();
 
        reportBugPage = new ReportBugPage(driver);
        reportBugPage.clickPrivacyLink();
 
        Assert.assertTrue(
            driver.getCurrentUrl().contains("privacy") ||
            driver.getTitle().contains("Privacy"),
            "Privacy Policy link should navigate to uTest Privacy Policy page");
    }
}
 