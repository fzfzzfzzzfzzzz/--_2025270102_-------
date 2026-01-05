package code.uiComponent;

public class HelpPanel implements UIComponent {

    private int type;
    private boolean visible = true;

    public HelpPanel(int type) {
        this.type = type;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    @Override
    public final void render() {
        if (!visible) return;
        renderContent();
    }

    public void renderContent() {
        switch (type) {
            case 1:
                renderGomoku();
                break;
            case 2:
                renderGo();
                break;
            case 3:
                renderReversi();
                break;
            default:
                renderGomoku();
        }
    }

    private void renderReversi() {
        System.out.println("=== Reversi Commands ===");
        System.out.println("move x y     -> place a disc at 0-based (x, y)");
        System.out.println("undo         -> undo last move");
        System.out.println("resign       -> resign the game");
        System.out.println("save <file>  -> save current game");
        System.out.println("load <file>  -> load a saved game");
        System.out.println("savereplay <file> -> save replay with account info");
        System.out.println("review <file> -> enter replay mode; use 'next'/'exit'");
        System.out.println("restart      -> restart current game");
        System.out.println("show/hide    -> toggle this help");
        System.out.println("AI note      -> choose 'ai' at start (1=random, 2=greedy)");
        System.out.println("exit         -> quit");
    }

    private void renderGo() {
        System.out.println("=== Go Commands ===");
        System.out.println("move x y     -> place a stone at 0-based (x, y)");
        System.out.println("pass         -> skip a turn (two passes end the game)");
        System.out.println("undo         -> undo last move");
        System.out.println("resign       -> resign the game");
        System.out.println("save <file>  -> save current game");
        System.out.println("load <file>  -> load a saved game");
        System.out.println("savereplay <file> -> save replay with account info");
        System.out.println("review <file> -> enter replay mode; use 'next'/'exit'");
        System.out.println("restart      -> restart current game");
        System.out.println("show/hide    -> toggle this help");
        System.out.println("AI note      -> choose 'ai' at start (1=random)");
        System.out.println("exit         -> quit");
    }

    private void renderGomoku() {
        System.out.println("=== Gomoku Commands ===");
        System.out.println("move x y     -> place a stone at 0-based (x, y)");
        System.out.println("undo         -> undo last move");
        System.out.println("resign       -> resign the game");
        System.out.println("save <file>  -> save current game");
        System.out.println("load <file>  -> load a saved game");
        System.out.println("savereplay <file> -> save replay with account info");
        System.out.println("review <file> -> enter replay mode; use 'next'/'exit'");
        System.out.println("restart      -> restart current game");
        System.out.println("show/hide    -> toggle this help");
        System.out.println("AI note      -> choose 'ai' at start (1=random, 2=heuristic)");
        System.out.println("exit         -> quit");
    }

}
