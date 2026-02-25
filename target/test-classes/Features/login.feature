Feature: Login validation on The Internet app
  To validate login behavior on a real UI
  As a fresher learning BDD
  I want to test success and failure login cases
 
  Rule: User can login only with valid credentials
    Scenario: Successful login with correct username and password
      Given valid username is "tomsmith" and valid password is "SuperSecretPassword!"
      When I login with username "tomsmith" and password "SuperSecretPassword!"
      Then login status should be "SUCCESS"
      And login message should be "You logged into a secure area!"
 
  Rule: User gets proper error messages for invalid inputs
    Scenario Outline: Invalid login attempts
      Given valid username is "tomsmith" and valid password is "SuperSecretPassword!"
      When I login with username "<username>" and password "<password>"
      Then login status should be "<status>"
      And login message should be "<message>"
 
      Examples:
        | username | password              | status | message                    |
        |          | SuperSecretPassword!  | FAIL   | Your username is invalid!  |
        | tomsmith |                       | FAIL   | Your password is invalid!  |
        | tomsmith | wrong123              | FAIL   | Your password is invalid!  |
        | admin    | SuperSecretPassword!  | FAIL   | Your username is invalid!  |
 