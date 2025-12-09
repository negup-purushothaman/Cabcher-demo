package Com.ComCast.crm.LoginTestNG;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.comcast.crm.ObjectRepositoryUtlity.MeterFareGeneralsetting;
import com.comcast.crm.ObjectRepositoryUtlity.MeterFareObj;
import com.comcast.crm.ObjectRepositoryUtlity.PricingObj;

import Genericlabaries.BaseClass;
import Genericlabaries.Excelutility;
import Genericlabaries.WebdriverUtility;

public class MeterFareDev extends BaseClass {
    MeterFareObj Meterfare;

    @Test
    public void MeterFareAdding() throws Throwable {

        WebdriverUtility web = new WebdriverUtility();
        PricingObj price = new PricingObj(driver);
        Meterfare = new MeterFareObj(driver);
        Excelutility excel = new Excelutility();

        // Navigate to Pricing
        WebElement priceButton = price.getPricing();
        web.WaitForElementClick(driver, priceButton);
        priceButton.click();

        // Navigate to Meter
        WebElement meter = Meterfare.getMeter();
        web.WaitForElementClick(driver, meter);
        meter.click();

        // Run same process 5 times with different Excel data
        for (int j = 0; j < 5; j++) {

            WebElement addButton = Meterfare.getAdd();
            web.WaitForElementClick(driver, addButton);
            addButton.click();

            List<WebElement> carList = Meterfare.getCarlist();

            if (carList != null && !carList.isEmpty()) {
                for (int i = 0; i < carList.size(); i++) {
                    WebElement car = carList.get(i);

                    // ✅ Get data from different row each loop
                    String data = excel.getDataFromExcel("Meterfare1", j, i);
                    car.clear();
                    car.sendKeys(data);
                }
            }

            // Click update after filling the form
            Meterfare.getUpdate().click();

            // Optional: Wait a bit before next iteration
            web.waitForPageToLoad(driver);
            
        }
        
        Thread.sleep(15000);
    }




	@Test
	public void MeterFareGeneral1() throws InterruptedException {
		WebdriverUtility web = new WebdriverUtility();
		PricingObj price = new PricingObj(driver); // use inherited driver
		Meterfare = new MeterFareObj(driver);

		WebElement priceButton = price.getPricing(); // getPricingButton() was wrong
		web.WaitForElementClick(driver, priceButton); // now WebElement is not null
		priceButton.click();
		WebElement meter = Meterfare.getMeter();
		web.WaitForElementClick(driver, meter);
		meter.click();

		MeterFareGeneralsetting MeterGeneral = new MeterFareGeneralsetting(driver);
		MeterGeneral.getSettings().click();
		WebElement Base1 = MeterGeneral.getBase1();
		Base1.clear();
		Base1.sendKeys("10");

		WebElement Minimum1 = MeterGeneral.getMinimum1();
		Minimum1.clear();
		Minimum1.sendKeys("12");

		WebElement Minitue1 = MeterGeneral.getMinitue1();
		Minitue1.clear();
		Minitue1.sendKeys("9");
		WebElement Waiting1 = MeterGeneral.getWaiting1();
		Waiting1.clear();
		Waiting1.sendKeys("10");
		MeterGeneral.getUpadtegeneral().click();
		Thread.sleep(10000);

	}

}
