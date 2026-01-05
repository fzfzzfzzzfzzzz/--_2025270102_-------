package code.game;
import code.board.Board;
import code.uiComponent.ConsoleScreen;
import code.uiComponent.ConsoleScreenFactory;
import code.user.AccountManager;
import code.user.UserAccount;
import java.util.Scanner;

public class GameContext {
    private Game game;
    private Player[] players;
    private Board board;
    private GameHistory history;
    private ConsoleScreen screen;
    private boolean gameOver = false;
    private AccountManager accountManager;
    private UserAccount[] accounts = new UserAccount[2];
    private int[] aiLevels = new int[] {0, 0};

    private final int gameChoice;
    private final int boardSize;
    private final Scanner in;

    public GameContext(Game game, int gameChoice, int boardSize,
                       GameHistory history, ConsoleScreen screen, Scanner in) {
        this.game = game;
        this.players = game.getPlayers();
        this.board = game.getBoard();
        this.history = history;
        this.screen = screen;
        this.gameChoice = gameChoice;
        this.boardSize = boardSize;
        this.in = in;
    }

    public Game getGame() { return game; }
    public Player[] getPlayers() { return players; }
    public Board getBoard() { return board; }
    public GameHistory getHistory() { return history; }
    public ConsoleScreen getScreen() { return screen; }
    public void setScreen(ConsoleScreen screen) { this.screen = screen; }
    public Scanner getIn() { return in; }
    public int getGameChoice() { return gameChoice; }
    public int getBoardSize() { return boardSize; }

    public boolean isGameOver() { return gameOver; }
    public void setGameOver(boolean gameOver) { this.gameOver = gameOver; }

    public void restartGame() {
        Game newGame = GameFactory.createGame(gameChoice, boardSize);
        this.game = newGame;
        this.players = newGame.getPlayers();
        this.board = newGame.getBoard();
        this.history = new GameHistory();
        this.screen = ConsoleScreenFactory.create(this, gameChoice);
        this.gameOver = false;
        screen.render();
    }

    public void setAccountManager(AccountManager manager) { this.accountManager = manager; }
    public AccountManager getAccountManager() { return accountManager; }
    public void setAccounts(UserAccount black, UserAccount white) { this.accounts[0] = black; this.accounts[1] = white; }
    public UserAccount[] getAccounts() { return accounts; }
    public void setAiLevel(int sideIndex, int level) { this.aiLevels[sideIndex] = level; }
    public int[] getAiLevels() { return aiLevels; }
}
