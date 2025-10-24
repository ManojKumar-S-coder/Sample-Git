package com.omrbranch.baseclass;

	import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
	import java.time.Duration;
import java.time.Month;
import java.util.ArrayList;
	import java.util.List;
import java.util.Properties;
import java.util.Set;

	import org.apache.commons.io.FileUtils;
	import org.openqa.selenium.Alert;
	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	//import org.openqa.selenium.WebDriver.Navigation;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;


	public class BaseClass {
		
		public static WebDriver driver;
		WebElement element;
		Alert alert;
		Select select;
		JavascriptExecutor js;
		TakesScreenshot screenshot;
		Actions actions;
		WebDriverWait wait;
		Robot robot;
		
		public void selectDate(WebElement dateField, String date) {
			// Date format from Feature file: dd/MM/yyyy
			String[] parts = date.split("-");
			String year = parts[0];
			String monthName = getMonthName(Integer.parseInt(parts[1]));
			String day = parts[2];
			// Open calendar
			dateField.click();
			// Navigate until month-year match
			while (true) {
				String currentMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
				String currentYear = driver.findElement(By.className("ui-datepicker-year")).getText();

				if (currentMonth.equals(monthName) && currentYear.equals(year)) {
					break;
				}
				driver.findElement(By.xpath("//a[@title='Next']")).click();
			}
			// Click the date
			String dayXpath = "//table[@class='ui-datepicker-calendar']//a[text()='" + day + "']";
			driver.findElement(By.xpath(dayXpath)).click();
		}

		private String getMonthName(int monthNumber) {
			return Month.of(monthNumber).name().substring(0, 1) + Month.of(monthNumber).name().substring(1).toLowerCase();
		}

		
		//defaultContent
		public void defaultContent() {
			driver.switchTo().defaultContent();
		}
		
		public static String getPropertyFileValue(String key) throws FileNotFoundException, IOException {
			Properties properties=new Properties();
			properties.load(new FileInputStream(getProjectPath()+"\\config\\Config.properties"));
			Object object = properties.get(key);
			String value=(String) object;
			return value;
		}
		
		public static void browserLaunch(String browserType) {
			switch (browserType) {
			case "CHROME":
				driver=new ChromeDriver();
				break;
			case "FIREFOX":
				driver=new FirefoxDriver();
				break;
			case "EDGE":
				driver=new EdgeDriver();
				break;
			case "SAFARI":
				driver=new SafariDriver();
				break;
				
			default:
				break;
				
			}
			
		}
		public void enterKey() throws AWTException {
			robot=new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);			
		}
		
		
		public static String getProjectPath() {
			String path=System.getProperty("user.dir");
			return path;	
		}
		
		public byte[] screenshot() {
		TakesScreenshot screenshot =(TakesScreenshot) driver;
		byte[] screenshotAs =screenshot.getScreenshotAs(OutputType.BYTES);
		return screenshotAs;
		}
		
		//1. Launch Browser using ChromeDriver
	
		
		//2. Firefox Browser
		public void firefoxBrowser() {
			driver = new FirefoxDriver();
		}
		
		//3. Edge Browser
		public void edgeBrowser() {
			driver = new EdgeDriver();
		}
		
		//4.Enter URL
		public static void enterUrl(String url) {
			driver.get(url);  // input -> String
		}
		
		//5. maximize window
		public static void maximizeWindow() {
			driver.manage().window().maximize();
		}
		
		//6. Insert value in textbox
		
		public void elementsendKeys(WebElement element, String data) {
			visibilityOfElement(element);
			if(elementIsDisplayed(element)&&elementIsEnabled(element)) {
				element.sendKeys(data);  // input -> WebElement, string 
			}
		}
		
		//7. code to click button
		public void elementClick(WebElement element) {
			visibilityOfElement(element);
			if(elementIsDisplayed(element)&&elementIsEnabled(element)) {
				element.click();
			}
		}
		
		//8. Alert Accept
		public void alertAccept() {
			driver.switchTo().alert();
			alert.accept();
		}
		
		//9. Alert Dismiss
		public void alertDismiss() {
			driver.switchTo().alert();
			alert.dismiss();
		}
		
		//10. Get Text from Webpage
		public String elementGetText(WebElement element) {
			visibilityOfElement(element);
			String text = null;
			if(elementIsDisplayed(element)) {
				text = element.getText();   // input -> WebElement
			}
			return text;					   // output -> String
		}
		
		//11. Inserted Value from Textbox -> 99%
		public String elementGetDomPropertyValue(WebElement element) {
			visibilityOfElement(element);
			String domProperty = null;
			if(elementIsDisplayed(element)&&elementIsEnabled(element)) {
				domProperty = element.getDomProperty("value");
			}
			return domProperty;
		}
		
		//11.1 Inserted Value from Textbox -> 1%
		public String elementGetDomPropertyValue(WebElement element, String attributename) {
			visibilityOfElement(element);
			String domProperty = null;
			if(elementIsDisplayed(element)&&elementIsEnabled(element)) {
				domProperty = element.getDomProperty(attributename);
			}
			return domProperty;
		}
		
		//12. Close window
		public void closeWindow() {
			driver.close();
		}
		
		//12. Close Browser
			public static void closeBrowser() {
				driver.close();
			}

		
		//12.1 Quit Window
		public void quitWindow() {
			driver.quit();
		}
		
		//13. get Title
		public String getTitle() {
			String title = driver.getTitle();
			return title;
		}
		
		//14. Get the Entered Url
		public String getCurrentUrl(String string) {
			String currentUrl = driver.getCurrentUrl();
			return currentUrl;
		}
		
		//15. select dropdown by text
		public void dropDownByText(WebElement element, String text) {
			visibilityOfElement(element);
			if(elementIsDisplayed(element)) {
				select = new Select(element);
				select.selectByVisibleText(text);
			}
		}
		
		//15.1 select dropdown by Contains Visible Text
		public void dropDownByContainsVisibleText(WebElement element, String text) {
			visibilityOfElement(element);
			if(elementIsDisplayed(element)) {
				select = new Select(element);
				select.selectByVisibleText(text);
			}
		}
		
		//16.select dropdown by attribute/value
		public void dropDownByValue(WebElement element, String value) {
			visibilityOfElement(element);
			if(elementIsDisplayed(element)) {
				select = new Select(element);
				select.selectByValue(value);
			}
		}
		
		//17. select dropdown by index
		public void dropDownByIndex(WebElement element, int index) {
			visibilityOfElement(element);
			if(elementIsDisplayed(element)) {
				select = new Select(element);
				select.selectByIndex(index);
			}
		}
		
		//18. insert value in textbox by javascipt
		public void elementSendKeysJS(WebElement element , String data) {
			js = (JavascriptExecutor) driver;
			visibilityOfElement(element);
			if(elementIsDisplayed(element)&&elementIsEnabled(element)) {
				js.executeScript("arguments[0].setAttribute('value','"+ data+"')", element);
			}
		}
		
		//19.click button by javascript
		public void elementClickJS(WebElement element) {
			js = (JavascriptExecutor) driver;
			visibilityOfElement(element);
			if(elementIsDisplayed(element)&&elementIsEnabled(element)) {
				js.executeScript("arguments[0].click()", element);
			}
		}
		
		//20. Switch To Child Window
		public void switchChildWindow() {
			String parWindow = driver.getWindowHandle(); // par window
			Set<String> allWindows = driver.getWindowHandles(); // par , child --> Set
			for (String eachWindow : allWindows) {
				if (!parWindow.equals(eachWindow)) {
					driver.switchTo().window(eachWindow);
					break;
				}
			}
		}
		
		//21. Frame By Index
		public void frameByIndex(int index) {
			driver.switchTo().frame(index);
		}
		
		//22. Frame by FrameId/name
		public void frameByIdOrName(String attributevalue) {
			driver.switchTo().frame(attributevalue);
		}
		
		//23. frame by WebElement
		public void frameByWebElement(WebElement element) {
			visibilityOfElement(element);
			if(elementIsDisplayed(element)) {
				driver.switchTo().frame(element);
			}
		}
		
		//24.Locator By Id
		public WebElement findLocatorById(String attributeValue) {
			WebElement element = driver.findElement(By.id(attributeValue));
			return element;
		}
		
		//24.1 Locator By Id Explicit Wait
			public WebElement findLocatorByIdExplicitly(String attributeValue) {
				wait = new WebDriverWait(driver, Duration.ofSeconds(60));
				WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(attributeValue)));
				return element;
			}
			
			
			//25.1 Locator By Name Explicit Wait
			public WebElement findLocatorByNameExplicitly(String attributeValue) {
				wait = new WebDriverWait(driver, Duration.ofSeconds(60));
				WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(attributeValue)));
				return element;
			}
			
			
			//26.1 Locator By Class Explicit Wait
			public WebElement findLocatorByClassExplicitly(String attributeValue) {
				wait = new WebDriverWait(driver, Duration.ofSeconds(60));
				WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(attributeValue)));
				return element;
			}
			
			
			//27.1 Locator by xpath Explicit Wait
			public WebElement findLocatorByXpathExplicitly(String exp) {
				wait = new WebDriverWait(driver, Duration.ofSeconds(60));
				WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(exp)));
				return element;
			}

		
		//25. Locator by Name
		public WebElement findLocatorByName(String attributeValue) {
			WebElement element = driver.findElement(By.name(attributeValue));
			return element;
		}
		
		//26. Locator by Class
		public WebElement findLocatorByClassName(String attributeValue) {
			WebElement element = driver.findElement(By.className(attributeValue));
			return element;
		}
		
		//27. Locator by xpath
		public WebElement findLocatorByXpath(String exp) {
			WebElement element = driver.findElement(By.xpath(exp));
			return element;
		}
		
		//28.  Get all options
		public List<String> getAllOptions(WebElement element) {
			visibilityOfElement(element);
			List<String> allOptionsText = new ArrayList<>();
			if(elementIsDisplayed(element)) {
				select = new Select(element);
//				List<String> allOptionsText = new ArrayList<>();
				List<WebElement> options = select.getOptions();
				for (WebElement webElement : options) {
					String text = webElement.getText();
					allOptionsText.add(text);
				}
			}
			return allOptionsText;
		}

		//29. Get all options as Value
		public List<String> getAllOptionsValue(WebElement element) {
			visibilityOfElement(element);
			List<String> allOptionsValue = new ArrayList<String>();
			if(elementIsDisplayed(element)) {
				select = new Select(element);
//				List<StringallOptionsValue = new ArrayList<>();
				List<WebElement> options = select.getOptions();
				for (WebElement webElement : options) {
					String value = webElement.getDomProperty("value");
					allOptionsValue.add(value);
				}
			}
			return allOptionsValue;
		}
		
		//30. Get first selected option in dropdown as text
		public String getFirstSelectedOption(WebElement element) {
			visibilityOfElement(element);
			String text = null;
			if(elementIsDisplayed(element)) {
				select = new Select(element);
				WebElement firstSelectedOption = select.getFirstSelectedOption();
				text = firstSelectedOption.getText();
			}
			return text;
		}
		
		//31. verify dropdown is multi select
		public boolean dropDownIsMultiselect(WebElement element) {
			visibilityOfElement(element);
			boolean multiple = false;
			if(elementIsDisplayed(element)) {
				select = new Select(element);
				multiple = select.isMultiple();
			}
			return multiple;
		}
		
		//32. Implict Wait
		public void implicitWait() {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		}
		
		//32.1 Implicit wait with seconds 
		public void implicitWait(int secs) {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secs));
		}
		
		//33. visibility of Element
		public void visibilityOfElement(WebElement element){
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(element));
			
		}
		
		//35. is Displayed
		public boolean elementIsDisplayed(WebElement element) {
			visibilityOfElement(element);
			boolean displayed = element.isDisplayed();
			return displayed;
		}
		
		//36. is Enabled
		public boolean elementIsEnabled(WebElement element) {
			visibilityOfElement(element);
					boolean enabled = false;
			if(element.isDisplayed()) {
				enabled = element.isEnabled();
			}
			return enabled;
		}
		
		//37. is Selected
			public boolean elementIsSelected(WebElement element) {
				visibilityOfElement(element);
				boolean selected = false;
				if(element.isDisplayed()) {
					selected = element.isSelected();
				}
				return selected;
			}
		
			
		//41. deselect All selected options
			public void deselectAllOptions(WebElement element) {
				visibilityOfElement(element);
				if(elementIsDisplayed(element)) {
					select = new Select(element);
					select.deselectAll();
				}
			}
			
		//41.1 deselect by Index
			public void deselectByIndex(WebElement element, int index) {
				visibilityOfElement(element);
				if(elementIsDisplayed(element)) {
					select = new Select(element);
					select.deselectByIndex(index);
				}
			}
			
		//41.2 deselect by Value
		public void deselectByValue(WebElement element, String attributevalue) {
			visibilityOfElement(element);
			if(elementIsDisplayed(element)) {
				select = new Select(element);
				select.deselectByValue(attributevalue);
			}
		}
		
		//41.3 deselect by Text
			public void deselectByText(WebElement element, String text) {
				visibilityOfElement(element);
				if(elementIsDisplayed(element)) {
					select = new Select(element);
					select.deselectByVisibleText(text);
				}
			}
			
		//41.4 deselect by Contains Visible Text
