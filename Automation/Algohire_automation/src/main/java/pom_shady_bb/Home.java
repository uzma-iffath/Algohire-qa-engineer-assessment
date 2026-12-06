package pom_shady_bb;




    



import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Home {
	private WebDriver driver;
    private WebDriverWait wait;
    

   

    // Constructor
    public Home(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        PageFactory.initElements(driver, this);
    }

    

    // Rooms tab
    @FindBy(xpath = "//a[normalize-space()='Rooms']")
    WebElement roomsTab;

    // Booking tab / section
    @FindBy(xpath = "//a[normalize-space()='Booking']")
    WebElement bookingTab;

    // Contact tab
    @FindBy(xpath = "//a[normalize-space()='Contact']")
    WebElement contactTab;


   

    public boolean isRoomsTabDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOf(roomsTab)
        ).isDisplayed();
    }

    public boolean isBookingTabDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOf(bookingTab)
        ).isDisplayed();
    }

    public boolean isContactTabDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOf(contactTab)
        ).isDisplayed();
    }



    public void clickRoomsTab() {
        wait.until(
            ExpectedConditions.elementToBeClickable(roomsTab)
        ).click();
    }

    public void clickBookingTab() {
        wait.until(
            ExpectedConditions.elementToBeClickable(bookingTab)
        ).click();
    }

    public void clickContactTab() {
        wait.until(
            ExpectedConditions.elementToBeClickable(contactTab)
        ).click();
    }


   

    public boolean isSectionDisplayed(String sectionId) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id(sectionId)
            )
        ).isDisplayed();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
