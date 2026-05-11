package web.service;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestStemGameFunctional {

	private WebDriver driver;
	private WebDriverWait wait;

	@Before
	public void setUp() {
		System.out.println("Starting Chrome browser...");

		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, 5);

		System.out.println("Chrome browser started successfully.");
	}

	@After
	public void closeBrowser() {
		System.out.println("Closing Chrome browser...");

		if (driver != null) {
			driver.quit();
			System.out.println("Chrome browser closed successfully.");
		} else {
			System.out.println("Browser was not started.");
		}
	}

	@Test
	public void testSuccessfulLoginPageFlow() {
		System.out.println("Running testSuccessfulLoginPageFlow...");

		driver.get("http://localhost:8080/login");

		driver.findElement(By.id("username")).sendKeys("ahsan");
		driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
		driver.findElement(By.id("dob")).sendKeys("2000-01-01");
		driver.findElement(By.id("login-submit")).click();

		wait.until(d -> d.getCurrentUrl().contains("/q1"));

		System.out.println("Current URL: " + driver.getCurrentUrl());
		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));

		System.out.println("Passed: Successful login redirected user to Q1 page.");
	}

	@Test
	public void testInvalidLoginShowsErrorMessage() {
		System.out.println("Running testInvalidLoginShowsErrorMessage...");

		driver.get("http://localhost:8080/login");

		driver.findElement(By.id("username")).sendKeys("wrong");
		driver.findElement(By.id("passwd")).sendKeys("wrong");
		driver.findElement(By.id("login-submit")).click();

		wait.until(d -> d.getPageSource().contains("Incorrect credentials."));

		System.out.println("Current URL: " + driver.getCurrentUrl());
		Assert.assertTrue(driver.getPageSource().contains("Incorrect credentials."));

		System.out.println("Passed: Invalid login showed error message.");
	}

	@Test
	public void testQ1CorrectAnswerMovesToQ2() {
		System.out.println("Running testQ1CorrectAnswerMovesToQ2...");

		driver.get("http://localhost:8080/q1");

		driver.findElement(By.id("number1")).sendKeys("1");
		driver.findElement(By.id("number2")).sendKeys("2");
		driver.findElement(By.id("result")).sendKeys("3");
		driver.findElement(By.id("q1-submit")).click();

		wait.until(d -> d.getCurrentUrl().contains("/q2"));

		System.out.println("Current URL: " + driver.getCurrentUrl());
		Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));

		System.out.println("Passed: Correct Q1 answer redirected user to Q2 page.");
	}

	@Test
	public void testQ1WrongAnswerShowsErrorMessage() {
		System.out.println("Running testQ1WrongAnswerShowsErrorMessage...");

		driver.get("http://localhost:8080/q1");

		driver.findElement(By.id("number1")).sendKeys("1");
		driver.findElement(By.id("number2")).sendKeys("2");
		driver.findElement(By.id("result")).sendKeys("5");
		driver.findElement(By.id("q1-submit")).click();

		wait.until(d -> d.getPageSource().contains("Wrong answer, try again."));

		System.out.println("Current URL: " + driver.getCurrentUrl());
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer, try again."));

		System.out.println("Passed: Wrong Q1 answer showed error message.");
	}

	@Test
	public void testFullGameFlow() {
		System.out.println("Running testFullGameFlow...");

		driver.get("http://localhost:8080/login");

		driver.findElement(By.id("username")).sendKeys("ahsan");
		driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
		driver.findElement(By.id("dob")).sendKeys("2000-01-01");
		driver.findElement(By.id("login-submit")).click();

		wait.until(d -> d.getCurrentUrl().contains("/q1"));
		System.out.println("Login completed. URL: " + driver.getCurrentUrl());

		driver.findElement(By.id("number1")).sendKeys("1");
		driver.findElement(By.id("number2")).sendKeys("2");
		driver.findElement(By.id("result")).sendKeys("3");
		driver.findElement(By.id("q1-submit")).click();

		wait.until(d -> d.getCurrentUrl().contains("/q2"));
		System.out.println("Q1 completed. URL: " + driver.getCurrentUrl());

		driver.findElement(By.id("number1")).sendKeys("5");
		driver.findElement(By.id("number2")).sendKeys("2");
		driver.findElement(By.id("result")).sendKeys("3");
		driver.findElement(By.id("q2-submit")).click();

		wait.until(d -> d.getCurrentUrl().contains("/q3"));
		System.out.println("Q2 completed. URL: " + driver.getCurrentUrl());

		driver.findElement(By.id("number1")).sendKeys("3");
		driver.findElement(By.id("number2")).sendKeys("4");
		driver.findElement(By.id("result")).sendKeys("12");
		driver.findElement(By.id("q3-submit")).click();

		wait.until(d -> d.getCurrentUrl().contains("/complete"));
		System.out.println("Q3 completed. URL: " + driver.getCurrentUrl());

		Assert.assertTrue(driver.getCurrentUrl().contains("/complete"));
		Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));

		System.out.println("Passed: Full game flow completed successfully.");
	}
}