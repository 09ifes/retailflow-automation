package common;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {

    private static final Logger LOG = LoggerFactory.getLogger(Hooks.class);

    @Before(order = 0)
    public void logStart(Scenario scenario) {
        LOG.info("Starting '{}' {}", scenario.getName(), scenario.getSourceTagNames());
    }

    @After(order = 0)
    public void logOutcome(Scenario scenario) {
        LOG.info("Finished '{}' with status {}", scenario.getName(), scenario.getStatus());
    }
}
