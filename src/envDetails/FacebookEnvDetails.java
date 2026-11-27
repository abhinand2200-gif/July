package envDetails;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;

public class FacebookEnvDetails {
   
	   public WebDriver driver;

	    String url = "https://www.facebook.com/";

	    @BeforeClass
	    public void preprocessor() {

	        driver = new ChromeDriver();

	        driver.get(url);

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    }
	    @BeforeMethod
	    public void urlsetup() {
	    	driver.get(url);
	    }
}

	    @AfterClass
	    public void postprocessor() throws InterruptedException {
	   // 	Thread.sleep(3000);
	        driver.quit();
	    }
	}

