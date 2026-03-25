package PageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TypesofBugPage {
	private WebDriver driver;

	// ── Locators

	private By pageHeading        = By.xpath("//h3[normalize-space()='Types of Bugs']");
	private By pageSubtitle       = By.xpath("//h6[contains(text(),'Learn the different types')]");

	private By functionalCard     = By.xpath("//h5[normalize-space()='Functional']");
	private By visualCard         = By.xpath("//h5[normalize-space()='Visual']");
	private By contentCard        = By.xpath("//h5[normalize-space()='Content']");
	private By performanceCard    = By.xpath("//h5[normalize-space()='Performance']");
	private By crashCard          = By.xpath("//h5[normalize-space()='Crash']");

	private By allBugTypeCards = By.xpath(
			"//h5[normalize-space()='Functional' or normalize-space()='Visual' or " +
					"normalize-space()='Content' or normalize-space()='Performance' or " +
			"normalize-space()='Crash']");

	private By uTestLogo          = By.xpath("//a[contains(@href,'utest.com/academy')]//img");
	private By termsLink          = By.xpath("//a[contains(text(),'Terms')]");
	private By privacyLink        = By.xpath("//a[contains(text(),'Privacy')]");

	private By opportunitiesLink = By.xpath("//b[normalize-space()='Opportunities We Provide']");
	

	// ── Constructor ───────────────────────────────────────────────────────────

	public TypesofBugPage(WebDriver driver) {
		this.driver = driver;
	}

	// ── Helper ────────────────────────────────────────────────────────────────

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

	

	// ── Page Actions ──────────────────────────────────────────────────────────

	public boolean isPageHeadingDisplayed() {
		return driver.findElements(pageHeading).size() > 0;
	}

	public String getPageSubtitleText() {
		return driver.findElement(pageSubtitle).getText();
	}

	public int getBugTypeCategoryCount() {
		return driver.findElements(allBugTypeCards).size();
	}

	public void clickFunctionalCard() {
		jsClick(functionalCard);
	}

	public void clickVisualCard() {
		jsClick(visualCard);
	}

	public void clickContentCard() {
		jsClick(contentCard);
	}

	public void clickPerformanceCard() {
		jsClick(performanceCard);
	}

	public void clickCrashCard() {
		jsClick(crashCard);
	}

	public boolean isFunctionalCardDisplayed() {
		return driver.findElements(functionalCard).size() > 0;
	}

	public boolean isVisualCardDisplayed() {
		return driver.findElements(visualCard).size() > 0;
	}

	public boolean isContentCardDisplayed() {
		return driver.findElements(contentCard).size() > 0;
	}

	public boolean isPerformanceCardDisplayed() {
		return driver.findElements(performanceCard).size() > 0;
	}

	public boolean isCrashCardDisplayed() {
		return driver.findElements(crashCard).size() > 0;
	}

	public boolean isFunctionalDescriptionDisplayed() {
		return driver.getPageSource().contains("Workflow failures") ||
				driver.getPageSource().contains("unexpected or illogical");
	}

	public boolean isVisualDescriptionDisplayed() {
		return driver.getPageSource().contains("Visual issues") ||
				driver.getPageSource().contains("layout");
	}

	public boolean isContentDescriptionDisplayed() {
		return driver.getPageSource().contains("Content issues") ||
				driver.getPageSource().contains("spelling");
	}

	public boolean isPerformanceDescriptionDisplayed() {
		return driver.getPageSource().contains("slowness") ||
				driver.getPageSource().contains("sluggish");
	}

	public boolean isCrashDescriptionDisplayed() {
		return driver.getPageSource().contains("quits") ||
				driver.getPageSource().contains("closes unexpectedly");
	}

	public boolean isBugCounterDisplayed() {
		return driver.getPageSource().contains("You found") &&
				driver.getPageSource().contains("out of 25");
	}

	public boolean isUTestLogoDisplayed() {
		return driver.findElements(uTestLogo).size() > 0;
	}

	public void clickUTestLogo() {
		jsClick(uTestLogo);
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
	
		
	
	public void clickOpportunitiesLink() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(opportunitiesLink));
	    jsClick(opportunitiesLink);
	}
	
	private String mainWindowHandle;

	public void storeMainWindowHandle() {
	    mainWindowHandle = driver.getWindowHandle();
	}

	public void switchToNewWindow() {
	    for (String handle : driver.getWindowHandles()) {
	        if (!handle.equals(mainWindowHandle)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }
	}

	public void closeCurrentWindowAndSwitchBack() {
	    driver.close();
	    driver.switchTo().window(mainWindowHandle);
	}

	public boolean isNewWindowOpened() {
	    return driver.getWindowHandles().size() > 1;
	}
	
	
	
}

