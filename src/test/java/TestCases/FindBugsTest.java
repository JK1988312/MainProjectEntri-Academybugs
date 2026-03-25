package TestCases;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseSetup;
import PageObjects.FindBugPage;
import PageObjects.HomePage;

public class FindBugsTest extends BaseSetup {

	HomePage homePage;
	FindBugPage findBugPage;

	// TC-001 
	@Test
	public void verifyFindBugsPageLoads() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);

		Assert.assertTrue(driver.getTitle().contains("Find"),
				"Page title should contain 'Find'");
		Assert.assertTrue(findBugPage.isPageSubtitleDisplayed(),
				"Page subtitle mentioning '25 real bugs' should be displayed");
	}

	// TC-002 
	@Test
	public void verifyProductGridDisplaysEighteenProducts() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);

		int count = findBugPage.getProductCount();
		Assert.assertEquals(count, 18,
				"Find Bugs page should display 18 products in the grid");
	}

	// TC-003 
	@Test
	public void verifyAllProductImagesLoad() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);

		Assert.assertTrue(findBugPage.areAllProductImagesLoaded(),
				"All product images should load without broken image icons");
	}

	// TC-004
	@Test
	public void verifyAddToCartWorksForDnkYellowShoes() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);
		findBugPage.clickAddToCartForDnkShoes();

		Assert.assertTrue(findBugPage.isAddToCartSuccessMsgDisplayed(),
				"'Successfully Added to your Shopping Cart' message should appear");
	}

	// TC-005
	@Test
	public void verifyCheckoutNowNavigatesToCartPage() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);
		findBugPage.clickAddToCartForDnkShoes();
		findBugPage.clickCheckoutNow();

		Assert.assertTrue(findBugPage.isOnCartPage(),
				"User should be navigated to cart page (URL contains 'my-cart')");
	}

	// TC-006 
	@Test
	public void verifyLoginForPricingDisplayedForDarkBlueDenimJeans() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);

		Assert.assertTrue(findBugPage.isLoginForPricingDisplayed(),
				"Dark Blue Denim Jeans should display 'Login for Pricing' instead of a price");
	}


	// TC-007
	@Test
	public void verifySortByPriceHighLowWorks() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);
		findBugPage.selectSortByPriceHighLow();

		Assert.assertTrue(findBugPage.isProductGridDisplayed(),
				"Product grid should still be displayed after sorting by Price High-Low");
	}

	// TC-008
	@Test
	public void verifySortByTitleAZWorks() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);
		findBugPage.selectSortByTitleAZ();

		List<WebElement> titles = findBugPage.getProductTitles();
		Assert.assertTrue(titles.size() > 0,
				"Products should be listed after sorting by Title A-Z");
	}



	// TC-009
	@Test
	public void verifyClickingProductNavigatesToDetailPage() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);
		findBugPage.clickFlamingoTshirt();

		Assert.assertTrue(findBugPage.isOnProductDetailPage(),
				"Clicking a product name should navigate to its detail page");
	}

	// TC-010
	@Test
	public void verifyBlueHoodieShowsDiscountPrice() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);

		Assert.assertTrue(findBugPage.isDiscountPriceDisplayed(),
				"Blue Hoodie should display both original and discounted prices");
	}

	// TC-011
	@Test
	public void verifySelectOptionsBtnAppearsForVariantProducts() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);

		Assert.assertTrue(findBugPage.isSelectOptionsBtnDisplayed(),
				"'Select Options' button should appear for products with variants (Fall Coat, Denim Coat, Professional Suit)");
	}

	// TC-012
	@Test
	public void verifyBugCounterDisplayedOnFindBugsPage() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);

		Assert.assertTrue(findBugPage.isBugCounterDisplayed(),
				"Bug counter 'You found X bugs out of 25' should be displayed");
	}

	// TC-013
	@Test
	public void verifyBugTrackerPanelDisplayed() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);

		Assert.assertTrue(findBugPage.isBugTrackerPanelDisplayed(),
				"Numbered bug tracker panel (1-25) should be visible on the Find Bugs page");
	}


	// TC-014
	@Test
	public void verifyFindBugsPageUrlIsCorrect() {

		homePage = new HomePage(driver);
		homePage.removeTourOverlay();
		homePage.clickOnFindBugs();

		findBugPage = new FindBugPage(driver);

		Assert.assertTrue(driver.getCurrentUrl().contains("find-bugs"),
				"URL should contain 'find-bugs' when on Find Bugs page");
	}

}

