Feature: Dynamic content feedback
  To avoid flaky waits in UI automation
  As an engineer writing robust Selenium tests
  I want to verify dynamic content appears after loading

  Scenario: Revealing dynamically loaded content
    Given I open the dynamic loading page at "https://the-internet.herokuapp.com/dynamic_loading/1"
    When I start dynamic loading
    Then I should eventually see the text "Hello World!"
