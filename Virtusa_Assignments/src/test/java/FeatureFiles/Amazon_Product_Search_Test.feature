Feature: Amazon product search

  Scenario: Search for laptop and capture search results
    Given user is on "amazon_url" home page
    And user searches for laptop
    Then user extracts and prints the search results in console