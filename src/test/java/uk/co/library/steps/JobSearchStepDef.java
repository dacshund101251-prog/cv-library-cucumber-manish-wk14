package uk.co.library.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uk.co.library.pages.HomePage;
import uk.co.library.pages.ResultPage;

public class JobSearchStepDef {
    @Given("I am on the CV-Library homepage")
    public void iAmOnTheCVLibraryHomepage() {

    }

    @When("I enter job title {string}")
    public void iEnterJobTitle(String title) {
        new HomePage().enterJobTitle(title);
    }

    @And("I enter location {string}")
    public void iEnterLocation(String location) {
        new HomePage().enterLocation(location);
    }

    @And("I select distance {string}")
    public void iSelectDistance(String distance) {
        new HomePage().selectDistance(distance);
    }

    @And("I click on More Search Options")
    public void iClickOnMoreSearchOptions() {
        new HomePage().clickOnMoreSearchOptionLink();

    }

    @And("I enter minimum salary {string}")
    public void iEnterMinimumSalary(String salaryMin) {
        new HomePage().enterMinSalary(salaryMin);
    }

    @And("I enter maximum salary {string}")
    public void iEnterMaximumSalary(String salaryMix) {
        new HomePage().enterMaxSalary(salaryMix);
    }

    @And("I select salary type {string}")
    public void iSelectSalaryType(String salaryType) {
        new HomePage().selectSalaryType(salaryType);
    }

    @And("I select job type {string}")
    public void iSelectJobType(String selectJobType) {
        new HomePage().selectJobType(selectJobType);
    }

    @And("I click on Find Jobs button")
    public void iClickOnFindJobsButton() {
        new HomePage().clickOnFindJobsButton();
    }

    @Then("I should see the result message containing {string}")
    public void iShouldSeeTheResultMessageContaining(String resultMessage) {
        new ResultPage().verifyTheResults(resultMessage);
    }

    @And("I accept all cookies")
    public void iAcceptAllCookies() {
        new HomePage().clickAcceptAllIfPresent();
    }
}
