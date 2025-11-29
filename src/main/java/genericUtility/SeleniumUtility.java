package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

/**
 * This is a Utility Class which has functionalities present in java library
 * @author Veena 
 * @version 03.11.2025
 */

public class SeleniumUtility 
{
	/**
	 * This is a generic method to access a web application 
	 * @param driver
	 * @param0 url
	 */
public void accessApplication(WebDriver driver, String url)
{
	driver.get(url);
}

/**
 * This is a generic method to Maximize the browser
 * @param driver
 */

public void maximizeWindow(WebDriver driver)
{
	driver.manage().window().maximize();
}
/**
* This is a generic method to provide implicit wait
* @param driver
* @param maxTime
*/
 
public void implicitWait(WebDriver driver, int maxTime)
{
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
}
/**
 * This is a generic method to close browser
 * @param driver
 */

public void closeBrowser(WebDriver driver)
{
	driver.quit();
}

///////////*********HANDLING DROPDOWN***********/////////

/**
 * This is a generic method to SELECT AN OPTION IN dropdown by its index
 * @param dropdownElement
 * @parm index
 */

public void selectOptionByIndex(WebElement  dropdownElement, int index)
{
	Select sel = new Select(dropdownElement);
	sel.selectByIndex(index);
}
/**
 * This is a generic method to SELECT AN OPTION IN dropdown by its value attribute
 * @param dropdownElement
 * @parm value
 */

public void selectOptionByValue(WebElement  dropdownElement, String value)
{
	Select sel = new Select(dropdownElement);
	sel.selectByValue(value);
}

/**
 * This is a generic method to SELECT AN OPTION IN dropdown by its visibleText
 * @param dropdownElement
 * @param VisibleText
 */

public void selectOptionByVisibleText1(WebElement  dropdownElement, String VisibleText)
{
	Select sel = new Select(dropdownElement);
	sel.selectByVisibleText(VisibleText);
}

///////****MOUSEACTIONS******//////

/**
 * This is a generic method to PERFORM mouse hovering action on webElement
 * @param driver
 * @param element
 */

public void mouseHoveringOperation(WebDriver driver, WebElement  element)
{
	Actions act = new Actions(driver);
	act.moveToElement(element).perform();
}

/**
 * This is a generic method to PERFORM mouse right click action on webElement
 * @param driver
 * @param element
 */

public void rightClickOperation(WebDriver driver, WebElement  element)
{
	Actions act = new Actions(driver);
	act.contextClick(element).perform();
}


/**
* This is a generic method to PERFORM mouse double click action on webElement
* @param driver
* @param element
*/

public void doubleClickOperation(WebDriver driver, WebElement  element)
{
	Actions act = new Actions(driver);
	act.doubleClick(element).perform();
}

///////*****HANDLEINGALERT*****////

/**
* This is a generic method to accept alert pop-up
* @param driver
*/

public void accepttAlert(WebDriver driver)
{
	driver.switchTo().alert().accept();
}

/**
* This is a generic method to dismiss alert pop-up
* @param driver
*/

public void dismisstAlert(WebDriver driver)
{
	driver.switchTo().alert().dismiss();
	
}

////////*****HANDLINGFRAMES******//////

/**
* This is a generic method to SWITCH TO A FRAME using frame index
* @param driver
* @param frameIndex
*/

public void switchToFrameUsingFrameIndex(WebDriver driver, int frameIndex)
{
	driver.switchTo().frame(frameIndex);
	
}

///////*****TAKING WEBPAGE SCREENSHOT*******///////

/**
* This is a generic method to take webpage screenshot
* @param driver
* @param screenshotName
 * @return 
* @return
* @throws IOException
*/

public String getWebPageScreenshot(WebDriver driver,String screenshotName)throws IOException
{
	TakesScreenshot ts =(TakesScreenshot)driver;
	File source =ts.getScreenshotAs(OutputType.FILE);
	File destination = new File(".\\Screenshot\\"+screenshotName+".png");
	Files.copy(source, destination);
	return destination.getAbsolutePath();
	
}

}