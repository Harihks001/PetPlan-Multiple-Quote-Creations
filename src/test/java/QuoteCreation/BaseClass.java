package QuoteCreation;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

public class BaseClass {

    protected WebDriver driver;
    public Properties p;

    XWPFDocument doc;
    FileOutputStream out;


    // Static block to set the EdgeDriver path
    static {
        System.setProperty("webdriver.edge.driver", "C:\\Drivers\\Edge\\msedgedriver.exe");
    }

    // Custom scrolling method (reusable by child classes)
    public WebElement scrollUntilVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        return element;
    }

    // Accept cookies method (reusable by child classes)
    public void acceptCookies() {
        try {
            WebElement acceptBtn = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler")));
            acceptBtn.click();
        } catch (Exception e) {
            System.out.println("No cookie banner found or already accepted.");
        }
    }

    //Wait till the dynamic text is visible to capture the value
    public WebElement scrollUntilTextIsPresent(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until the element is visible
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

        // Wait until the element has non-empty text
        wait.until(driver -> !element.getText().trim().isEmpty());

        return element;
    }

    public static void PopupHandler(WebDriver driver) throws InterruptedException {
        List<WebElement> elements = driver.findElements(By.xpath("//a[@class='close-sc closeStyle1-sc']"));
        try {
            if (!elements.isEmpty()) {
                elements.getFirst().click();
            }
        } catch (Exception ignored) {
        }

        try {
            elements = driver.findElements(By.xpath("//a[@class='close-sc closeStyle1-sc']"));
            if (!elements.isEmpty()) {
                elements.getFirst().click();
            }
        } catch (Exception ignored) {
        }

    }


    // Setup browser before tests
    @BeforeClass
    public void setUp() throws IOException {
        //loading Property file
        FileReader file = new FileReader("src/main/resources/Config.properties");
        p = new Properties();
        p.load(file);

        //Window management
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));


        //Evidence setup
        String className = this.getClass().getSimpleName();

       // Create Evidence directory if not exists
        String dirPath = System.getProperty("user.dir") + "\\Evidence";
        File dir = new File(dirPath);

        if (!dir.exists()) {
            dir.mkdirs(); // Creates folder automatically
        }
        String filePath = System.getProperty("user.dir") + "\\Evidence\\" + className + ".docx";

        doc = new XWPFDocument();
        out = new FileOutputStream(filePath);

    }


    // Cleanup after tests
    @AfterClass
    public void tearDown() throws IOException {

        if (doc != null && out != null) {
            doc.write(out);
            out.close();
            doc.close();
        }

        if (driver != null) {
            driver.quit();
        }
    }

    //Methods to handle add
    public void handleAdIfPresent(WebDriver driver, Properties p) {
        try {
            WebElement singleAdd = scrollUntilVisible(By.xpath(p.getProperty("Disable_Add")));

            // If Disable_Add is displayed, click it and exit
            if (singleAdd != null && singleAdd.isDisplayed()) {
                singleAdd.click();
                return; // Done, exit method
            }

            // If not displayed, try closing popups
            int attempts = 0;
            while (attempts < 2) {
                try {
                    WebElement closeButton1 = driver.findElement(By.xpath(p.getProperty("Add2")));
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
                    wait.until(ExpectedConditions.elementToBeClickable(closeButton1));
                    // closeButton1.click();
                    break;
                } catch (StaleElementReferenceException e) {
                    attempts++;
                } catch (NoSuchElementException e) {
                    break; // If button not found, exit loop
                }
            }

            int attempts1 = 0;
            while (attempts1 < 2) {
                try {
                    WebElement closeButton2 = driver.findElement(By.xpath(p.getProperty("Add1")));
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
                    wait.until(ExpectedConditions.elementToBeClickable(closeButton2));
                    // closeButton2.click();
                    break;
                } catch (StaleElementReferenceException e) {
                    attempts1++;
                } catch (NoSuchElementException e) {
                    break; // If button not found, exit loop
                }
            }

        } catch (Exception ignored) {
            // If nothing is found, ignore        // If nothing is found, ignore and exit
        }

    }


    protected void installPopupAutoCloser(String closeButtonSelector) {
        ((JavascriptExecutor) driver).executeScript(
                "const selector = arguments[0];" +
                        "if (!window.__observerInstalled) {" +
                        "  const observer = new MutationObserver(() => {" +
                        "    document.querySelectorAll(selector).forEach(btn => {" +
                        "      if (btn.offsetParent !== null) btn.click();" +
                        "    });" +
                        "  });" +
                        "  observer.observe(document.body, { childList: true, subtree: true });" +
                        "  window.__observerInstalled = true;" +
                        "}",
                closeButtonSelector
        );
    }

}