import java.io.File;
import java.io.IOException;
import java.util.*;

import java.net.HttpURLConnection;
import java.net.URL;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

import static org.openqa.selenium.Keys.*;

public class HerokuappTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void beforeMethod() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/");
    }

    public WebElement clickWhenVisible(String xpath) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))
        );
        element.click();
        return element;
    }

    @Test
    public void abTest() {
        WebElement abTest = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='content']//*[text()='A/B Testing']")));
        abTest.click();
        System.out.println("A/B Testing Successful");
    }

    @Test
    public void addRemoveTest() {
        Random random = new Random();
        int number = random.nextInt(10);

        WebElement addRemoveTest = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='content']//*[text()='Add/Remove Elements']")));
        addRemoveTest.click();

        WebElement addElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='content']//*[text()='Add Element']")));

        //  Create random number of buttons
        for (int i = 0; i < number; i++) {
            addElement.click();
        }

        //  Delete the above number of buttons
        for (int i = 0; i < number; i++) {
            WebElement removeElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[@id='content']//*[text()='Delete']")));
            removeElement.click();
        }
        System.out.println("Add/Remove Elements Successful");
    }


    // Chatgpt sayed no way to do this in selenium directly probably wrong but oh well
    @Test
    public void basicAuthTest() {
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        String pageSource = driver.getPageSource();
        String expectedText = "Congratulations! You must have the proper credentials.";

        Assert.assertNotNull(pageSource);
        if (pageSource.contains(expectedText)) {
            System.out.println("Basic Auth Test Successful");
        } else {
            System.out.println("Basic Auth Test Failed");
        }
    }

    @Test
    public void BrokenImagesTest() throws IOException {
        WebElement brokenImagesTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='content']//*[text()='Broken Images']")));
        brokenImagesTest.click();

        List<WebElement> images = driver.findElements(By.xpath("//*[@id='content']//img"));

        for (WebElement img : images) {
            String src = img.getAttribute("src");
            System.out.println(src);

            if (src != null) {
                @SuppressWarnings("deprecation") HttpURLConnection imagesURL = (HttpURLConnection) new URL(src).openConnection();
                imagesURL.setRequestMethod("GET");
                imagesURL.connect();
                int statusCode = imagesURL.getResponseCode();
                if (statusCode == 200) {
                    System.out.println("Image is present");
                } else {
                    System.out.println("Image is corrupted");
                }

            } else {
                System.out.println("Image is corrupted");
            }
        }

    }


    @Test
    public void ChallengingDOMTest() {
        WebElement challengingDOMTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Challenging DOM']")));
        challengingDOMTest.click();

        WebElement buttonBlue = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@class='button']")));
        buttonBlue.click();

        WebElement redBlue = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@class='button alert']")));
        redBlue.click();

        WebElement greenBlue = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@class='button success']")));
        greenBlue.click();

        System.out.println("Challenging DOM successful");

    }

    @Test
    public void CheckboxesTest() {
        WebElement checkboxesTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Checkboxes']")));
        checkboxesTest.click();


        List<WebElement> checkboxes = driver.findElements(By.xpath("//*[@type='checkbox']"));

        for (int i = 0; i < checkboxes.size(); i++) {
            WebElement checkbox = checkboxes.get(i);

            if (!checkbox.isSelected()) {
                System.out.println("Checkbox  " + (i + 1) + " is empty so it was clicked");
                checkbox.click();
            } else {
                System.out.println("Checkbox  " + (i + 1) + " is selected");
            }
        }
    }


    @Test
    // No way to interact with the right click menu with selenium apparently, maybe wrong?
    public void ContextMenuTest() {
        WebElement contextMenuTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Context Menu']")));
        contextMenuTest.click();

        WebElement rightClickBox = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='hot-spot']")));

        Actions actions = new Actions(driver);
        actions.contextClick(rightClickBox);
        actions.contextClick(rightClickBox).perform();

        Alert alert = driver.switchTo().alert();
        alert.accept();

    }


    @Test
    // I don't know how else to do this, what's the difference?
    public void DigestAuthenticationTest() {
        driver.get("https://admin:admin@the-internet.herokuapp.com/digest_auth");
        String pageSource = driver.getPageSource();
        String expectedText = "Congratulations! You must have the proper credentials.";

        Assert.assertNotNull(pageSource);
        if (pageSource.contains(expectedText)) {
            System.out.println("Digest Auth Test Successful");
        } else {
            System.out.println("Digest Auth Test Failed");
        }
    }


    @Test
    public void DisappearingElementsTest() throws IOException {
        WebElement disappearingElementsTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Disappearing Elements']")));
        disappearingElementsTest.click();

        List<WebElement> elements = driver.findElements(By.xpath("//a[text()]"));

        for (WebElement element : elements) {
            String elementClick = element.getAttribute("href");

            // I should do some reverse logic here, it will look and read better
            if (elementClick != null) {
                @SuppressWarnings("deprecation") HttpURLConnection imagesURL = (HttpURLConnection) new URL(elementClick).openConnection();
                imagesURL.setRequestMethod("GET");
                imagesURL.connect();
                int statusCode = imagesURL.getResponseCode();
                if (statusCode == 200) {
                    System.out.println("Link is good");
                } else {
                    System.out.println("Link is corrupted");
                }
            } else {
                System.out.println("Link is corrupted");
            }
        }
    }

    @Test
    public void DragAndDropTest() {
        WebElement dragAndDropTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Drag and Drop']")));
        dragAndDropTest.click();

        WebElement boxA = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(
                        "//*[@id='column-a']")));

        WebElement boxB = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(
                        "//*[@id='column-b']")));

        Actions actions = new Actions(driver);

        for (int i = 0; i < 5; i++) {
            actions.dragAndDrop(boxA, boxB).perform();
        }
        System.out.println("Drag and Drop Test Successful");
    }


    @Test
    public void DropdownTest() {
        WebElement dropdownTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Dropdown']")));
        dropdownTest.click();

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='dropdown']")));
        dropdown.click();

        Random random = new Random();
        int i = random.nextInt(2);
        i = i + 2;

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='dropdown']/option[" + i + "]")));
        option.click();

        System.out.println("Dropdown Test successful");
    }


    @Test
    public void DynamicContentTest() throws IOException {
        WebElement dynamicContentTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Dynamic Content']")));
        dynamicContentTest.click();

        List<WebElement> profilePictures = driver.findElements(By.xpath(
                "//*[@id='content']/div[*]/div[1]/img"));


        for (WebElement profile : profilePictures) {
            String src = profile.getAttribute("src");
            if (src != null) {
                @SuppressWarnings("deprecation") HttpURLConnection imagesURL = (HttpURLConnection) new URL(src).openConnection();
                imagesURL.setRequestMethod("GET");
                imagesURL.connect();
                int status = imagesURL.getResponseCode();
                if (status == 200) {
                    System.out.println("This picture is okay");
                } else {
                    System.out.println("This picture is not okay");
                }
            }
            System.out.println(src);
        }
        System.out.println("Dynamic Content Test successful");
    }


    @Test
    public void DynamicControlsTest() {
        WebElement dynamicControlsTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Dynamic Controls']")));
        dynamicControlsTest.click();


        WebElement checkbox = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='checkbox']")));
        if (checkbox.isEnabled()) {
            System.out.println("Checkbox is already enabled");
        } else {
            System.out.println("Checkbox is disabled, enabling now");
            checkbox.click();
        }

        // This is dynamic so it's remove at start then it's add
        WebElement checkboxButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='checkbox-example']/button")));
        checkboxButton.click();


        // The same with the button below
        WebElement enableDisable = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='input-example']/button")));
        enableDisable.click();
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='input-example']/input")));
        input.click();
        input.sendKeys("This is my input");
        enableDisable.click();

        System.out.println("Dynamic Controls Test Successful");
    }

    @Test
    public void DynamicLoadingTestPart1() {
        WebElement dynamicLoadingTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Dynamic Loading']")));
        dynamicLoadingTest.click();

        WebElement example1 = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[starts-with(text(), 'Example 1')]")));
        example1.click();

        List<WebElement> example1Finish = driver.findElements(By.xpath("//*[@id='finish']"));
        if (!example1Finish.isEmpty()) {
            System.out.println("Element exists in DOM but it's hidden");
        } else {
            System.out.println("Element does NOT exist in DOM");
        }

        WebElement startButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(
                        "//*[@id='start']/button")));
        startButton.click();


        WebElement hello = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(
                        "//*[@id='finish']/*[text()]")));
        String helloText = hello.getText();
        if (helloText.equals("Hello World!")) {
            System.out.println("Hello world is now visible");
        }

        System.out.println("DynamicLoadingTestPart1 Successful");
    }

    @Test
    public void DynamicLoadingTestPart2() {
        WebElement dynamicLoadingTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Dynamic Loading']")));
        dynamicLoadingTest.click();

        WebElement example1 = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[starts-with(text(), 'Example 2')]")));
        example1.click();

        List<WebElement> example1Finish = driver.findElements(By.xpath("//*[@id='finish']"));
        if (!example1Finish.isEmpty()) {
            System.out.println("Element exists in DOM but it's hidden");
        } else {
            System.out.println("Element does NOT exist in DOM");
        }

        WebElement startButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(
                        "//*[@id='start']/button")));
        startButton.click();

        WebElement hello = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(
                        "//*[@id='finish']/*[text()]")));
        String helloText = hello.getText();
        if (helloText.equals("Hello World!")) {
            System.out.println("Hello world is now visible");
        }

        System.out.println("DynamicLoadingTestPart2 Successful");
    }

    @Test
    public void EntryAdTest() {
        WebElement entryAdTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Entry Ad']")));
        entryAdTest.click();

        WebElement closeAd = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='modal']//*[text()='Close']")));
        closeAd.click();

        System.out.println("EntryAdTest Successful");
    }

    @Test
    // TO DO
    public void ExitIntentTest() {
        WebElement exitIntentTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[text()='Exit Intent']")));
        exitIntentTest.click();


        WebElement outOfBounds = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath(
                        "//*[@id='ouibounce-modal']")));

        // Use Js to do this looks like magic ot me
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.display='block';", outOfBounds);

        WebElement close = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='ouibounce-modal']//*[text()='Close']")));
        close.click();

        System.out.println("ExitIntentTest Successful");
    }


    @Test
    public void FileDownloadTest() throws InterruptedException {

        // initiate a dictionary, and then populate it
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", "D:\\SeleniumDownloads");
        prefs.put("download.prompt_for_download", false);


        // Create an options object, and then tell it to replace prefs that it already has with my own
        ChromeOptions optionsDownload = new ChromeOptions();
        optionsDownload.setExperimentalOption("prefs", prefs);


        // Create a new driver since you cannot change settings on the run,
        // and give it explicit direction to start with the options I set
        WebDriver driver = new ChromeDriver(optionsDownload);

        // Go to the download page
        driver.get("https://the-internet.herokuapp.com/");
        WebElement fileDownload = driver.findElement(By.xpath(
                "//*[@id='content']//*[text()='File Download']"));
        fileDownload.click();

        List<WebElement> listOfDownloads = driver.findElements(By.xpath(
                "//*[@id='content']//*[@href]"));

        // Random 5 downloads from the list
        Random random = new Random();
        List<Integer> randomInts = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            int num = random.nextInt(listOfDownloads.size());
            randomInts.add(num);
        }


        Thread.sleep(5000);
        System.out.println("5 files to download");
        // download loop
        for (Integer index : randomInts) {
            WebElement element = listOfDownloads.get(index); // Select the element at location of the value of the int
            element.click(); // download the things
        }


        // Check if downloaded
        String downloadCheck = "D:\\SeleniumDownloads";
        File folder = new File(downloadCheck);
        File[] files = folder.listFiles();
        Thread.sleep(5000);
        if (files == null) {
            System.out.println("FileDownloadTest Failed");
        } else {
            System.out.println("FileDownloadTest Successful 5 files downloaded");
        }
        driver.quit();
    }


    @Test // Uploaded too much and got blocked
    public void FileUploadTest() {
        WebElement fileUploadTest = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//a[normalize-space()='File Upload']")));
        fileUploadTest.click();

        // Got blocked
        driver.navigate().refresh();
        WebElement upload = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='file-upload']")));

        // Select the folder to upload
        String folderUpload = "D:\\SeleniumDownloads";
        upload.sendKeys(folderUpload);


        WebElement submit = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                        "//*[@id='file-submit']")));
        submit.click();

        WebElement success = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(
                        "//*[@id='content']//*[text()='File Uploaded!']")));
        if (success != null) {
            System.out.println("FileUploadTest Successful");
        }

    }


    // I started using the helper function
    @Test
    public void FloatingMenuTest() {
        clickWhenVisible("//*[@id=\"content\"]//*[text()='Floating Menu']");

        WebElement footer = driver.findElement(
                By.xpath("//*[@id='page-footer']"));
        JavascriptExecutor scroll = (JavascriptExecutor) driver;
        scroll.executeScript("arguments[0].scrollIntoView(true);", footer);

        clickWhenVisible("//*[@id='menu']//*[text()='Home']");

        String URL = driver.getCurrentUrl();
        if (Objects.equals(URL, "https://the-internet.herokuapp.com/floating_menu#home")) {
            System.out.println("FloatingMenu Test Successful");
        } else {
            System.out.println("FloatingMenu Test Failed");
        }
    }


    @Test
    public void ForgotPasswordTest() {
        clickWhenVisible("//*[text()='Forgot Password']");
        clickWhenVisible("//*[@id='email']").sendKeys("ainurworkstuff@gmail.com");
        clickWhenVisible("//*[@id='form_submit']");

        String error = clickWhenVisible("//*[text()='Internal Server Error']").getText();
        if (error.equals("Internal Server Error")) {
            System.out.println("ForgotPasswordTest Failed Internal Server Error");
            return;
        }
        System.out.println("ForgotPasswordTest Successful");
    }


    @Test
    public void FormAuthenticationTest() {
        clickWhenVisible("//*[text()='Form Authentication']");
        clickWhenVisible("//*[@id='username']").sendKeys("tomsmith");
        clickWhenVisible("//*[@id='password']").sendKeys("SuperSecretPassword!");
        clickWhenVisible("//*[@type='submit']");

        if (Objects.equals(driver.getCurrentUrl(), "https://the-internet.herokuapp.com/secure")) {
            System.out.println("FormAuthenticationTest Successful");
        } else {
            System.out.println("FormAuthenticationTest Failed");
        }
    }


    @Test
    public void FramesNestedFramesTest() {
        clickWhenVisible("//*[text()='Frames']");
        clickWhenVisible("//*[text()='Nested Frames']");


        List<WebElement> framesBig = driver.findElements(By.xpath("//frame"));

        // loop through the 2 big frames
        for (int i = 0; i < framesBig.size(); i++) {
            String name = framesBig.get(i).getAttribute("name");
            driver.switchTo().frame(i);
            try {
                String text = driver.findElement(By.tagName("body")).getText();
                System.out.println("Text inside frame: " + text);
            } catch (Exception e) {
                // handle exception
                System.out.println("No Text inside frame: " + name);
            }

            try {
                if (!driver.findElements(By.xpath("..")).isEmpty()) {
                    framesBig.get(i).getAttribute("name");
                }
            } catch (Exception e) {
                System.out.println("Error encountered while tying to establish if frame is empty");
            }


            List<WebElement> nestedFrames = driver.findElements(By.xpath("//frame"));

            // loop through the smaller frames
            for (WebElement nested : nestedFrames) {

                // switch into the nested frame
                driver.switchTo().frame(nested);

                // now you are inside the frame’s DOM
                String text1 = driver.findElement(By.tagName("body")).getText();
                System.out.println("Text inside frame: " + text1);

                // switch back to parent or main page
                driver.switchTo().parentFrame();
            }
            // Switching back to the parent so it does not get stuck as it does not go back to parent by itself
            driver.switchTo().parentFrame();
        }
        System.out.println("FramesNestedFramesTest Successful");
    }


    @Test
    public void FramesiFrameTest() {
        clickWhenVisible("//*[@id='content']//*[text()='Frames']");
        clickWhenVisible("//*[@id='content']//*[text()='iFrame']");
        driver.switchTo().frame("mce_0_ifr");
        clickWhenVisible("//*[@id='tinymce']").clear();
        clickWhenVisible("//*[@id='tinymce']").sendKeys("This is the message");
    }


    @Test
    public void GeolocationTest() {
        clickWhenVisible("//*[@id='content']//*[text()='Geolocation']");
        clickWhenVisible("//*[@id='content']//button");

        // Get latitude and longitude so I can confirm on Google
        String latitude = clickWhenVisible("//*[@id='lat-value']").getText();
        String longitude = clickWhenVisible("//*[@id='long-value']").getText();


        // Get the same numbers from Google
        clickWhenVisible("//*[@id='map-link']//*");
        clickWhenVisible("//*[@id='yDmH0d']//*[@jsname='b3VHJd']");
        String locationGoogle = clickWhenVisible("//*[@id='QA0Szd']//h2").getText();


        // Confirm they are the same
        // transform at the same decimal for both sources
        // TestSite info
        latitude = latitude.substring(0, latitude.length() - 2);
        longitude = longitude.substring(0, longitude.length() - 2);
        System.out.println();
        String testSite = latitude + ", " + longitude;


        // Google info
        // split by comma and spaces
        String[] parts = locationGoogle.split(",\\s*");
        String latStr = parts[0];
        String lonStr = parts[1];
        // make it the same length
        latStr = latStr.substring(0, latStr.length() - 1);
        lonStr = lonStr.substring(0, lonStr.length() - 1);
        String googleSite = latStr + ", " + lonStr;

        // Compare
        if (testSite.equals(googleSite)) {
            System.out.println("Geolocation Test Successful");
        } else {
            System.out.println("Geolocation Test Failed");
        }

    }


    @Test
    public void HorizontalSliderTest() {
        clickWhenVisible("//*[@id='content']//*[text()='Horizontal Slider']");
        String numberToTransform = clickWhenVisible("//*[@id='content']//input").getAttribute("max");

        // Make the value an INT since on the DOM it's a string
        // I just pressed on suggestions
        numberToTransform = numberToTransform != null ? numberToTransform.substring(0, numberToTransform.length() - 2) : null;
        int value = 0;
        if (numberToTransform != null) {
            value = Integer.parseInt(numberToTransform);
        }

        // Go to max value
        for (int i = 0; i < value; i++) {
            driver.findElement(By.xpath("//*[@id='content']//input")).sendKeys(ARROW_RIGHT);
        }
    }


    @Test
    public void HoversTest() {
        clickWhenVisible("//*[@id='content']//*[text()='Hovers']");
        List<WebElement> ProfilesPic = driver.findElements(
                By.xpath("//*[@id='content']//img"));

        Actions action = new Actions(driver);

        for (WebElement element : ProfilesPic) {
            action.moveToElement(element).perform();
        }
    }


    @Test
    public void InfiniteScrollTest() throws InterruptedException {
        clickWhenVisible("//*[@id='content']//*[text()='Infinite Scroll']");
        Thread.sleep(4000);
        Random random = new Random();

        for (int i = random.nextInt(10); i < 20; i++) {
            Actions action = new Actions(driver);
            action.scrollByAmount(0, 300).perform();
        }
    }


    @Test
    public void InputsTest() {
        clickWhenVisible("//*[@id='content']//*[text()='Inputs']");
        clickWhenVisible("//*[@id=\"content\"]//input").sendKeys("1337");
        System.out.println("InputsTest Successful");
    }

    @Test
    public void JQueryUIMenusTest() throws InterruptedException {
        clickWhenVisible("//*[@id='content']//*[text()='JQuery UI Menus']");


        //Hover at every junction and go to the next one finally click
        Thread.sleep(2000);
        Actions actions = new Actions(driver);
        WebElement enable = driver.findElement(By.xpath("//*[@id='ui-id-3']/a"));
        actions.moveToElement(enable).perform();
        Thread.sleep(2000);
        WebElement download = driver.findElement(By.xpath("//*[@id='ui-id-4']/a"));
        actions.moveToElement(download).perform();
        Thread.sleep(2000);
        WebElement csv = driver.findElement(By.xpath("//*[@id='ui-id-6']/a"));
        actions.moveToElement(csv).click().perform();
        Thread.sleep(2000);
    }


    @Test
    public void JavaScriptAlertsTest() {
        clickWhenVisible("//*[@id='content']//*[text()='JavaScript Alerts']");

        // First Alert
        clickWhenVisible("//*[@id='content']//*[text()='Click for JS Alert']");
        Alert alert1 = driver.switchTo().alert();
        alert1.accept();
        String result = clickWhenVisible("//*[@id='result']").getText();
        System.out.println(result);

        //Second Alert
        clickWhenVisible("//*[@id='content']//*[text()='Click for JS Confirm']");
        Alert alert2 = driver.switchTo().alert();
        alert2.accept();
        String result2 = clickWhenVisible("//*[@id='result']").getText();
        System.out.println(result2);

        //Third Alert
        clickWhenVisible("//*[@id='content']//*[text()='Click for JS Prompt']");
        Alert alert3 = driver.switchTo().alert();
        alert3.sendKeys("This is the message");
        alert3.accept();
        String result3 = clickWhenVisible("//*[@id='result']").getText();
        System.out.println(result3);

        System.out.println("JavaScriptAlertsTest Successful");
    }

    @Test
    public void JavaScriptErrorTest() {

        clickWhenVisible("//*[@id='content']//*[text()='JavaScript onload event error']");

        String bodyText = driver.getPageSource();
        if (Objects.requireNonNull(bodyText).contains("This page has a JavaScript error in the onload event")) {
            System.out.println("Page loaded despite JS error.");
        }

        // get browser logs and loop them
        LogEntries logs = driver.manage().logs().get(LogType.BROWSER);
        for (LogEntry entry : logs) {
            System.out.println(entry.getLevel() + " " + entry.getMessage());
        }
    }


    @Test
    public void KeyPresses() {
        clickWhenVisible("//*[@id='content']//*[text()='Key Presses']");

        List<CharSequence> inputs = Arrays.asList(
                TAB,    // Tab key
                ENTER,  // Enter key
                "E",         // Character E
                "K",         // Character K
                "T"          // Character T
        );

        for (CharSequence input : inputs) {
            clickWhenVisible("//*[@id='target']").sendKeys(input);
        }
    }


    @Test
    public void LargeDeepDOMTest() {
        clickWhenVisible("//*[@id='content']//*[text()='Large & Deep DOM']");
        System.out.println(clickWhenVisible("//*[@id='no-siblings']").getText()+" // this is inside 20 /div");

        // I swear to God I Have no clue why it prints so many lines I tried in so many ways I give up, spent 3 hours on a print statement
        List<WebElement> elements = driver.findElements(By.xpath("//*[@id='sibling-40.1']"));
        for (WebElement element : elements) {
            System.out.println(element.getText() + " this is inside 35 divs");
            break; // stop after the first one
        }

        System.out.println(clickWhenVisible("//*[@id='large-table']/tbody/tr[10]/td[20]").getText() +" This is the value at row 10 and column 20 ");
    }


    @Test
    public void MultipleWindowsTest() throws InterruptedException {
        clickWhenVisible("//*[@id='content']//*[text()='Multiple Windows']");

        Random random = new Random();
        // To remember that selenium does not change DOM's when a new window is open you need to change it manually
        for(int i = random.nextInt(10); i<15; i++) {
            clickWhenVisible("//*[@id=\"content\"]//*[@target]");

        }

        Set<String> handles = driver.getWindowHandles();
        for(String h : handles){
            Thread.sleep(3000);
            System.out.println(h);
            driver.switchTo().window(h);
        }
    }


    @Test
    public void NestedFramesTest() {
        System.out.println("Already done up at FramesNestedFramesTest so skipped it");
    }


    @Test
    public void NotificationMessagesTest() {
        clickWhenVisible("//*[@id='content']//*[text()='Notification Messages']");

        Random random = new Random();
        for (int i = random.nextInt(10); i < 10; i++) {
            clickWhenVisible("//*[@id='content']//*[@href]");
            String notification = clickWhenVisible("//*[@id='flash']").getText();

            if (notification.contains("Action successful")) {
                System.out.println("Action performed was successful");
            } else if (notification.contains("Action unsuc")) {
                System.out.println("Action performed was unsuccessful");
            }
        }
        System.out.println("NotificationMessagesTest Successful");
    }


    @Test
    public void RedirectLink(){
        clickWhenVisible("//*[@id='content']//*[text()='Redirect Link']");
        clickWhenVisible("//*[@id='redirect']");

        Assert.assertEquals(driver.getCurrentUrl(),
                "https://the-internet.herokuapp.com/status_codes", "RedirectLink Failed");
    }


    @Test
    public void SecureFileDownloadTest(){
        System.out.println("Already done this, just a combination of 2 tests");
    }


    @Test
    public void ShadowDOMTest(){
        clickWhenVisible("//*[@id='content']//*[text()='Shadow DOM']");

        // Basic find element
        List<WebElement> shadowDOMs = driver.findElements(By.cssSelector("my-paragraph"));
        // Typecast driver a JavascriptExecutor, so basically tell selenium that this "js" will under the hood call
        // (JavascriptExecutor) driver <- this is a mega object that already has a JavascriptExecutor inside so just delete
        // everything else and use it as needed
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Loop through what is found
        for(WebElement shadow : shadowDOMs){
            // get the element inside the shadow DOM
            // return the first element you find from the argument that I am going to give you
            // argument[0] = shadow basically, it allows you to give things to search inside
            // then go into the shadowRoot of it "Go inside shadow(variable that i gave)
            // and search for a shadowRoot(javascript obligates to use this tag)"
            // querySelector means that search inside that shadowRoot for what is inside the parenthesis,
            // and it means the first "<slot>" element inside "<p>" therefore > literally means inside like any div
            // It is written like this since this is a javascript thing

            WebElement textElement = (WebElement) js.executeScript(
                    "return arguments[0].shadowRoot.querySelector('p > slot')", shadow
            );

            if(textElement != null){
                System.out.println(textElement.getText());
            }
        }
    }


    @Test
    public void ShiftingContentTest1(){
        clickWhenVisible("//*[@id='content']//*[text()='Shifting Content']");

        // Example 1 Menu elements
        clickWhenVisible("//*[@id='content']//*[contains(text(),'Example 1:')]");
        WebElement gallery = driver.findElement(By.xpath(
                "//*[@id='content']//*[text()='Gallery']"));
        Point initialLocation = gallery.getLocation();

        clickWhenVisible("//*[@id='content']/div/p[4]/a");
        WebElement gallery2 = driver.findElement(By.xpath(
                "//*[@id='content']//*[text()='Gallery']"));
        Point latestLocation = gallery2.getLocation();

        if(initialLocation != latestLocation){
            System.out.println("Gallery button moved!");
        }   else{
            System.out.println("Gallery button did not move!");
        }
    }

    @Test
    public void ShiftingContentTest2() {
        clickWhenVisible("//*[@id='content']//*[text()='Shifting Content']");

        // Example 2: Image
        clickWhenVisible("//*[@id='content']//*[contains(text(),'Example 2:')]");

        WebElement img = driver.findElement(By.xpath(
                "//*[@id='content']/div/img"));
        Point locationInitial = img.getLocation();
        String src = img.getAttribute("src");

        // Chose a random thing to test
        Random random = new Random();
        if (random.nextBoolean()) {

            clickWhenVisible("//*[@id='content']/div/p[4]/a");
            WebElement img2 = driver.findElement(By.xpath(
                    "//*[@id='content']/div/img"));
            Point locationFinal = img2.getLocation();

            if (locationInitial != locationFinal){
                System.out.println("Image did move");
            }   else {
                System.out.println("Image did not move");
            }


        } else {
            clickWhenVisible("//*[@id='content']/div/p[5]/a");
            WebElement img2 = driver.findElement(By.xpath(
                    "//*[@id='content']/div/img"));
            String src2 = img2.getAttribute("src");

            if(!Objects.equals(src, src2)){
                System.out.println("Image changed source");
            }   else {
                System.out.println("Image stayed the same");
            }
        }
    }

    @Test
    public void ShiftingContentTest3() {
        clickWhenVisible("//*[@id='content']//*[text()='Shifting Content']");

        // Example 3: List
        clickWhenVisible("//*[@id='content']//*[contains(text(),'Example 3:')]");


        // First get the text
        WebElement findText = driver.findElement(By.xpath(
                "//*[@id='content']//*[@class='large-6 columns large-centered']"));
        String initialText = findText.getText();

        // Second get the text
        driver.navigate().refresh();
        WebElement findTextAgain = driver.findElement(By.xpath(
                "//*[@id='content']//*[@class='large-6 columns large-centered']"));
        String initialTextAgain = findTextAgain.getText();

        // Compare the text

        if(!initialText.equals(initialTextAgain)){
            System.out.println("Text changed it's order");
        }else {
            System.out.println("Text did not change order");
        }





    }



    @Test
    public void SlowResources(){
        // I already wait for stuff to load by default with the function so nothing to test
        clickWhenVisible("//*[@id='content']//*[text()='Slow Resources']");
    }


    @Test
    public void SortableDataTables(){
        clickWhenVisible("//*[@id='content']//*[text()='Sortable Data Tables']");

        // Get the websites from example 1 and print them
        System.out.println("Websites from Example 1");
        List<WebElement> webSites = driver.findElements(By.xpath("//*[@id='table1']/tbody/tr[*]/td[5]"));
        for (WebElement web : webSites) {
            String webSitesString = web.getText();
            System.out.println(webSitesString);
        }

        System.out.println("Websites from Example 2");
        List<WebElement> webSites2 = driver.findElements(By.xpath("//*[@id='table2']//tbody//*[@class='web-site']"));
        for (WebElement web2 : webSites2){
            String webSiteString2 = web2.getText();
            System.out.println(webSiteString2);
        }
    }


    @Test
    public void StatusCodesTest() throws IOException {
        clickWhenVisible("//*[@id='content']//*[text()='Status Codes']");
        List<WebElement> hrefs = driver.findElements(By.xpath("//ul//*[@href]"));

        // looping through all the links
        for (int i = 0; i < hrefs.size(); i++) {
            WebElement element = hrefs.get(i);
            String linkText = element.getText();
            System.out.println(linkText);
            element.click();
            // Leaving the page so DOM restarts

            // Get the status code of the new page
            String currentUrl = driver.getCurrentUrl();
            @SuppressWarnings("deprecation") HttpURLConnection connection = (HttpURLConnection) new URL(Objects.requireNonNull(currentUrl)).openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
            int statusCode = connection.getResponseCode();
            System.out.println("Status code: " + statusCode);

            driver.navigate().back();

            // Re-find elements after back
            hrefs = driver.findElements(By.xpath("//ul//*[@href]"));
        }
    }


    @Test
    public void TyposTest(){
        clickWhenVisible("//*[@id='content']//*[text()='Typos']");

        // See if text is present on the page
        WebElement paragraph =driver.findElement(
                By.xpath("//*[@id='content']//p[2]"));
        if(paragraph.isDisplayed()){
            System.out.println("Text is present on the page");
        }

        // Check for typo
        String correctText = "Sometimes you'll see a typo, other times you won't.";
        String actualText=driver.findElement(
                By.xpath("//*[@id='content']//p[2]")).getText();


        if(!actualText.equals(correctText)){
            System.out.println("A typo is present");
            System.out.println(correctText);
            System.out.println(actualText);
        } else {
            System.out.println("A typo is not present");
        }
    }


    @Test
    public void WYSIWYGEditorTest(){
        System.out.println("Site didn't pay subscription to frame element so I can't use it lol");
    }


    @AfterMethod
    public void afterMethod() {
        driver.quit();
    }
}




