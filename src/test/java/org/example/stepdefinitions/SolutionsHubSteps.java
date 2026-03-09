package org.example.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class SolutionsHubSteps {

    private WebDriver driver;

    private void startBrowser() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");

            driver = new ChromeDriver(options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
    }

    @Given("the user opens the SolutionsHub homepage")
    public void openHomepage() {
        startBrowser();
        driver.get("https://solutionshub.epam.com/");
    }

    @Given("the user opens the {string} page")
    public void openAnyPage(String url) {
        startBrowser();
        driver.get(url);
    }

    @Then("the homepage should be displayed")
    public void verifyHomepageDisplayed() {
        String currentUrl = driver.getCurrentUrl().toLowerCase();
        assertTrue("Homepage URL is incorrect: " + currentUrl,
                currentUrl.contains("solutionshub.epam.com"));
    }

    @Then("the page should open successfully")
    public void verifyPageOpenedSuccessfully() {
        String currentUrl = driver.getCurrentUrl().toLowerCase();
        assertTrue("Page did not open correctly: " + currentUrl,
                currentUrl.contains("solutionshub.epam.com"));
    }

    @Then("the {string} tab should be visible")
    public void verifyTabVisible(String tabName) {
        List<WebElement> tabs = driver.findElements(
                By.xpath("//a[contains(normalize-space(),'" + tabName + "')]")
        );
        assertFalse("Tab is not visible: " + tabName, tabs.isEmpty());
        assertTrue("Tab is displayed but not visible: " + tabName, tabs.get(0).isDisplayed());
    }

    @When("the user clicks the {string} tab")
    public void clickTab(String tabName) {
        WebElement tab = driver.findElement(
                By.xpath("//a[contains(normalize-space(),'" + tabName + "')]")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", tab);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);
    }

    @Then("the page for {string} should be displayed")
    public void verifyPageByTabName(String tabName) {
        String currentUrl = driver.getCurrentUrl().toLowerCase();

        switch (tabName.toLowerCase()) {
            case "solutions":
                assertTrue("Expected Solutions page, but got: " + currentUrl,
                        currentUrl.contains("catalog") || currentUrl.contains("solution"));
                break;
            case "blog":
                assertTrue("Expected Blog page, but got: " + currentUrl,
                        currentUrl.contains("blog"));
                break;
            case "about":
                assertTrue("Expected About page, but got: " + currentUrl,
                        currentUrl.contains("about"));
                break;
            case "assets":
                assertTrue("Expected Assets page, but got: " + currentUrl,
                        currentUrl.contains("assets"));
                break;
            case "guides":
                assertTrue("Expected Guides page, but got: " + currentUrl,
                        currentUrl.contains("guides"));
                break;
            default:
                throw new IllegalArgumentException("Unknown tab name: " + tabName);
        }
    }

    @Then("the page title should not be empty")
    public void verifyPageTitleNotEmpty() {
        String title = driver.getTitle();
        assertTrue("Page title is empty.", title != null && !title.trim().isEmpty());
    }

    @Then("the header navigation should be visible")
    public void verifyHeaderNavigationVisible() {
        List<WebElement> navLinks = driver.findElements(
                By.xpath("//a[contains(normalize-space(),'Solutions') or " +
                        "contains(normalize-space(),'Assets') or " +
                        "contains(normalize-space(),'Guides') or " +
                        "contains(normalize-space(),'Blog') or " +
                        "contains(normalize-space(),'About')]")
        );
        assertFalse("Header navigation links are not visible.", navLinks.isEmpty());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}