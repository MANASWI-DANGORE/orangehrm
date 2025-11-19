Feature: OrangeHRM Login Page

Scenario Outline: Valid User Login
When User navigates to the website
And enters <orangeUsername> and <orangePassword>
Then user is successfully logged in

Examples:
|orangeUsername|orangePassword|
|"Admin"|"admin123"|


Scenario Outline: Invalid User Login
When User navigates to the website
And enters <orangeUsername> and <orangePassword>
Then user gets an error message

Examples:
|orangeUsername|orangePassword|
|"Manaswi"|"shamit"|
|"Shamit"|"manaswi"|

