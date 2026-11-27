package game;

/**
 * Stores the name and score of a user
 */
public class User {
    private String name;
    private int score;
    private int overallScore;
    private int gamesPlayed;

    public User(String name)
    {
        this(name, 0, 0, 0);
    }

    public User(String name, int score, int overallScore, int gamesPlayed)
    {
        this.name = name;
        this.score = score;
        this.overallScore = overallScore;
        this.gamesPlayed = gamesPlayed;
    }

    public void setScore(int score)
    {
        this.score = score;
        updateOverallScore(score);
    }

    private void updateOverallScore(int val)
    {
        this.overallScore += val;
    }

    public void setGamesPlayed(int gamesPlayed)
    {
        this.gamesPlayed = gamesPlayed;
    }

    public void setGamePlayed()
    {
        this.gamesPlayed += 1;
    }

    public String getName()
    {
        return this.name;
    }

    public int getScore()
    {
        return this.score;
    }

    public int getOverallScore()
    {
        return this.overallScore;
    }

    public int getGamesPlayed()
    {
        return this.gamesPlayed;
    }

    public double getWeightedAverageScore()
    {
        // Using beyesian weighted average to take away the advantage to someone that has only played a few games
        // average = (S + (B X W)) / (G + W)
        final double BASE_AVERAGE = 3.0; // on average it would take 3 guesses
        final int BASE_GAMES_PLAYED = 10;
        return (overallScore + (BASE_AVERAGE * BASE_GAMES_PLAYED)) / (gamesPlayed + BASE_GAMES_PLAYED);
    }

    @Override
    public String toString()
    {
        return "Name: " + this.name + " Last Game Score: " + this.score
                + " Overall Score: " + this.overallScore + " Number of Games Played: " + this.gamesPlayed;
    }
}
