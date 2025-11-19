Feature: Validate Personal Details

Background:
When User navigates to the website
And enters <orangeUsername> and <orangePassword>
Then user is successfully logged in
When user clicks on MyInfo Button
Then user is on Personal Details Page

Scenario Outline: Valid Personal Details
When user is on homePage