//		public void deselectByContainsVisibleText(WebElement element, String text) {
//			visibilityOfElement(element);
//			if(elementIsDisplayed(element)) {
//				select = new Select(element);
//				select.deselectByVisibleText(text);
//			}
//		}
		
		//42. Clear value in textbox
		public void elementClearValue(WebElement element) {
			element.clear();
		}
		
		//43. Takes Screenshot from driver
		public void screenshot(String fileName, WebElement element) throws IOException {
			File screenshotAs = element.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screenshotAs, new File(
					"C:\\Users\\aravi\\eclipse-workspace\\Selenium\\BaseClass1\\image\\" + fileName + ".png"));
		}
		
		//44 Takes Screenshot from element
		public void screenshot(String fileName) throws IOException {
			screenshot = (TakesScreenshot) driver;
			File screenshotAs = screenshot.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screenshotAs, new File(
					"D:\\Automation\\eclipse-workspace\\Maven\\BaseClass\\Image\\" + fileName + ".png"));
		}
		
		//45. MouseOver Action
		public void elementMouseOverAction(WebElement element) {
			actions = new Actions (driver);
			visibilityOfElement(element);
			if(elementIsDisplayed(element)) {
				actions.moveToElement(element).perform();
			}
		}
		
		//46. DragAndDrop
		public void dragAndDrop(WebElement source, WebElement dest) {
			visibilityOfElement(dest);
			visibilityOfElement(source);
			if (elementIsDisplayed(dest) && elementIsDisplayed(source)) {
				actions = new Actions(driver);
				actions.dragAndDrop(source, dest).perform();
			}
		}
		
		//47. RightClick
		public void elementRightClickAction(WebElement element) {
			actions = new Actions(driver);
			visibilityOfElement(element);
			if(elementIsDisplayed(element)) {
				actions.contextClick(element).perform();
			}
		}
		
		//48. DoubleClick
		public void elementDoubleClickAction(WebElement element) {
			actions = new Actions(driver);
			visibilityOfElement(element);
			if(elementIsDisplayed(element)) {
				actions.doubleClick(element).perform();
			}
		}
		
		//49. insert value in textbox and Enter
		public void elementSendKeysEnter(WebElement element, String data) {
			visibilityOfElement(element);

			if (elementIsDisplayed(element) && elementIsEnabled(element)) {
				element.sendKeys(data, Keys.ENTER);
			}
		}
		
		//50. Navigation
		//50.1 navigate to
		public void navigateTo(String url) {
			driver.navigate().to(url);;
		}
		
		//50.2 Navigate back
		public void navigateBack() {
			driver.navigate().back();
		}
		
		//50.3 Navigate forward
		public void navigateForward() {
			driver.navigate().forward();
		}
		
		//50.4 Navigate Refresh
		public void navigateRefresh() {
			driver.navigate().refresh();
		}
		
		//51. Scroll Down/Up
		public void scroll(WebElement element) {
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView()", element);

		}
		
			
		
		
		//56. Thread.sleep
		public void sleep() throws InterruptedException{
			Thread.sleep(4000);
		}
		
		//57. Thread.sleep with user defined timining in seconds
		public void sleep(int seconds) throws InterruptedException {
			Thread.sleep(Duration.ofSeconds(seconds));
		}

}
