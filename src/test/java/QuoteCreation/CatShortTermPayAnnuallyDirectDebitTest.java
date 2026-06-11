package QuoteCreation;

import TestNGUtils.TestDataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import utils.ExcelUtils;

import java.io.IOException;

public class CatShortTermPayAnnuallyDirectDebitTest extends BaseClass {

    @Test(dataProvider = "Data", dataProviderClass = TestDataProvider.class)
    public void CreateMultipleQuote(int r) throws IOException, InterruptedException {

        //Defining File path from where TestData need to be extracted
        String filepath = System.getProperty("user.dir") + "\\TestResources\\PetPlanTestBook.xlsx";

        //Getting Total Row Count in the Excel sheet
        int NofRows = ExcelUtils.getRowCount(filepath, "Cat");

        //Getting Total Col Counts in the Excel sheet
        int NofCols = ExcelUtils.getCellCount(filepath, "Cat", NofRows);

        String AccHolder = "";
        String policy_number = "";
        try {

            //Launching the Website and accepting cookies
            driver.navigate().to(p.getProperty("url"));
            acceptCookies();
            //Popup Handler
            installPopupAutoCloser(p.getProperty("popup.close.selector"));

            //Reading the Data from Excel
            String PetName = ExcelUtils.getCellData(filepath, "Cat", r, 1);
            String DDob = ExcelUtils.getCellData(filepath, "Cat", r, 2);
            String DMob = ExcelUtils.getCellData(filepath, "Cat", r, 3);
            String DYob = ExcelUtils.getCellData(filepath, "Cat", r, 4);
            String BreedName = ExcelUtils.getCellData(filepath, "Cat", r, 5);
            String firstname = ExcelUtils.getCellData(filepath, "Cat", r, 6);
            String surname = ExcelUtils.getCellData(filepath, "Cat", r, 7);
            String DDB3 = ExcelUtils.getCellData(filepath, "Cat", r, 8);
            String MDB3 = ExcelUtils.getCellData(filepath, "Cat", r, 9);
            String YDB3 = ExcelUtils.getCellData(filepath, "Cat", r, 10);
            String CMno = ExcelUtils.getCellData(filepath, "Cat", r, 11);
            String CEmail = ExcelUtils.getCellData(filepath, "Cat", r, 12);
            String PCno = ExcelUtils.getCellData(filepath, "Cat", r, 13);
            String HMDYP = ExcelUtils.getCellData(filepath, "Cat", r, 14);
            AccHolder = ExcelUtils.getCellData(filepath, "Cat", r, 15);

            //PAGE 1
            //Select Pet Type
            scrollUntilVisible(By.xpath(p.getProperty("CatBtn"))).click();
            //Capturing Pet Name
            scrollUntilVisible(By.xpath(p.getProperty("Pet_name"))).sendKeys(PetName);
            //Capturing Pet gender
            scrollUntilVisible(By.xpath(p.getProperty("Male"))).click();
            //Capturing Breed name from Excel
            scrollUntilVisible(By.xpath(p.getProperty("CatBreed"))).sendKeys(BreedName);

            //Capturing PetDOB
            scrollUntilVisible(By.xpath(p.getProperty("Day1"))).sendKeys(DDob);
            scrollUntilVisible(By.xpath(p.getProperty("Month1"))).sendKeys(DMob);
            scrollUntilVisible(By.xpath(p.getProperty("Year1"))).sendKeys(DYob);

            scrollUntilVisible(By.xpath(p.getProperty("didNotPayForPet"))).click();

            //Any Sign of illness
            scrollUntilVisible(By.xpath(p.getProperty("No"))).click();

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
            //Short term
            scrollUntilVisible(By.xpath(p.getProperty("Short_term"))).click();
            //Short-term Cover for Vet Bill
            scrollUntilVisible(By.xpath(p.getProperty("Short_term_Bill"))).click();
            //Do you need death cover-No Thanks
            //scrollUntilVisible(By.xpath(p.getProperty("NoThanks"))).click();
            //Continue to Next page
            scrollUntilVisible(By.xpath(p.getProperty("Continue"))).click();

            //PAGE4
            //How much did you pay
            //scrollUntilVisible(By.xpath(p.getProperty("How_much_did_you_pay"))).sendKeys(HMDYP);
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
            scrollUntilVisible(By.xpath(p.getProperty("DirectDebit"))).click();
            //Capture Name of Account Holder
            scrollUntilVisible(By.xpath(p.getProperty("Name_of_Acc_Holder"))).sendKeys(AccHolder);
            //Capturing Sort Code
            scrollUntilVisible(By.xpath(p.getProperty("SortCode1"))).sendKeys("20");
            scrollUntilVisible(By.xpath(p.getProperty("SortCode2"))).sendKeys("20");
            scrollUntilVisible(By.xpath(p.getProperty("SortCode3"))).sendKeys("20");
            //Capturing the Account Number
            scrollUntilVisible(By.xpath(p.getProperty("Acc_Number"))).sendKeys("88888888");
            //click pay now
            scrollUntilVisible(By.xpath(p.getProperty("Continue"))).click();

            //Capturing Policy Number
            WebElement element = scrollUntilTextIsPresent(By.xpath(p.getProperty("PolicyNumber")));
            policy_number = element.getText().trim();
            System.out.println("Policy Number for " + AccHolder + " : " + policy_number);

            //wait for capturing screenshot so that policy number will be visible in the screen
            Thread.sleep(3000);

            //Capture Screenshot
            ExcelUtils.addScreenshotToWord(driver, doc, "Policy number for " + AccHolder + " is: " + policy_number, r);

            //Upload the captured policy number from page to excel
            ExcelUtils.SetCellData(filepath, "Cat", r, 16, policy_number);
            ExcelUtils.SetCellData(filepath, "Cat", r, 17, "Success");
            ExcelUtils.FillCellGreen(filepath, "Cat", r, 17);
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
            ExcelUtils.SetCellData(filepath, "Cat", r, 16, "");
            ExcelUtils.SetCellData(filepath, "Cat", r, 17, "Failed");
            ExcelUtils.FillCellRed(filepath, "Cat", r, 17);
            //Fail the test
            Assert.fail("Test failed for row: " + r, e);

        } finally {
         //clear cookies or refresh the page
            driver.manage().deleteAllCookies();
            driver.navigate().refresh();

        }


    }

}
