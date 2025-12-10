package code.consoleCommand;
import java.util.*;

public class CommandRegistry {
    private final Map<String, ConsoleCommand> commands = new HashMap<>();

    public void register(ConsoleCommand command) {
        commands.put(command.name(), command);
    }

    public ConsoleCommand find(String name) {
        return commands.get(name);
    }

    public Collection<ConsoleCommand> allCommands() {
        return commands.values();
    }
}
