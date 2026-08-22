package ejercicio3;

import java.util.Scanner;

public class Game {

    private Scanner input = new Scanner(System.in);
    private Computer computer = new Computer();

    public Game() {
    }

    public Game(Scanner input, Computer computer) {
        this.input = input;
        this.computer = computer;
    }

    public void play() {
        printGameRules();

        ScoreBoard scoreBoard = new ScoreBoard();
        String choice = input.nextLine().toUpperCase();

        while (!choice.equals("QUIT")) {
            GameOption userChoice = getUserChoice(choice);

            while (userChoice == null) {
                System.out.println("Entrada incorrecta. Intente nuevamente.");
                choice = input.nextLine().toUpperCase();
                userChoice = getUserChoice(choice);
            }

            GameOption computerChoice = getComputerChoice();
            completeGame(scoreBoard, userChoice, computerChoice);
            printResults(scoreBoard);

            choice = input.nextLine().toUpperCase();
        }
    }

    private GameOption getUserChoice(String choice) {
        try {
            return GameOption.valueOf(choice);
        } catch (Exception e) {
            return null;
        }
    }

    private GameOption getComputerChoice() {
        int option = computer.choose();
        GameOption computerChoice;

        if (option == 0) {
            computerChoice = GameOption.ROCK;
        } else if (option == 1) {
            computerChoice = GameOption.PAPER;
        } else {
            computerChoice = GameOption.SCISSORS;
        }

        System.out.println("Computer chose " + computerChoice.toString().toLowerCase());
        return computerChoice;
    }

    private void completeGame(ScoreBoard scoreBoard, GameOption userChoice,
                              GameOption computerChoice) {
        if (userChoice == computerChoice) {
            scoreBoard.incrementTies();
            return;
        }

        if (userChoice == GameOption.ROCK && computerChoice == GameOption.SCISSORS) {
            scoreBoard.incrementWins();
            return;
        }

        if (userChoice == GameOption.SCISSORS && computerChoice == GameOption.PAPER) {
            scoreBoard.incrementWins();
            return;
        }

        if (userChoice == GameOption.PAPER && computerChoice == GameOption.ROCK) {
            scoreBoard.incrementWins();
            return;
        }

        scoreBoard.incrementLosses();
    }

    private void printResults(ScoreBoard scoreBoard) {
        System.out.println("wins:" + scoreBoard.getWins());
        System.out.println("loses:" + scoreBoard.getLosses());
        System.out.println("ties:" + scoreBoard.getTies());
    }

    private void printGameRules() {
        System.out.println("Let's play Rock, Paper, Scissors!");
    }
}
