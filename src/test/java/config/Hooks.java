package config;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setup() throws Exception {
        DriverConfig.initializeDriver();
    }

    @After
    public void tearDown() {
        DriverConfig.closeDriver();
    }
}

