package code.command;

import code.game.Player;

/** 认负命令：标记当前玩家投子认负。 */
public class ResignCommand implements Command {
    private final Player resignPlayer;
    private boolean resigned;

    public ResignCommand(Player resignPlayer) {
        this.resignPlayer = resignPlayer;
    }

    @Override
    public void execute() {
        resigned = true;
    }

    public boolean isResigned() { return resigned; }
    public Player getResignPlayer() { return resignPlayer; }
}
