package testdetails;

import org.testng.annotations.Test;

import envDetails.FacebookEnvDetails;
import pagedetails.Facebooklogin;

public class Facebooktest extends FacebookEnvDetails { 



	    @Test(priority = 1)
	    public void loginfacebook() throws InterruptedException {

	        Facebooklogin ob = new Facebooklogin(driver);

	        ob.setvalues("abhi1@gmail.com","abhi123@3");

	        ob.loginbutton();
	        
	    }
	    @Test(priority = 2)
	    public void forgotpassord() {
	    	Facebooklogin ob = new Facebooklogin(driver);
	    	ob.forgotbtn();
	    	
	    }
	    @Test(priority = 3)
	    public void createacount() {
	    	Facebooklogin ob = new Facebooklogin(driver);
	    	ob.createbtn();
	    }
	}
	