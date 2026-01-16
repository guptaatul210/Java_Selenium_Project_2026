Feature: Google Search

  As a user
  I want to search for a keyword on Google
  So that I can see relevant search results

  @ui
  Scenario: Search for a keyword on Google
    Given user open the browser
    And Navigate to URL
    When user enters search keyword "Automation testing"
    And user clicks on the search button
    Then user should see search results related to "Automation testing"
