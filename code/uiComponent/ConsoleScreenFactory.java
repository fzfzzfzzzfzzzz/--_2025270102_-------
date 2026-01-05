package code.uiComponent;

import code.game.GameContext;
public final class ConsoleScreenFactory {

	private ConsoleScreenFactory() {}

	public static ConsoleScreen create(GameContext ctx, int gameType) {
		if (ctx == null) throw new IllegalArgumentException("ctx cannot be null");
		BoardView boardView = new BoardView(ctx.getGame());
		StatusBar statusBar = new StatusBar(ctx);
		HelpPanel helpPanel = new HelpPanel(gameType);
		return new ConsoleScreen(boardView, statusBar, helpPanel);
	}
}
