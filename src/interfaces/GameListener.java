package interfaces;

import game.User;
import game.WordDetail;

public interface GameListener {
    void handleInvalidWord();
    void handleWordDetails(WordDetail[] details);
    void handleShowLeaderboard(User[] top3);
    void handleShowScore(int score);
    void handleWin();
}
