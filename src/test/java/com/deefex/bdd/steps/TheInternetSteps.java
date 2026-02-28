package com.deefex.bdd.steps;

import com.deefex.bdd.pages.TheInternetDynamicLoadingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class TheInternetSteps {
    private final TheInternetDynamicLoadingPage dynamicLoadingPage;

    public TheInternetSteps(TheInternetDynamicLoadingPage dynamicLoadingPage) {
        this.dynamicLoadingPage = dynamicLoadingPage;
    }

    @Given("I open the dynamic loading page at {string}")
    public void iOpenTheDynamicLoadingPageAt(String url) {
        dynamicLoadingPage.open(url);
    }

    @When("I start dynamic loading")
    public void iStartDynamicLoading() {
        dynamicLoadingPage.startLoading();
    }

    @Then("I should eventually see the text {string}")
    public void iShouldEventuallySeeTheText(String expectedText) {
        Assertions.assertEquals(expectedText, dynamicLoadingPage.getLoadedText());
    }
}
