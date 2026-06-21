Feature: TestPractice Automation Form Submission

Scenario: Verify user can fill and submit the automation practice form

```
Given User launches the browser
And User navigates to the TestPractice Automation page
When User enters name as "Devansh Bajpai"
And User enters email as "devansh@test.com"
And User enters phone number as "9876543210"
And User enters address as "Bhubaneswar, Odisha"
And User selects gender as "Male"

Then Form should be submitted successfully

