public class Main {
    public static void main(String[] args) {
        for (int i = 0; i < 100; i++) {
            int mapSize = 1000;
            int winAreaSize = 500;

            Vector startPosition = new Vector(mapSize/2, mapSize);

            Turtle turtle = new Turtle(startPosition);
            Grasshopper grasshopper = new Grasshopper(startPosition);
            Ant ant = new Ant(startPosition);
            Bee bee = new Bee(startPosition);

            Vector minAreaPoint = new Vector(0, 0);
            Vector maxAreaPoint = new Vector(mapSize, mapSize);

            Vector minWinAreaPoint = new Vector(mapSize / 2 - winAreaSize / 2, mapSize / 2 - winAreaSize / 2);
            Vector maxWinAreaPoint = new Vector(mapSize / 2 + winAreaSize / 2, mapSize / 2 + winAreaSize / 2);

            while (true) {
                turtle.Move(minAreaPoint, maxAreaPoint);
                grasshopper.Move(minAreaPoint, maxAreaPoint);
                ant.Move(minAreaPoint, maxAreaPoint);
                bee.Move(minAreaPoint, maxAreaPoint);

                if (turtle.CheckWin(minWinAreaPoint, maxWinAreaPoint)) {
                    System.out.println("Победитель: " + turtle.name);
                    break;
                }
                if (grasshopper.CheckWin(minWinAreaPoint, maxWinAreaPoint)) {
                    System.out.println("Победитель: " + grasshopper.name);
                    break;
                }
                if (ant.CheckWin(minWinAreaPoint, maxWinAreaPoint)) {
                    System.out.println("Победитель: " + ant.name);
                    break;
                }
                if (bee.CheckWin(minWinAreaPoint, maxWinAreaPoint)) {
                    System.out.println("Победитель: " + bee.name);
                    break;
                }
            }
        }
    }
}

















