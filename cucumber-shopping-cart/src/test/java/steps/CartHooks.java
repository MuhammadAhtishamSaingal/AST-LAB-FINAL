
package steps;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class CartHooks {

    private final World world;

    public CartHooks(World world) {
        this.world = world;
    }

    @Before
    public void beforeScenario() {
        world.reset();
        System.out.println("HOOK: Fresh cart created");
    }

    @AfterStep
    public void afterEachStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log(
                "FAILED STEP: Scenario - " + scenario.getName()
            );
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        System.out.println(
            "HOOK: Scenario finished - " + scenario.getName()
        );

        world.cleanup();
    }
}
