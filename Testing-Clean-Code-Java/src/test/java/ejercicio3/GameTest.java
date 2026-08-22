package ejercicio3;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class GameTest {

    @Mock
    private Computer computer;

    private ByteArrayOutputStream output;

    @Before
    public void setUp() {
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
    }

    @Test
    public void elegirRockLeGanaAScissors() {
        Scanner scanner = new Scanner("Rock\nQuit");
        Game game = new Game(scanner, computer);
        when(computer.choose()).thenReturn(2);

        game.play();

        assertTrue(output.toString().contains("Computer chose scissors"));
        assertTrue(output.toString().contains("wins:1"));
    }

    @Test
    public void elegirScissorsLeGanaAPaper() {
        Scanner scanner = new Scanner("Scissors\nQuit");
        Game game = new Game(scanner, computer);
        when(computer.choose()).thenReturn(1);

        game.play();

        assertTrue(output.toString().contains("Computer chose paper"));
        assertTrue(output.toString().contains("wins:1"));
    }

    @Test
    public void elegirPaperLeGanaARock() {
        Scanner scanner = new Scanner("Paper\nQuit");
        Game game = new Game(scanner, computer);
        when(computer.choose()).thenReturn(0);

        game.play();

        assertTrue(output.toString().contains("Computer chose rock"));
        assertTrue(output.toString().contains("wins:1"));
    }

    @Test
    public void elegirLaMismaOpcionProduceEmpate() {
        Scanner scanner = new Scanner("Rock\nQuit");
        Game game = new Game(scanner, computer);
        when(computer.choose()).thenReturn(0);

        game.play();

        assertTrue(output.toString().contains("ties:1"));
    }

    @Test
    public void elegirRockPierdeContraPaper() {
        Scanner scanner = new Scanner("Rock\nQuit");
        Game game = new Game(scanner, computer);
        when(computer.choose()).thenReturn(1);

        game.play();

        assertTrue(output.toString().contains("loses:1"));
    }
}
