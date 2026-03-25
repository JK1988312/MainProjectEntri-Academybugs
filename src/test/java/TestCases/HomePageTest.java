package TestCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseSetup;
import PageObjects.HomePage;
public class HomePageTest extends BaseSetup {

    HomePage homePage;

    
  
    @Test
    public void testSiteBrandingLink() {

        HomePage homePage = new HomePage(driver);

        homePage.removeTourOverlay();   // remove blocking overlay

        homePage.clickOnSiteBranding();

        Assert.assertTrue(driver.getTitle().contains("AcademyBugs"));

    }
   
    @Test
    public void testExamplesOfBugsLink() {

        HomePage homePage = new HomePage(driver);
        homePage.clickOnExamplesOfBugs();

        System.out.println("TITLE: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());

        Assert.assertTrue(driver.getCurrentUrl().contains("bugs"));
    }

    @Test
    public void testTypesOfBugsLink() {

        homePage = new HomePage(driver);
        homePage.clickOnTypesOfBugs();

        Assert.assertTrue(driver.getTitle().contains("Types"));
    }

    @Test
    public void testFindBugsLink() {

        homePage = new HomePage(driver);
        homePage.clickOnFindBugs();

        Assert.assertTrue(driver.getTitle().contains("Find"));
    }

    @Test
    public void testReportBugsLink() {

        homePage = new HomePage(driver);
        homePage.clickOnReportBugs();

        Assert.assertTrue(driver.getTitle().contains("Report"));
    }
  
      

    }