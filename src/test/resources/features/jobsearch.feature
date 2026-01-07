Feature: Job Search on CV-Library UK
  As a job seeker
  I want to search for jobs using different criteria
  So that I can view relevant job search results

  @smoke
  Scenario Outline: Verify job search results using different data
  sets
    Given I am on the CV-Library homepage
    And I accept all cookies
    When I enter job title "<jobTitle>"
    And I enter location "<location>"
    And I select distance "<distance>"
    And I click on More Search Options
    And I enter minimum salary "<salaryMin>"
    And I enter maximum salary "<salaryMax>"
    And I select salary type "<salaryType>"
    And I select job type "<jobType>"

    And I click on Find Jobs button
    Then I should see the result message containing "<result>"

    Examples:
      | jobTitle           | location   | distance | salaryMin | salaryMax | salaryType | jobType   | result                                         |
      | Tester             | Harrow     | 5 miles  | 30000     | 500000    | Per annum  | Permanent | Permanent Tester jobs in Harrow                |
      | Software Tester    | London     | 10 miles | 35000     | 60000     | Per annum  | Permanent | Permanent Software Tester jobs in London       |
      | QA Engineer        | Manchester | 15 miles | 40000     | 65000     | Per annum  | Permanent | Permanent Qa Engineer jobs in Manchester       |
      | Automation Tester  | Birmingham | 25 miles | 45000     | 70000     | Per annum  | Contract  | Contract Automation Tester jobs in Birmingham  |
      | Test Analyst       | Leeds      | 35 miles | 30000     | 55000     | Per annum  | Permanent | Permanent Test Analyst jobs in Leeds           |
      | QA Tester          | Glasgow    | 50 miles | 28000     | 52000     | Per annum  | Temporary | Temporary Qa Tester jobs in Glasgow            |
      | Performance Tester | Edinburgh  | 75 miles | 50000     | 90000     | Per annum  | Permanent | Permanent Performance Tester jobs in Edinburgh |