package StepDefination;

import org.junit.Assert;
import org.openqa.selenium.By;
import io.cucumber.java.en.*;

public class TestCase2 {
	@When("Enter Invalid UserName and Valid Password in Edit Box")
	public void enter_invalid_user_name_and_valid_password_in_edit_box() {
    
        TestCase1.driver.findElement(By.id("username")).sendKeys("incorrectname");
        TestCase1.driver.findElement(By.id("password")).sendKeys("Password123");
    }


@Then("Error Message displayed for Invalid Username")
public void error_message_displayed_for_invalid_username() throws Exception {
	Thread.sleep(5000);
	
    String actualMsg = TestCase1.driver.findElement(By.id("error")).getText();

    System.out.println("Actual Error Message: " + actualMsg);

    Assert.assertEquals("Your username is invalid!", actualMsg);

    System.out.println("Correct Msg Displayed");
    
    TestCase1.driver.quit();
}

}
