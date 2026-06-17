package StepDefination;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TestCase3 {
	@When("Enter Valid UserName and Invalid Password in Edit Box")
    public void enter_valid_user_name_and_invalid_password_in_edit_box() {
		   TestCase1.driver.findElement(By.id("username")).sendKeys("student");
	        TestCase1.driver.findElement(By.id("password")).sendKeys("incorrectPassword");
	}

	@Then("Error Message displayed for Invalid Password")
	public void error_message_displayed_for_invalid_password() throws Exception {
		Thread.sleep(5000);

		 String actualMsg = TestCase1.driver.findElement(By.id("error")).getText();
		System.out.println("Error Message: " + actualMsg);

		Assert.assertEquals("Your password is invalid!", actualMsg);

		System.out.println("Correct Msg Displayed");

		TestCase1.driver.quit();

	}
}
