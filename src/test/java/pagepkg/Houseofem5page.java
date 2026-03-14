package pagepkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Houseofem5page {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
	WebElement login;
	@FindBy(id="CustomerEmail")
	WebElement mail;
	@FindBy(id="CustomerPassword")
	WebElement pass;
	@FindBy(xpath="//*[@id=\"customer_login\"]/div/div[3]/input")
	WebElement loginbutton;
	@FindBy(xpath="//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]/span")
	WebElement collection;
	@FindBy(xpath="//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[1]/div/div/div/a")
	WebElement Firstelement;
	@FindBy(xpath="//*[@id=\"GNIp_g0Z0O/themes/prestige/main__0__liquid-729d032e-799f-daa3-3fc6-b28178cdf662\"]/div/div[2]/div/div[2]/div/div/div[1]/div/button")
	WebElement sortby;
	@FindBy(xpath="//*[@id=\"sort-option-3\"]/button")
	WebElement thirdoption;

	@FindBy(xpath="//*[@id=\"sort-option-1\"]/button")
	WebElement newarrival;
	@FindBy(xpath="//*[@id=\"8237572587574\"]/div[1]/div[2]/div/div/a")
	WebElement product;
	@FindBy(xpath="//*[@id=\"AddToCartText\"]")
	WebElement addtocart;
	@FindBy(xpath="//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[3]/div/div[12]/div/a/img")
	WebElement yearly;
	@FindBy(xpath="//*[@id=\"AddToCartText\"]")
	WebElement cart;
	
	
	
	
   public Houseofem5page(WebDriver driver) {
	   this.driver=driver;
	   PageFactory.initElements(driver,this);
			   
   }
   public void Titleverification() {
	   String Expectedtitle="Best Body Perfume Brand for Men and Women Online in India – House of EM5";
	   String actualtitle=driver.getTitle();
	   Assert.assertEquals(actualtitle, Expectedtitle);
   }
   
   public void loginbuttonclick() {
	   login.click();
   }
   
	   public void setValues(String email,String password) {
			mail.sendKeys(email);
			pass.sendKeys(password);
			loginbutton.click();
		}
	   
	   
   
   public void currenturl() {
	   String expectedurl="https://www.houseofem5.com/account?analytics_trace_id=7286a4e4-7314-4c6b-8283-08c7d36978e4";
	   String currenturl=driver.getCurrentUrl();
	   Assert.assertEquals(currenturl,expectedurl);
   }
   public void mousehover() {
	   Actions act=new Actions (driver);
	   act.moveToElement(collection).perform();
	   Firstelement.click();
	   
	   
   }
   public void sortby() {
	   sortby.click();
   }
	   
	   public void thirdoption() {
	   Select Dropdown=new Select(thirdoption);
	   Dropdown.selectByVisibleText("Price decending");
	        newarrival.click();
			Actions act=new Actions(driver);
			act.moveToElement(product).perform();
			addtocart.click();
		}
	public void yearly() throws IOException {
			driver.navigate().back();
			Actions act=new Actions(driver);
			act.moveToElement(collection).perform();
		    yearly.click();
		    cart.click();
		    File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(screenshot, new File("C:/Users/sneha/eclipse-workspace/Houseofem5.com/Screenshot/screenshot.png"));
		

	   
	   
	  
	   
   }
	

}
