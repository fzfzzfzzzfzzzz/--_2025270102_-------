package code.facade;

import code.command.StartCommand;

public class Client {
    public static void main(String[] args) {
        // 使用命令模式启动游戏
        new StartCommand().execute();
    }
}
