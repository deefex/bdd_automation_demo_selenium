package com.deefex.bdd.hooks;

import com.deefex.bdd.config.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp() {
        context.startSession();
    }

    @After
    public void tearDown() {
        context.stopSession();
    }
}
