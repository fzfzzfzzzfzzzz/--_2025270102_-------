package code.consoleCommand;

import code.command.ReviewCommand;
import code.game.*;
import code.board.Board;
import code.chess.Stone;

import java.util.Locale;

public class ReviewConsoleCommand implements ConsoleCommand {
	@Override
	public String name() { return "review"; }

	@Override
	public String help() { return "review <path> - 进入回放模式，逐步重现玩家步骤"; }

	@Override
	public void execute(String[] args, GameContext ctx) {
		if (args.length != 1) {
			System.out.println("Usage: review <path>");
			return;
		}

		String path = args[0];
		ReviewCommand rc = new ReviewCommand(path);
		rc.execute();
		if (!rc.isSuccess() || rc.getHistory() == null) {
			System.out.println("Failed to load review data.");
			return;
		}

		Move[] history = rc.getHistory();
		int moveCount = rc.getTurns();

		// 创建一个全新游戏作为回放目标
		Game replayGame = GameFactory.createGame(ctx.getGameChoice(), ctx.getBoardSize());
		Board board = replayGame.getBoard();

		// 清空棋盘
		int size = board.getSize();
		for (int x = 0; x < size; x++) {
			for (int y = 0; y < size; y++) {
				board.getCell(x, y).setChess(Stone.EMPTY);
			}
		}

		// 将上下文切换到回放游戏以便渲染
		// 注意：这会更新屏幕中的引用与提示
		ctx.restartGame(); // 重置到新游戏与屏幕
		// 但 restartGame() 创建了新的游戏，与我们本地 replayGame 不同；为一致，使用新创建的游戏
		replayGame = ctx.getGame();
		board = replayGame.getBoard();

		int replayIndex = 0;
		ctx.getScreen().render();
		System.out.println("Replay mode started. Type 'next' to step, 'exit' to leave.");

		while (replayIndex < moveCount) {
			System.out.print("[replay] next/exit> ");
			String line = ctx.getIn().nextLine().trim().toLowerCase(Locale.ROOT);
			if (line.isEmpty()) continue;
			if (line.equals("exit")) {
				System.out.println("Replay exited.");
				return;
			}
			if (!line.equals("next")) {
				System.out.println("Type 'next' for next step or 'exit' to leave.");
				continue;
			}

			Move mv = history[replayIndex];
			if (mv == null) {
				replayIndex++;
				continue;
			}

			// 执行该步：对不同游戏，使用规则落子以尽量重现原始效果
			try {
				boolean ok = replayGame.makeMove(mv.getPlayer(), mv.getX(), mv.getY());
				if (!ok) {
					// 若规则拒绝（例如 Reversi 初始四子缺失导致无翻转），尝试直接放置棋子确保展示
					if (board.isValidMove(mv.getX(), mv.getY())) {
						board.placeChess(mv.getX(), mv.getY(), mv.getPlayer().getChess());
					} else {
						System.out.println("Step " + (replayIndex + 1) + " cannot be applied.");
					}
				}
			} catch (Exception e) {
				System.out.println("Error applying step " + (replayIndex + 1) + ": " + e.getMessage());
			}

			replayIndex++;
			ctx.getScreen().render();
		}

		System.out.println("Replay finished. Total steps: " + moveCount);
	}
}
