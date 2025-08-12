Feature: To validate the flipkart functionality

Background:
Given Launch the browser and enter url
@smoke
Scenario:To validate search functionality
 When Enter text in the Search field
 Then Search result should get displayed
 And Take screenshot 
 And Apply filter to the result
 Then select first result
 Then click on add to cart 
 Then click on place order 
 And Take screenshot and close browser 
 
 @tc002 @smoke
 Scenario Outline:To test the search functionality with different values
 When Enter "<text>" in the Search field with multiple values
 Then Search result should be displayed for multiple values
 Then Verify the result for multiple values
 And Take the screenshot and close the browser for multiple values
 
 Examples:
|text|
|Mobiles|
|Tshirt|
|Tv|
|Bottles|

@tc003 @smoke
Scenario: To test the search functionality with multiple values using DataTable
  When I enter the following values in the Search field: and take screenshot
    | Mobiles |
    | Tshirt  |
    | Tv      |
    | Bottles |
  Then Search result should be displayed for each value
  Then Verify the result for each value
  And close the browser after each value


