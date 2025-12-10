package code.uiComponent;


public class ConsoleScreen implements UIComponent {

    private BoardView boardView;
    private StatusBar statusBar;
    private HelpPanel helpPanel;

    public ConsoleScreen(BoardView boardView, StatusBar statusBar, HelpPanel helpPanel) {
        this.boardView = boardView;
        this.statusBar = statusBar;
        this.helpPanel = helpPanel;
    }


    // 刷新整屏
    public void render() {
        boardView.render();
        statusBar.render();
        if (helpPanel.isVisible()) {
            helpPanel.render();
        }
    }

    // 简单清屏
    private void clearConsole() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }

    public void hideHelp() {
        helpPanel.setVisible(false);
    }

    public void showHelp() {
        helpPanel.setVisible(true);
    }
}