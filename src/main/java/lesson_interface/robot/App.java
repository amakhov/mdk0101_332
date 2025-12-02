package lesson_interface.robot;

import java.util.ArrayList;
import java.util.Objects;

public class App {
    public static void main(String[] args) {
        ArrayList robots = new ArrayList();
        robots.add(new WorkRobot());
        robots.add(new RobotBuilder());
        robots.add(new RobotCourier());

        /*
         instanceof нужен чтобы проверить, был ли объект
         на который ссылается переменная, создан на основе
         какого-либо класса
         */
        for (Object robot: robots) {
            if (robot instanceof WallBuilder) {
                WallBuilder builder = (WallBuilder) robot;
                builder.buildWall();
            }
        }
    }
}
