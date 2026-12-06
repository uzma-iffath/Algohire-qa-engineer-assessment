package hotel_booking;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import pom_shady_bb.Home;
public class Explore_all_tabs {

    WebDriver driver;
    Home home;

    // Open browser before every test
    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://automationintesting.online/");

        home = new Home(driver);
    }


    // TEST CASE 1: Verify Rooms tab
    @Test
    public void testRoomsTab() {

        Assert.assertTrue(
            home.isRoomsTabDisplayed(),
            "Rooms tab is not displayed"
        );

        home.clickRoomsTab();

        Assert.assertTrue(
            home.isSectionDisplayed("rooms"),
            "Rooms section is not displayed"
        );
    }


    // TEST CASE 2: Verify Booking tab
    @Test
    public void testBookingTab() {

        Assert.assertTrue(
            home.isBookingTabDisplayed(),
            "Booking tab is not displayed"
        );

        home.clickBookingTab();

        Assert.assertTrue(
            home.isSectionDisplayed("booking"),
            "Booking section is not displayed"
        );
    }


    // TEST CASE 3: Verify Contact tab
    @Test
    public void testContactTab() {

        Assert.assertTrue(
            home.isContactTabDisplayed(),
            "Contact tab is not displayed"
        );

        home.clickContactTab();

        Assert.assertTrue(
            home.isSectionDisplayed("contact"),
            "Contact section is not displayed"
        );
    }


    // Close browser after every test
    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}

	


