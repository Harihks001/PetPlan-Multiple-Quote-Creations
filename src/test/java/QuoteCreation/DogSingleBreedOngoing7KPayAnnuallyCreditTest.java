package QuoteCreation;

import TestNGUtils.TestDataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import utils.ExcelUtils;

import java.io.IOException;
import java.time.Duration;

public class DogSingleBreedOngoing7KPayAnnuallyCreditTest extends BaseClass {

    @Test(dataProvider = "Data", dataProviderClass = TestDataProvider.class)
    public void CreateMultipleQuote(int r) throws IOException, InterruptedException {

        //Defining File path from where TestData need to be extracted
        String filepath = System.getProperty("user.dir") + "\\TestResources\\PetPlanTestBook.xlsx";

        //Getting Total Row Count in the Excel sheet
        int NofRows = ExcelUtils.getRowCount(filepath, "Dog");

        //Getting Total Col Counts in the Excel sheet
        int NofCols = ExcelUtils.getCellCount(filepath, "Dog", NofRows);

        String AccHolder = "";
        String policy_number = "";
        try {

            //Launching the Website and accepting cookies
            driver.navigate().to(p.getProperty("url"));
            acceptCookies();

            //Popup Handler
            installPopupAutoCloser(p.getProperty("popup.close.selector"));

            //Reading the Data from Excel
            String PetName = ExcelUtils.getCellData(filepath, "Dog", r, 1);
            String DDob = ExcelUtils.getCellData(filepath, "Dog", r, 2);
            String DMob = ExcelUtils.getCellData(filepath, "Dog", r, 3);
            String DYob = ExcelUtils.getCellData(filepath, "Dog", r, 4);
            // String First_Breed = ExcelUtils.getCellData(filepath, "Dog", r, 5);
            String Second_Breed = ExcelUtils.getCellData(filepath, "Dog", r, 6);
            String firstname = ExcelUtils.getCellData(filepath, "Dog", r, 7);
            String surname = ExcelUtils.getCellData(filepath, "Dog", r, 8);
            String DDB3 = ExcelUtils.getCellData(filepath, "Dog", r, 9);
            String MDB3 = ExcelUtils.getCellData(filepath, "Dog", r, 10);
            String YDB3 = ExcelUtils.getCellData(filepath, "Dog", r, 11);
            String CMno = ExcelUtils.getCellData(filepath, "Dog", r, 12);
            String CEmail = ExcelUtils.getCellData(filepath, "Dog", r, 13);
            String PCno = ExcelUtils.getCellData(filepath, "Dog", r, 14);
            String HMDYP = ExcelUtils.getCellData(filepath, "Dog", r, 15);
            AccHolder = ExcelUtils.getCellData(filepath, "Dog", r, 16);

            //PAGE 1
            //Select Pet Type
            scrollUntilVisible(By.xpath(p.getProperty("DogBtn"))).click();
            //Capturing Pet Name
            scrollUntilVisible(By.xpath(p.getProperty("Pet_name"))).sendKeys(PetName);
            //Capturing Pet gender
            scrollUntilVisible(By.xpath(p.getProperty("Male"))).click();
            //Capturing Breed
            scrollUntilVisible(By.xpath(p.getProperty("Single_Breed"))).click();

            //Capturing Breed name from Excel
            scrollUntilVisible(By.xpath(p.getProperty("DogBreed"))).sendKeys(Second_Breed);

            //Capturing PetDOB
            scrollUntilVisible(By.xpath(p.getProperty("Day1"))).sendKeys(DDob);
            scrollUntilVisible(By.xpath(p.getProperty("Month1"))).sendKeys(DMob);
            scrollUntilVisible(By.xpath(p.getProperty("Year1"))).sendKeys(DYob);

            scrollUntilVisible(By.xpath(p.getProperty("didNotPayForPet"))).click();
            //Any Sign of illness
            scrollUntilVisible(By.xpath(p.getProperty("No"))).click();
            //Declaration IS this Statement correct
            // driver.findElement(By.tagName("body")).click();
            scrollUntilVisible(By.xpath(p.getProperty("statement_correct"))).click();

            //Skipping the step When would you like your cover to start?
            //as value is auto captured

            //Continue to Next page
            scrollUntilVisible(By.xpath(p.getProperty("Continue"))).click();

            //PAGE 2
            //Capturing the Title
            WebElement title = scrollUntilVisible(By.xpath(p.getProperty("Title")));
            Select TDD = new Select(title);
            TDD.selectByValue("Mr");
            //Capturing the First name
            scrollUntilVisible(By.xpath(p.getProperty("First_name"))).sendKeys(firstname);
            //Capturing the Surname
            scrollUntilVisible(By.xpath(p.getProperty("Surname"))).sendKeys(surname);
            //Capturing Customer DOB
            scrollUntilVisible(By.xpath(p.getProperty("Day3"))).sendKeys(DDB3);
            scrollUntilVisible(By.xpath(p.getProperty("Month3"))).sendKeys(MDB3);
            scrollUntilVisible(By.xpath(p.getProperty("Year3"))).sendKeys(YDB3);
            //Capture Contact Mobile Number
            scrollUntilVisible(By.xpath(p.getProperty("Contact_mobile_number"))).sendKeys(CMno);
            //Capture the Email Address
            scrollUntilVisible(By.xpath(p.getProperty("Contact_email_address"))).sendKeys(CEmail);
            //Capture the Postcode
            scrollUntilVisible(By.xpath(p.getProperty("Postcode_Check"))).sendKeys(PCno);
            //Click Find Address
            scrollUntilVisible(By.xpath(p.getProperty("Find_address"))).click();
            //Capturing the Address
            WebElement address = scrollUntilVisible(By.xpath(p.getProperty("Select_Address")));
            Select ADD = new Select(address);
            //ADD.selectByValue("GB|RM|A|10078045");
            ADD.selectByIndex(4);
            Thread.sleep(2000);
            //Continue to Next page
            scrollUntilVisible(By.xpath(p.getProperty("Continue"))).click();

            //PAGE3
            //Ongoing
            scrollUntilVisible(By.xpath(p.getProperty("Ongoing"))).click();
            //Short-term Cover for Vet Bill
            scrollUntilVisible(By.xpath(p.getProperty("7KPermonth"))).click();
            //Do you need death cover-No Thanks
            //scrollUntilVisible(By.xpath(p.getProperty("NoThanks"))).click();
            //Continue to Next page
            scrollUntilVisible(By.xpath(p.getProperty("Continue"))).click();

            //PAGE4
            //How much did you pay
            // scrollUntilVisible(By.xpath(p.getProperty("How_much_did_you_pay"))).sendKeys(HMDYP);
            //Has Test ever needed the vet for any reason?
            scrollUntilVisible(By.xpath(p.getProperty("No1"))).click();
            //Has Test ever showed any symptoms of an injury or illness and didn't need the vet?
            scrollUntilVisible(By.xpath(p.getProperty("No2"))).click();
            //Have you ever had any pet insurance declined or refused?
            scrollUntilVisible(By.xpath(p.getProperty("No3"))).click();
            //Declarations
            scrollUntilVisible(By.xpath(p.getProperty("Declaration1"))).click();
            scrollUntilVisible(By.xpath(p.getProperty("Declaration2"))).click();
            //Review and Pay
            scrollUntilVisible(By.xpath(p.getProperty("Continue"))).click();

            //PAGE5
            //Click Pay Annually
            scrollUntilVisible(By.xpath(p.getProperty("Pay_Annually"))).click();
            //Click Annual direct debit
            scrollUntilVisible(By.xpath(p.getProperty("CreditCard"))).click();
            //Capture Name of Account Holder
            scrollUntilVisible(By.xpath(p.getProperty("CreditCardAccountName"))).sendKeys("Test");

            //Confirm Card registered at
            scrollUntilVisible(By.xpath(p.getProperty("CardRegisteredAt"))).click();

            //Capture Card Details
            scrollUntilVisible(By.xpath(p.getProperty("EnterCardDetails"))).click();
            Thread.sleep(3000);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                    By.id("copsIframe")
            ));

