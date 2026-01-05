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

                GameContext ctx = new GameContext(
                    game, choice, boardSize,
                    history, null, in
            );

                ConsoleScreen screen = ConsoleScreenFactory.create(ctx, choice);
                ctx.setScreen(screen);

            // 账户管理器（本地文件路径）
            code.user.AccountManager accMgr = new code.user.AccountManager("save/accounts.dat");
            ctx.setAccountManager(accMgr);

            // 登录/注册流程：Black(0) 和 White(1)
            String[] names = new String[] { "Black", "White" };
            code.user.UserAccount[] accounts = new code.user.UserAccount[2];

            for (int i = 0; i < 2; i++) {
                String side = (i == 0 ? "Black" : "White");
                System.out.println(side + " player: choose [login/register/guest/ai]");
                String action = in.nextLine().trim().toLowerCase();
                switch (action) {
                    case "login": {
                        System.out.print("username: ");
                        String u = in.nextLine().trim();
                        System.out.print("password: ");
                        String p = in.nextLine().trim();
                        code.user.UserAccount acc = accMgr.login(u, p);
                        if (acc == null) {
                            System.out.println("Login failed. Using guest.");
                            accounts[i] = null;
                            names[i] = side;
                        } else {
                            accounts[i] = acc;
                            names[i] = acc.getUsername();
                        }
                        break;
                    }
                    case "register": {
                        System.out.print("new username: ");
                        String u = in.nextLine().trim();
                        System.out.print("new password: ");
                        String p = in.nextLine().trim();
                        code.user.UserAccount acc = accMgr.register(u, p);
                        if (acc == null) {
                            System.out.println("Register failed (username exists). Using guest.");
                            accounts[i] = null;
                            names[i] = side;
                        } else {
                            accounts[i] = acc;
                            names[i] = acc.getUsername();
                        }
                        break;
                    }
                    case "ai": {
                        accounts[i] = null;
                        names[i] = "AI";
                        System.out.print("AI level (1=random, 2=greedy): ");
                        int level = 1;
                        try { level = Integer.parseInt(in.nextLine().trim()); } catch (Exception ignore) {}
                        if (level != 1 && level != 2) level = 1;
                        ctx.setAiLevel(i, level);
                        break;
                    }
                    default: {
                        accounts[i] = null;
                        names[i] = side; // 游客默认侧名
                        ctx.setAiLevel(i, 0);
                        break;
                    }
                }
            }

            // 应用玩家显示名
            Player[] players = ctx.getPlayers();
            players[0].setName(names[0]);
            players[1].setName(names[1]);
            ctx.setAccounts(accounts[0], accounts[1]);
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