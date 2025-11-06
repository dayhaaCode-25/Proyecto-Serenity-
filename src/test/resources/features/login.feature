Feature: Login functionality

  Scenario: Successful login
    Given I have valid credentials  
    When I login with username "standard_user" and password "secret_sauce"
    Then I should see the products page
