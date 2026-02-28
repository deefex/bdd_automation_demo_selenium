package com.deefex.bdd.steps;

import com.deefex.bdd.pages.ParaBankLoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class ParaBankSteps {
    private final ParaBankLoginPage paraBankLoginPage;

    public ParaBankSteps(ParaBankLoginPage paraBankLoginPage) {
        this.paraBankLoginPage = paraBankLoginPage;
    }

    @Given("I am on the ParaBank login page")
    public void iAmOnTheParaBankLoginPage() {
        paraBankLoginPage.open();
    }

    @When("I log in to ParaBank with username {string} and password {string}")
    public void iLogInToParaBankWithUsernameAndPassword(String username, String password) {
        paraBankLoginPage.login(username, password);
    }

    @Then("I should see the accounts overview page")
    public void iShouldSeeTheAccountsOverviewPage() {
        Assertions.assertTrue(paraBankLoginPage.isOnAccountsOverview(), "Expected to land on accounts overview page.");
    }
}
