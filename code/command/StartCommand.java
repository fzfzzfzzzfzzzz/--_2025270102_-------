package code.command;

import java.util.Scanner;

import code.game.*;
import code.uiComponent.*;
import code.consoleCommand.CommandRegistry;
import code.consoleCommand.DefaultCommandRegistryFactory;


public class StartCommand implements Command {
    @Override
    public void execute() {
        Scanner in = new Scanner(System.in);
        while (true) {
            int choice = chooseGame(in);
            if (choice == -1) break;

            int boardSize = chooseBoardSize(in, choice);
            Game game = GameFactory.createGame(choice, boardSize);
            GameHistory history = new GameHistory();
            ConsoleScreen screen = ConsoleScreenFactory.create(game, choice);

            GameContext ctx = new GameContext(
                    game, choice, boardSize,
                    history, screen, in
            );
            CommandRegistry registry = DefaultCommandRegistryFactory.create(ctx);
            GameSession session = new GameSession(ctx, registry);

            boolean exitRequested = session.run();
            if (exitRequested) {
                break;
            }
        }

        System.out.println("Bye.");
    }

    private int chooseGame(Scanner in) {
        System.out.println("Select game: 1) Gomoku  2) Go  3) Reversi  (or type exit)");
        String line = in.nextLine().trim();
        if (line.equalsIgnoreCase("exit")) return -1;
        int choice = 1;
        try {
            choice = Integer.parseInt(line);
        } catch (Exception e) {
            System.out.println("Invalid input, default to Gomoku.");
        }
        if (choice != 1 && choice != 2 && choice != 3) {
            System.out.println("Invalid choice, default to Gomoku.");
            choice = 1;
        }
        return choice;
    }

    private int chooseBoardSize(Scanner in, int choice) {
        String prompt;
        int defaultSize;
        int min;
        int max;

        switch (choice) {
            case 2:
                prompt = "Enter board size (recommended 19 for Go): ";
                defaultSize = 19;
                min = 8;
                max = 19;
                break;

            case 3:
                prompt = "Enter board size (even number, recommended 8 for Reversi): ";
                defaultSize = 8;
                min = 4;
                max = 20;
                break;

            default:
                prompt = "Enter board size (e.g., 15 for Gomoku): ";
                defaultSize = 15;
                min = 8;
                max = 19;
                break;
        }

        System.out.println(prompt);
        int size = defaultSize;
        String line = in.nextLine().trim();
        try {
            size = Integer.parseInt(line);
        } catch (Exception e) {
            System.out.println("Invalid input, using default size.");
        }

        if (size < min || size > max) {
            System.out.println("Size out of range, using default size.");
            size = defaultSize;
        }

        if (choice == 3 && size % 2 != 0) {
            System.out.println("Not even number, using default size");
            size = defaultSize;
        }
        return size;
    }
}