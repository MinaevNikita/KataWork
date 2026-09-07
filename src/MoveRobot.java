public class MoveRobot {

    enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    static class Robot {

        private int x;
        private int y;
        private Direction direction;

        public Robot(int x, int y, Direction direction) {
            this.x = x;
            this.y = y;
            this.direction = direction;
        }

        public void turnLeft() {
            direction = switch (direction) {
                case UP -> Direction.LEFT;
                case LEFT -> Direction.DOWN;
                case DOWN -> Direction.RIGHT;
                case RIGHT -> Direction.UP;
            };
        }

        public void turnRight() {
            direction = switch (direction) {
                case UP -> Direction.RIGHT;
                case RIGHT -> Direction.DOWN;
                case DOWN -> Direction.LEFT;
                case LEFT -> Direction.UP;
            };
        }

        public void stepForward() {
            switch (direction) {
                case UP -> y++;
                case DOWN -> y--;
                case LEFT -> x--;
                case RIGHT -> x++;
            }
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public static void moveRobot(Robot robot, int toX, int toY) {
        if (robot.getX() < toX) {
            turnRobot(robot, Direction.RIGHT);

            while (robot.getX() < toX) {
                robot.stepForward();
            }
        }
        if (robot.getY() < toY) {
            turnRobot(robot, Direction.UP);

            while (robot.getY() < toY) {
                robot.stepForward();
            }
        }

    }

    private static void turnRobot(Robot robot, Direction direction) {
        while (robot.getDirection() != direction) {
            robot.turnRight();
        }
    }

    public static void main(String[] args) {
        checkMove(0, 0, Direction.UP, 3, 0);
        checkMove(0, 0, Direction.DOWN, 0, 5);
        checkMove(5, 5, Direction.RIGHT, 2, 1);
        checkMove(-2, 3, Direction.LEFT, 4, -3);
        checkMove(2, 2, Direction.DOWN, 2, 2);

        System.out.println("Все тесты успешно пройдены!");
    }

    private static void checkMove(
            int startX,
            int startY,
            Direction startDirection,
            int toX,
            int toY
    ) {
        Robot robot = new Robot(startX, startY, startDirection);

        moveRobot(robot, toX, toY);

        if (robot.getX() != toX || robot.getY() != toY) {
            throw new AssertionError(
                    "Тест не пройден. Ожидалось: (" + toX + ", " + toY +
                            "), получено: (" + robot.getX() + ", " + robot.getY() + ")"
            );
        }

        System.out.println(
                "Тест пройден: (" + startX + ", " + startY + ") " +
                        startDirection + " -> (" + toX + ", " + toY + ")"
        );
    }
}
