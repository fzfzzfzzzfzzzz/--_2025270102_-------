package code.uiComponent;

import code.game.Game;
public final class ConsoleScreenFactory {

	private ConsoleScreenFactory() {}

	public static ConsoleScreen create(Game game, int gameType) {
		if (game == null) throw new IllegalArgumentException("game cannot be null");
		BoardView boardView = new BoardView(game);
		StatusBar statusBar = new StatusBar(game);
		HelpPanel helpPanel = new HelpPanel(gameType);
		return new ConsoleScreen(boardView, statusBar, helpPanel);
	}
}
