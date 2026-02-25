package steps;
 
import io.cucumber.java.en.*;
import static org.testng.Assert.*;
 
/**
* Step definitions for:
*
* Feature: Login validation on The Internet app
* - SUCCESS when username == "tomsmith" and password == "SuperSecretPassword!"
* - FAIL with proper message otherwise
*
* This class is intentionally independent of Selenium/web UI; it models the business rules
* so you can later plug in real UI calls if needed.
*/
public class Loginsteps {
 
    // "Valid" credentials defined in the Given step (so you can reuse with different values if needed)
    private String validUsername;
    private String validPassword;
 
    // Captured from the When step and asserted in the Then/And steps
    private String lastStatus;   // "SUCCESS" or "FAIL"
    private String lastMessage;  // Expected message per the feature
    
   
 
    @Given("valid username is {string} and valid password is {string}")
    public void valid_username_is_and_valid_password_is(String username, String password) {
        this.validUsername = username;
        this.validPassword = password;
        // Reset any previous outcome
        this.lastStatus = null;
        this.lastMessage = null;
    }
 
    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        // Normalize nulls (in case empty cells are passed as null by some runners)
        String u = username == null ? "" : username;
        String p = password == null ? "" : password;
 
        // Business rules (mimic "The Internet" app semantics):
        // - Wrong username -> "Your username is invalid!"
        // - Correct username but wrong/blank password -> "Your password is invalid!"
        // - Both correct -> success message
        if (!u.equals(validUsername)) {
            lastStatus = "FAIL";
            lastMessage = "Your username is invalid!";
            return;
        }
 
        if (!p.equals(validPassword)) {
            lastStatus = "FAIL";
            lastMessage = "Your password is invalid!";
            return;
        }
 
        lastStatus = "SUCCESS";
        lastMessage = "You logged into a secure area!";
    }
 
    @Then("login status should be {string}")
    public void login_status_should_be(String expectedStatus) {
        assertNotNull(lastStatus, "Login status was not set. Did the When step run?");
        assertEquals(
            lastStatus,
            expectedStatus,
            "Login status did not match expected value."
        );
    }
 
    @Then("login message should be {string}")
    public void login_message_should_be(String expectedMessage) {
        assertNotNull(lastMessage, "Login message was not set. Did the When step run?");
        assertEquals(
            lastMessage,
            expectedMessage,
            "Login message did not match expected value."
        );
    }
}