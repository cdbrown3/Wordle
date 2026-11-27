package game;

public class WordDetail {
    int position;
    char character;
    private GuessStatus status;

    public WordDetail(int pos, char c, GuessStatus stat)
    {
        this.position = pos;
        this.character = c;
        this.status = stat;
    }

    public int getPosition()
    {
        return position;
    }

    public Character getCharacter()
    {
        return this.character;
    }

    public GuessStatus getStatus()
    {
        return this.status;
    }

    public void setStatus(GuessStatus status)
    {
        this.status = status;
    }
}
