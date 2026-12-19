class Level {
    private boolean reached;
    private int points;

    public Level(boolean reached, int points) {
        this.reached = reached;
        this.points = points;
    }

    public boolean goalReached() {
        return this.reached;
    }

    public int getPoints() {
        return this.points;
    }
}

public class Game {
    private Level levelOne;
    private Level levelTwo;
    private Level levelThree;
    private boolean bonus;
    private int playCount = 0;

    public Game() {
        play();
    }

    public boolean isBonus() {
        return bonus;
    }

    public void play() {
        playCount++;
        if (playCount == 1) {
            levelOne = new Level(true, 200);
            levelTwo = new Level(true, 100);
            levelThree = new Level(false, 500);
            bonus = false;
        } else {
            levelOne = new Level(true, 200);
            levelTwo = new Level(true, 100);
            levelThree = new Level(true, 500);
            bonus = true;
        }
    }

    public int getScore() {
        int score = 0;

        if (levelOne.goalReached()) {
            score += levelOne.getPoints();
            if (levelTwo.goalReached()) {
                score += levelTwo.getPoints();
                if (levelThree.goalReached()) {
                    score += levelThree.getPoints();
                }
            }
        }

        if (isBonus()) {
            score *= 3;
        }

        return score;
    }

    public int playManyTimes(int num) {
        int max = 0;

        for (int i = 0; i < num; i++) {
            play();
            int score = getScore();
            if (score > max) {
                max = score;
            }
        }

        return max;
    }

    public static void main(String[] args) {
        Game game = new Game();
        System.out.println("First game score: " + game.getScore()); 
        System.out.println("Highest score of 3 games: " + game.playManyTimes(3));
    }
}
