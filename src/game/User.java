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

    @Override
    public String toString()
    {
        return "Name: " + this.name + " Last Game Score: " + this.score
                + " Overall Score: " + this.overallScore + " Number of Games Played: " + this.gamesPlayed;
    }
}
