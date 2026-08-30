package chain.client;

import chain.api.SupportHandler;
import chain.constants.SupportLevel;
import chain.impl.RobotAssistant;
import chain.impl.SeniorEngineer;

public class Main {
    public static void main(String[] args) {
        SupportHandler robot = new RobotAssistant();
        SupportHandler engineer = new SeniorEngineer();
        robot.setNextHandler(engineer);

        robot.handleRequest(SupportLevel.LEVEL_ROBOT, "Не горит лампочка");
        robot.handleRequest(SupportLevel.LEVEL_ENGINEER, "Упал сервер в районе");
    }
}
