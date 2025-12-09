package Com.ComCast.crm.LoginTestNG;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.comcast.crm.ObjectRepositoryUtlity.DispatchDashBoardObj;
import com.comcast.crm.ObjectRepositoryUtlity.NewBookingObj;

import Genericlabaries.BaseClass;
import Genericlabaries.Excelutility;
import Genericlabaries.JavaUtility;
import Genericlabaries.WebdriverUtility;

public class NewBooking extends BaseClass {

	// public NewBookingObj booking;
	// public WebdriverUtility ResWeb;

	public JavaUtility random = new JavaUtility();
	public static String bookingNumber = "";

	@Test(groups = { "smoke" })
	public void BookingDashBoard() throws Throwable {
		WebdriverUtility ResWeb = new WebdriverUtility();
		NewBookingObj booking = new NewBookingObj(driver);

		// Click on "New Booking"
		WebElement NewBooking = booking.getNewbooking();
		ResWeb.WaitForElementClick(driver, NewBooking);
		NewBooking.click();
		// Click on "Pickup Click" twice

		WebElement PickupClick = booking.getPickupClick();
		ResWeb.WaitForElementClick(driver, PickupClick);
		PickupClick.click();

		// Click on "Pickup"
		WebElement pickup = booking.getPickup();
		ResWeb.WaitForElementClick(driver, pickup);
		pickup.click();
		
		
		WebElement DropoffClick = booking.getDropoffClick();
		ResWeb.WaitForElementClick(driver, DropoffClick);
		DropoffClick.click();
		
		Thread.sleep(2000);

		WebElement Dropoff = booking.getDropoff();
		ResWeb.WaitForElementClick(driver, Dropoff);
		Dropoff.click();

		// Enter flight and arriving details
		WebElement FlightNo = booking.getFlightNo();
		ResWeb.WaitForElementClick(driver, FlightNo);
		FlightNo.sendKeys("AF1247");

		WebElement ArrivingFrom = booking.getArrivingFrom();
		ResWeb.WaitForElementClick(driver, ArrivingFrom);
		ArrivingFrom.sendKeys("London");

		// Select Pickup time
		WebElement Timedrop = booking.getPickUpMeAfter();
		ResWeb.WaitForElementClick(driver, Timedrop);
		ResWeb.selectIndex(Timedrop, 2);

		// Drop-off selection
		

		// Terminal
		/*
		 * WebElement Terminal = booking.getTerminal();
		 * ResWeb.WaitForElementClick(driver, Terminal); Terminal.sendKeys("A1577");
		 */

		// Select Date
		WebElement DateSelection = booking.getDateSelection();
		ResWeb.WaitForElementClick(driver, DateSelection);
		DateSelection.click();

		booking.selectDate(2);

		// Select Hours and Minutes
		WebElement Hours = booking.getHours();
		ResWeb.WaitForElementClick(driver, Hours);
		ResWeb.selectIndex(Hours, 2);

		WebElement Minutes = booking.getMinutes();
		ResWeb.WaitForElementClick(driver, Minutes);
		ResWeb.selectIndex(Minutes, 5);

		// Passenger dropdown
		WebElement passenger = booking.getPassenger();
		ResWeb.WaitForElementClick(driver, passenger);
		ResWeb.selectIndex(passenger, 2);

		// Hand Luggage
		WebElement handLuggage = booking.getHandLuggage();
		ResWeb.WaitForElementClick(driver, handLuggage);
		ResWeb.selectIndex(handLuggage, 2);

		// Check-In Luggage
		WebElement CheckLuggage = booking.getCheckInLuggage();
		ResWeb.WaitForElementClick(driver, CheckLuggage);
		ResWeb.selectIndex(CheckLuggage, 1);

		// Passenger detail

		WebElement customername = booking.getCustomerName();
		ResWeb.WaitForElementClick(driver, customername);
		customername.sendKeys("Test");

		WebElement Email = booking.getEmail();
		ResWeb.WaitForElementClick(driver, customername);
		Email.sendKeys("test.customer@cabcher.com");

		WebElement submit = booking.getSubmit();
		ResWeb.scrolltoElement(driver, submit);
		submit.click();
		Excelutility excel = new Excelutility();

		for (int i = 0; i < 1; i++) { // Loop to simulate 10 bookings
			// 1. Perform steps to make a new booking
			// --- your Selenium code to make a booking goes here ---

			// 2. Extract booking ID from success alert
			String bookingIDText = driver.findElement(By.xpath("//div[@class='alert alert-success text-center']"))
					.getText();
			String bookingNumber = bookingIDText.replaceAll("\\D+", "");

			System.out.println("Booking Number: " + bookingNumber);

			// 3. Get next empty row in Excel
			// int nextRow = excel.getNextEmptyRow("Sheet1");

			// 4. Write booking number to Excel
			excel.SetDataIntoExcel("Sheet1", i, 0, bookingNumber);
		}

	}

