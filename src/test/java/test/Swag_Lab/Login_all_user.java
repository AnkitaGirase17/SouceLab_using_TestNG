package test.Swag_Lab;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Login_all_user  {
	ChromeDriver driver;
	
	@BeforeMethod
	 void launch()
	{
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	
//	7.	Verify that after entering a valid username and password 
//	and clicking the Login button, the user is navigated to the Home page.
//	4.	Verify that the Username field accepts input. 
//	5.	Verify that the Password field accepts input. 


	@Test
	 void login_standard_user()
	{
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		System.out.println("Home page url:"+driver.getCurrentUrl()); 
	}
	

//	3.	Verify that an error message is displayed when the user 
//	is locked out (locked_out_user). 
	
	@Test
	 void login_locked_out_user()
	{
		driver.findElement(By.name("user-name")).sendKeys("locked_out_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		String er=driver.findElement(By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]/h3")).getText();
		System.out.println(er);
		System.out.println("Home page url:"+driver.getCurrentUrl()); 
		driver.close();
	}
	
	
	@Test
	 void login_problem_user()
	{
		driver.findElement(By.name("user-name")).sendKeys("problem_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		System.out.println("Home page url:"+driver.getCurrentUrl()); 
		driver.close();
	}
	
	@Test
	 void login_performance_glitch_user()
	{
		driver.findElement(By.name("user-name")).sendKeys("performance_glitch_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		System.out.println("Home page url:"+driver.getCurrentUrl()); 
		driver.close();
	}
	
	
	@Test
	public void login_error_user()
	{
		driver.findElement(By.name("user-name")).sendKeys("error_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		System.out.println("Home page url:"+driver.getCurrentUrl()); 
		driver.close();
		
	}
	
	@Test
	 void login_visual_user()
	{
		driver.findElement(By.name("user-name")).sendKeys("visual_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		System.out.println("Home page url:"+driver.getCurrentUrl()); 
		driver.close();
	}
	
//	1.	Verify that an error message is displayed
//	when the Username field is empty. 
	
	void null_username()
	{
		driver.findElement(By.name("user-name"));
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		String er=driver.findElement(By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]/h3")).getText();
		System.out.println(er);
	}
	
//	2.	Verify that an error message is displayed 
//	when the Password field is empty. 
	void null_passsword()
	{
		driver.findElement(By.name("user-name")).sendKeys("visual_user");
		driver.findElement(By.name("password"));
		driver.findElement(By.id("login-button")).click();
		String er=driver.findElement(By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]/h3")).getText();
		System.out.println(er);
		
	}

	
	
}
