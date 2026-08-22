package ejercicio4;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/ejercicio4/juego.feature",
        glue = "ejercicio4"
)
public class RunCucumberTest {
}
