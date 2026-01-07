package uk.co.library.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import uk.co.library.utility.Utility;

public class HomePage extends Utility {
    //==========================Locators=================================//
    @FindBy(id = "keywords")
    WebElement jobTitle;

    @FindBy(id = "location")
    WebElement location;

    @FindBy(id = "distance")
    WebElement distanceDropDown;

    @FindBy(xpath = "//button[@id='toggle-hp-search']")
    WebElement moreSearchOptionsLink;

    @FindBy(id = "salarymin")
    WebElement salaryMin;

    @FindBy(id = "salarymax")
    WebElement salaryMax;

    @FindBy(id = "salarytype")
    WebElement salaryTypeDropDown;

    @FindBy(id = "tempperm")
    WebElement jobTypeDropDown;

    @FindBy(id = "hp-search-btn")
    WebElement findJobsBtn;

    @FindBy(xpath = "//button[normalize-space()='Accept All']")
    WebElement acceptAllCookiesBtn;


    //===================================Methods=================================//

    public void enterJobTitle(String CVJobTitle) {
        sendTextToElement(jobTitle, CVJobTitle);
    }

    /**
     * Click Accept all popup if present
     */
    public void clickAcceptAllIfPresent() {

        clickOnElement(acceptAllCookiesBtn);
    }

    public void enterLocation(String loc) {
        sendTextToElement(location, loc);
    }

    public void selectDistance(String distance) {
        selectByVisibleTextFromDropDown(distanceDropDown, distance);
    }

    public void clickOnMoreSearchOptionLink() {
        clickOnElement(moreSearchOptionsLink);
    }

    public void enterMinSalary(String minSalary) {
        sendTextToElement(salaryMin, minSalary);
    }

    public void enterMaxSalary(String maxSalary) {
        sendTextToElement(salaryMax, maxSalary);
    }

    public void selectSalaryType(String sType) {
        selectByVisibleTextFromDropDown(salaryTypeDropDown, sType);
    }

    public void selectJobType(String jobType) {
        selectByVisibleTextFromDropDown(jobTypeDropDown, jobType);
    }

    public void clickOnFindJobsButton() {
        clickOnElement(findJobsBtn);
    }
}
