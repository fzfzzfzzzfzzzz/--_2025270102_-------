package code.command;

import java.util.Scanner;

import code.game.*;
import code.uiComponent.*;
import code.consoleCommand.CommandRegistry;
import code.consoleCommand.DefaultCommandRegistryFactory;
import code.game.GameFactory;


public class StartCommand implements Command {
    @Override
    public void execute() {
        Scanner in = new Scanner(System.in);
        while (true) {
            int choice = chooseGame(in);
            if (choice == -1) break;

            int boardSize = chooseBoardSize(in);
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
        System.out.println("Select game: 1) Gomoku  2) Go  (or type exit)");
        String line = in.nextLine().trim();
        if (line.equalsIgnoreCase("exit")) return -1;
        int choice = 1;
        try {
            choice = Integer.parseInt(line);
        } catch (Exception e) {
            System.out.println("Invalid input, default to Gomoku.");
        }
        if (choice != 1 && choice != 2) {
            System.out.println("Invalid choice, default to Gomoku.");
            choice = 1;
        }
        return choice;
    }

    private int chooseBoardSize(Scanner in) {
        System.out.println("Enter board size (e.g., 15 for Gomoku, 19 for Go): ");
        int size = 15;
        String line = in.nextLine().trim();
        try {
            size = Integer.parseInt(line);
        } catch (Exception e) {
            System.out.println("Invalid input, default to 15.");
        }
        if (size < 8 || size > 19) {
            System.out.println("Size out of range (8-19), default to 15.");
            size = 15;
        }
        return size;
    }
}