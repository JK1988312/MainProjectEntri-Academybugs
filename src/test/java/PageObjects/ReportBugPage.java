package PageObjects;
 
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
 
public class ReportBugPage {
 
    private WebDriver driver;
 
    private By pageHeading        = By.xpath("//h3[normalize-space()='Report Bugs']");
    
    private By progressPills      = By.xpath("//a[@href='#first' or @href='#second' or @href='#third' or @href='#fourth' or @href='#fifth']");
 
  
    private By issueTitleDropdown = By.xpath("(//select)[1]");
 
   
    private By expectedResultDropdown = By.xpath("(//select)[2]");
    private By actualResultDropdown   = By.xpath("(//select)[3]");
 
    
    private By uTestLogo          = By.xpath("//a[contains(@href,'utest.com/academy')]//img");
    private By termsLink          = By.xpath("//a[contains(text(),'Terms')]");
    private By privacyLink        = By.xpath("//a[contains(text(),'Privacy')]");
 
    
    public ReportBugPage(WebDriver driver) {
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
 
   
 
    public boolean isPageLoaded() {
        return driver.getTitle().contains("Report") ||
               driver.getCurrentUrl().contains("report");
    }
 
    public boolean isPageHeadingDisplayed() {
        return driver.findElements(pageHeading).size() > 0;
    }
 
    public boolean isPageSubtitleDisplayed() {
        return driver.getPageSource().contains("Practice creating professional bug reports");
    }
 
   
    public int getProgressPillCount() {
        return driver.findElements(progressPills).size();
    }
 
    
    public boolean isIssueTitleDropdownPresent() {
        return driver.findElements(issueTitleDropdown).size() > 0;
    }
 
   
    public boolean isIssueTypeSectionPresent() {
        return driver.getPageSource().contains("Issue Type");
    }
 
    public boolean isIssueTypeContentOptionPresent() {
        return driver.getPageSource().contains("Content");
    }
 
    public boolean isIssueTypeFunctionalOptionPresent() {
        return driver.getPageSource().contains("Functional");
    }
 
    public boolean isIssueTypeVisualOptionPresent() {
        return driver.getPageSource().contains("Visual");
    }
 
   
    public boolean isFrequencySectionPresent() {
        return driver.getPageSource().contains("Frequency");
    }
 
    public boolean isFrequencyEveryTimeOptionPresent() {
        return driver.getPageSource().contains("Every Time");
    }
 
    
    public boolean isPrioritySectionPresent() {
        return driver.getPageSource().contains("Priority");
    }
 
    public boolean isPriorityHighOptionPresent() {
        return driver.getPageSource().contains("High");
    }
 
    public boolean isPriorityCriticalOptionPresent() {
        return driver.getPageSource().contains("Critical");
    }
 
   
    public boolean isActionPerformedSectionPresent() {
        return driver.getPageSource().contains("Action Performed");
    }
 
    
    public boolean isExpectedResultDropdownPresent() {
        return driver.findElements(expectedResultDropdown).size() > 0;
    }
 
   
    public boolean isActualResultDropdownPresent() {
        return driver.findElements(actualResultDropdown).size() > 0;
    }
 
    
    public boolean isErrorMessageSectionPresent() {
        return driver.getPageSource().contains("Error Message");
    }
 
    
    public boolean isAttachmentsSectionPresent() {
        return driver.getPageSource().contains("Attachments");
    }
 
    public boolean isScreenshotSectionPresent() {
        return driver.getPageSource().contains("Screenshot");
    }
 
    public boolean isScreenRecordingSectionPresent() {
        return driver.getPageSource().contains("Screen recording");
    }
 
   
    public boolean isSubmitButtonPresent() {
        return driver.getPageSource().contains("Submit") &&
               driver.getPageSource().contains("Issue");
    }
 
    
    public boolean isInstructionsSectionPresent() {
        return driver.getPageSource().contains("Instructions");
    }
 
   
    public boolean hasFivePracticeBugs() {
        return driver.getPageSource().contains("first") &&
               driver.getPageSource().contains("second") &&
               driver.getPageSource().contains("third") &&
               driver.getPageSource().contains("fourth") &&
               driver.getPageSource().contains("fifth");
    }
 
    // Footer
    public boolean isUTestLogoDisplayed() {
        return driver.findElements(uTestLogo).size() > 0;
    }
 
    public void clickTermsLink() {
        jsClick(termsLink);
    }
 
    public void clickPrivacyLink() {
        jsClick(privacyLink);
    }
 
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
 
    public String getPageTitle() {
        return driver.getTitle();
    }
}
 