package pagedetails;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Facebooklogin {
	 WebDriver driver;
	@FindBy(name="email")
	WebElement username;
	@FindBy(name="pass")
	WebElement password;
	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div")
	WebElement login;
	
	
	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[4]/div/a/div/div[1]/div/span/span")
	WebElement forgotpassword;

	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[5]/div/a/div")
	WebElement createaccount;
	
	public Facebooklogin (WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);	

	}
	public void setvalues(String UN,String PSWD) throws InterruptedException {
		username.click();
		username.sendKeys(UN);
		Thread.sleep(2000);
		password.clear();
		password.sendKeys(PSWD);
		Thread.sleep(2000);
		
		
	}
	public void loginbutton() {
		login.click();
	}
		
		public void forgotbtn() {
		    forgotpassword.click();
		    
		    
		}

		public void createbtn() {
		    createaccount.click();
		}
	
	
	
	

}
