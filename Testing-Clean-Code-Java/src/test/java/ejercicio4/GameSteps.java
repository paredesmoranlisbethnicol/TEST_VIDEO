package ejercicio4;

import ejercicio3.Computer;
import ejercicio3.Game;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

public class GameSteps {

    private Game game;

    @Mock
    private Computer computer;

    private ByteArrayOutputStream output;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @Given("el usuario elige {string}")
    public void elUsuarioElige(String userChoice) {
        Scanner scanner = new Scanner(userChoice + "\nQuit");
        game = new Game(scanner, computer);
    }

    @And("la computadora elige {string}")
    public void laComputadoraElige(String computerChoice) {
        if (computerChoice.equals("rock")) {
            when(computer.choose()).thenReturn(0);
        }

        if (computerChoice.equals("paper")) {
            when(computer.choose()).thenReturn(1);
        }

        if (computerChoice.equals("scissors")) {
            when(computer.choose()).thenReturn(2);
        }
    }

    @When("ellos juegan")
    public void ellosJuegan() {
        game.play();
    }

    @Then("el usuario gana")
    public void elUsuarioGana() {
        assertTrue(output.toString().contains("wins:1"));
    }

    @Then("el usuario pierde")
    public void elUsuarioPierde() {
        assertTrue(output.toString().contains("loses:1"));
    }

    @Then("el usuario empata")
    public void elUsuarioEmpata() {
        assertTrue(output.toString().contains("ties:1"));
    }
}
