package code.command;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

import code.game.GameMomento;
import code.game.GameReplay;
import code.game.Move;

/** 读取存档并提供回放所需的历史数据 */
public class ReviewCommand implements Command {
	private final String path;
	private boolean success;
	private Move[] history;
	private int turns;

	public ReviewCommand(String path) {
		this.path = path;
	}

	@Override
	public void execute() {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
			Object obj = ois.readObject();
			GameMomento m;
			if (obj instanceof GameReplay) {
				m = ((GameReplay) obj).getMomento();
			} else {
				m = (GameMomento) obj;
			}
			this.history = m.getMoveHistory();
			this.turns = m.getTurns();
			success = true;
		} catch (Exception e) {
			success = false;
			System.out.println("Review load failed: " + e.getMessage());
		}
	}

	public boolean isSuccess() { return success; }
	public Move[] getHistory() { return history; }
	public int getTurns() { return turns; }
}
