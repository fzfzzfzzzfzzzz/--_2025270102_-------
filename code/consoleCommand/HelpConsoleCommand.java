package code.consoleCommand;

import code.game.GameContext;

public class HelpConsoleCommand implements ConsoleCommand {
    private final CommandRegistry registry;

    public HelpConsoleCommand(CommandRegistry registry) {
        this.registry = registry;
    }

    @Override
    public String name() { return "help"; }

    @Override
    public String help() { return "help [cmd] - 列出所有指令或查看单条指令帮助"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        if (args.length == 1) {
            String target = args[0].toLowerCase();
            ConsoleCommand cmd = registry.find(target);
            if (cmd == null) {
                System.out.println("Unknown command: " + target);
            } else {
                System.out.println(cmd.name() + ": " + cmd.help());
            }
            return;
        }

        if (args.length == 0) {
            System.out.println("Available commands:");
            for (ConsoleCommand cmd : registry.allCommands()) {
                System.out.println("  " + cmd.name() + " - " + cmd.help());
            }
            return;
        }

        System.out.println("Usage: help [command]");
    }
}
