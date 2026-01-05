package code.consoleCommand;
import code.game.GameContext;

public class DefaultCommandRegistryFactory {

    public static CommandRegistry create(GameContext ctx) {
        CommandRegistry registry = new CommandRegistry();

        registry.register(new HelpConsoleCommand(registry));
        registry.register(new ShowHelpConsoleCommand());
        registry.register(new HideHelpConsoleCommand());
        registry.register(new MoveConsoleCommand());
        registry.register(new UndoConsoleCommand());
        registry.register(new PassConsoleCommand());
        registry.register(new SaveConsoleCommand());
        registry.register(new SaveReplayConsoleCommand());
        registry.register(new LoadConsoleCommand());
        registry.register(new ReviewConsoleCommand());
        registry.register(new ResignConsoleCommand());
        registry.register(new RestartConsoleCommand());
        registry.register(new ExitConsoleCommand());

        return registry;
    }
}