            //Capturing the Card Number
            scrollUntilVisible(By.xpath(p.getProperty("CardNumber"))).sendKeys("4444333322221111");

            //Select the Expiry Yer and Month
            WebElement ExpiryMonth = scrollUntilVisible(By.xpath(p.getProperty("ExpiryMonthField")));
            Select EM = new Select(ExpiryMonth);
            EM.selectByValue("01");
            WebElement ExpiryYear = scrollUntilVisible(By.xpath(p.getProperty("ExpiryYearField")));
            Select EY = new Select(ExpiryYear);
            EY.selectByValue("2028");
            //Capture the CSC
            scrollUntilVisible(By.xpath(p.getProperty("CardCSC"))).sendKeys("123");
            //click pay now
            scrollUntilVisible(By.xpath(p.getProperty("PayNow"))).click();

            // IMPORTANT: switch back after payment iframe use
            driver.switchTo().defaultContent();

            //Capturing Policy Number
            WebElement element = scrollUntilTextIsPresent(By.xpath(p.getProperty("PolicyNumber")));
            policy_number = element.getText().trim();
            System.out.println("Policy Number for " + AccHolder + " : " + policy_number);

            //wait for capturing screenshot so that policy number will be visible in the screen
            Thread.sleep(3000);

            //Capture Screenshot
            ExcelUtils.addScreenshotToWord(driver, doc, "Policy number for " + AccHolder + " is: " + policy_number, r);

            //Upload the captured policy number from page to excel
            ExcelUtils.SetCellData(filepath, "Dog", r, 17, policy_number);
            ExcelUtils.SetCellData(filepath, "Dog", r, 18, "Success");
            ExcelUtils.FillCellGreen(filepath, "Dog", r, 18);

        } catch (Exception e) {
            System.out.println("Test failed for row: " + r);
            try {
                String base64 = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BASE64);

                Reporter.getCurrentTestResult().setAttribute("screenshot", base64);

            } catch (Exception ex) {
                System.out.println("Screenshot also failed");
            }
            ExcelUtils.addScreenshotToWord(driver, doc,
                    "Policy for " + AccHolder + " : TEST FAILED", r);
            ExcelUtils.SetCellData(filepath, "Dog", r, 17, "");
            ExcelUtils.SetCellData(filepath, "Dog", r, 18, "Failed");
            ExcelUtils.FillCellRed(filepath, "Dog", r, 18);
            //Fail the test
            Assert.fail("Test failed for row: " + r, e);
        } finally {
            driver.manage().deleteAllCookies(); // Optional cleanup
            driver.navigate().refresh();
        }
    }

}
