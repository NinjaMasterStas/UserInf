import java.util.Random;

public class Ant {
    public Vector position;

    public String name = "Муравей";

    public Vector[] allowedMoves = new Vector[]{
            new Vector(1, 0),
            new Vector(-1, 0),
            new Vector(0, -1),
            new Vector(0, 1),
    };

    public Ant(Vector startPosition) {
        position = new Vector(startPosition.x, startPosition.y);
    }

    public void Move(Vector minAreaPoint, Vector maxAreaPoint) {
        Random random = new Random();
        Vector moveVector = allowedMoves[random.nextInt(allowedMoves.length)];

        position.Add(moveVector);

        if (position.x < minAreaPoint.x) {
            position.x = minAreaPoint.x;
        } else if (position.x > maxAreaPoint.x) {
            position.x = maxAreaPoint.x;
        } else if (position.y < minAreaPoint.y) {
            position.y = minAreaPoint.y;
        } else if (position.y > maxAreaPoint.y) {
            position.y = maxAreaPoint.y;
        }
    }

    public boolean CheckWin(Vector minWinAreaPoint, Vector maxWinAreaPoint) {
        boolean isInWinAreaX = position.x >= minWinAreaPoint.x && position.x <= maxWinAreaPoint.x;
        boolean isInWinAreaY = position.y >= minWinAreaPoint.y && position.y <= maxWinAreaPoint.y;

        return isInWinAreaX && isInWinAreaY;
    }
}