	@Test(groups = { "smoke" })
	public void DriverAllocation() throws Throwable {

		WebdriverUtility ResWeb = new WebdriverUtility();
		DispatchDashBoardObj dispatch = new DispatchDashBoardObj(driver);

		// Open Dispatch page
		dispatch.getDispatch().click();
		Thread.sleep(1000);

		// Search for "test"
		WebElement search = dispatch.getFilterSearch();
		ResWeb.WaitForElementClick(driver, search);
		search.click();

		Excelutility excel = new Excelutility();

		String booking = excel.getDataFromExcel("Sheet1", 0, 0);
		search.sendKeys(booking);
		Thread.sleep(2000);

		List<WebElement> assignBtns = dispatch.getDriverassin();

		// Loop through each button and click
		for (WebElement btn : assignBtns) {
			btn.click();
			// Optionally, add wait or verification here
			WebElement drivername = driver.findElement(By.xpath("//input[@id=\"driverAllocationID1\"]"));
			Thread.sleep(2000);
			drivername.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@id=\"sendNotificationDriver\"]")).click();

			driver.findElement(By.xpath("//button[@id=\"driverUpdate\"]")).click();
            Thread.sleep(15000);
		}

	}

	/*
	 * @Test public void NewbookingCustomerDetailsAccount() throws
	 * InterruptedException { NewBookingObj booking1 = new NewBookingObj(driver);
	 * WebdriverUtility ResWeb = new WebdriverUtility();
	 * 
	 * WebElement NewBooking = booking1.getNewbooking();
	 * ResWeb.WaitForElementClick(driver, NewBooking); NewBooking.click(); // Click
	 * on "Pickup Click" twice
	 * 
	 * WebElement PickupClick = booking1.getPickupClick();
	 * ResWeb.WaitForElementClick(driver, PickupClick); PickupClick.click();
	 * 
	 * // Click on "Pickup" WebElement pickup = booking1.getPickup();
	 * ResWeb.WaitForElementClick(driver, pickup); pickup.click();
	 * 
	 * // Enter flight and arriving details WebElement FlightNo =
	 * booking1.getFlightNo(); ResWeb.WaitForElementClick(driver, FlightNo);
	 * FlightNo.sendKeys("AF1247");
	 * 
	 * WebElement ArrivingFrom = booking1.getArrivingFrom();
	 * ResWeb.WaitForElementClick(driver, ArrivingFrom);
	 * ArrivingFrom.sendKeys("London");
	 * 
	 * // Select Pickup time WebElement Timedrop = booking1.getPickUpMeAfter();
	 * ResWeb.WaitForElementClick(driver, Timedrop); ResWeb.select(Timedrop, 2);
	 * 
	 * // Drop-off selection WebElement DropoffClick = booking1.getDropoffClick();
	 * ResWeb.WaitForElementClick(driver, DropoffClick); DropoffClick.click();
	 * 
	 * WebElement Dropoff = booking1.getDropoff();
	 * ResWeb.WaitForElementClick(driver, Dropoff); Dropoff.click();
	 * 
	 * // Terminal WebElement Terminal = booking1.getTerminal();
	 * ResWeb.WaitForElementClick(driver, Terminal); Terminal.sendKeys("A1577");
	 * 
	 * // Select Date WebElement DateSelection = booking1.getDateSelection();
	 * ResWeb.WaitForElementClick(driver, DateSelection); DateSelection.click();
	 * 
	 * WebElement selectdate = booking1.getselectdate();
	 * ResWeb.WaitForElementClick(driver, selectdate); selectdate.click();
	 * 
	 * // Select Hours and Minutes WebElement Hours = booking1.getHours();
	 * ResWeb.WaitForElementClick(driver, Hours); ResWeb.select(Hours, 2);
	 * 
	 * WebElement Minutes = booking1.getMinutes();
	 * ResWeb.WaitForElementClick(driver, Minutes); ResWeb.select(Minutes, 5);
	 * 
	 * // Passenger dropdown WebElement passenger = booking1.getPassenger();
	 * ResWeb.WaitForElementClick(driver, passenger); ResWeb.select(passenger, 2);
	 * 
	 * // Hand Luggage WebElement handLuggage = booking1.getHandLuggage();
	 * ResWeb.WaitForElementClick(driver, handLuggage); ResWeb.select(handLuggage,
	 * 2);
	 * 
	 * // Check-In Luggage WebElement CheckLuggage = booking1.getCheckInLuggage();
	 * ResWeb.WaitForElementClick(driver, CheckLuggage); ResWeb.select(CheckLuggage,
	 * 1);
	 * 
	 * WebElement Account = booking1.getCustomerCategoryAccount();
	 * ResWeb.WaitForElementClick(driver, Account); Account.click();
	 * 
	 * // Passenger detail
	 * 
	 * WebElement customername = booking1.getCustomerName();
	 * ResWeb.WaitForElementClick(driver, customername);
	 * customername.sendKeys("Test");
	 * 
	 * WebElement Email = booking1.getEmail(); ResWeb.WaitForElementClick(driver,
	 * customername); Email.sendKeys("test.customer@cabcher.com");
	 * Thread.sleep(2000); WebElement submit = booking1.getSubmit();
	 * ResWeb.scrolltoElement(driver, submit); submit.click();
	 * 
	 * }
	 */
}
