package code.consoleCommand;
import code.game.GameContext;

public interface ConsoleCommand {
    String name();          
    String help();           

    void execute(String[] args, GameContext ctx);
}
