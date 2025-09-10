@Language
  Feature: Language function
    Scenario: Language
      Given Grants user permission to access the site
      And   The user clicks the release button
      And   The user presses the Baku button
      And   Click the settings button
      And   Click the language button
      Then  The language is chosen according to the request