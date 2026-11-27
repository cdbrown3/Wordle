package interfaces;

import game.WordDetail;
import interfaces.GameListener;

public interface GameAction {
    void addGameListener(GameListener listener);
    void notifyInvalidWord();
    void notifyWordDetails(WordDetail[] details);
    void notifyShowLeaderboard();
    void notifyGameScore(int score);
    void notifyWin();
}
