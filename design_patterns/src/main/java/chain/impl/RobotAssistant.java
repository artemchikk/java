package chain.impl;

import chain.api.SupportHandler;
import chain.constants.SupportLevel;

public class RobotAssistant extends SupportHandler {
    @Override
    public void handleRequest(int difficulty, String issue) {
        if (difficulty == SupportLevel.LEVEL_ROBOT) {
            System.out.println("Робот-помощник решает проблему: " + issue);
        } else if (nextHandler != null) {
            nextHandler.handleRequest(difficulty, issue);
        }
    }
}
