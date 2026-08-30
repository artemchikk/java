package chain.impl;

import chain.api.SupportHandler;
import chain.constants.SupportLevel;

public class SeniorEngineer extends SupportHandler {
    @Override
    public void handleRequest(int difficulty, String issue) {
        if (difficulty == SupportLevel.LEVEL_ENGINEER) {
            System.out.println("Старший инженер исправляет: " + issue);
        } else if (nextHandler != null) {
            nextHandler.handleRequest(difficulty, issue);
        } else {
            System.out.println("Проблема слишком сложная. Заявка принята");
        }
    }
}
