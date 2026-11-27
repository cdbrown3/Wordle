package game;

import file.LeaderBoard;
import file.Words;
import interfaces.GameAction;
import interfaces.GameListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Handles all logic aspects of the wordle gameplay
 * Stores reference to the game.WordleView and also a reference to the file.Words class
 */
public class Game implements GameAction {
    private ArrayList<GameListener> viewListeners = new ArrayList<>();
    private final static String DICTIONARY_FILENAME = "dictionary.txt";
    private final static String GAME_STATS_FILENAME = "game_statistics.txt";
    private final static int WORD_LENGTH = 5;
    private final int MAX_GUESSES = 6;
    private String WORD_TO_GUESS;

    private final Words words;
    private final LeaderBoard leaderBoard;

    // to keep track of the number of guesses the user has made
    private int guessCount;
    private boolean gameOverFlag;

    private User currentUser;


    public Game()
    {
        // Instantiate all compositional elements
        words = new Words(DICTIONARY_FILENAME, WORD_LENGTH);
        // get the random word
        WORD_TO_GUESS = words.getWord();
        System.out.println(WORD_TO_GUESS);

        // get leader board for stats
        leaderBoard = new LeaderBoard(GAME_STATS_FILENAME);
        leaderBoard.load();

        guessCount = 0; // user hasn't guessed yet
        gameOverFlag = false;
    }

    /**
     * Determines if the word guessed was the same as the actual word sets gameOverFlag to true
     * @param word guessed word
     * @return true if matches, otherwise false
     */
    private boolean isWinner(String word)
    {
        if (word.compareToIgnoreCase(WORD_TO_GUESS) == 0)
        {
            gameOverFlag = true;
            return true;
        }
        return false;
    }

    public int getMaxGuesses()
    {
        return MAX_GUESSES;
    }

    public int getWordLength()
    {
        return WORD_LENGTH;
    }

    public int getCurrentGuessCount()
    {
        return this.guessCount;
    }

    public boolean isGameOver()
    {
        return this.gameOverFlag;
    }

    /**
     * Method to reset the game back to the beginning state
     */
    public void reset()
    {
        gameOverFlag = false;
        guessCount = 0;
        WORD_TO_GUESS = words.getWord();
        System.out.println("Word: " + WORD_TO_GUESS);
        leaderBoard.load();
    }

    public void setUser(User user)
    {
        this.currentUser = leaderBoard.getOrAdd(user);
        if (this.currentUser == null)
        {
            throw new RuntimeException("Failed to set user " + user.getName());
        }
    }

    public void processInput(String word)
    {
        if (isWinner(word))
        {
            notifyWin();
            updateLeaderboard();
            notifyShowLeaderboard();
            return;
        }

        // If we make it here we know that we did not guess the word.
        if (!words.verifyWordOption(word))
        {
            // Word isn't an option in our list don't advance the guess count.
            notifyInvalidWord();
            return;
        }

        // Get word details and notify view
        notifyWordDetails(getWordDetails(word));

        // Need to increment to guess count now
        guessCount++;
        if (guessCount >= MAX_GUESSES)
        {
            gameOverFlag = true;
            updateLeaderboard();
            notifyShowLeaderboard();
        }
    }

    /**
     * Gives details regarding the users guess vs the actual word
     * @param word guess word
     * @return array of details with position, character, and status
     */
    private WordDetail[] getWordDetails(String word)
    {
        WordDetail[] details = new WordDetail[word.length()]; // get a details array the size of the word

        final char[] guess = word.toUpperCase().toCharArray();
        char[] actual = WORD_TO_GUESS.toUpperCase().toCharArray();

        // frequency of the characters in real word
        HashMap<Character, Integer> frequencies = new HashMap<>();
        for (char c : actual)
        {
            frequencies.put(c, frequencies.getOrDefault(c, 0) + 1);
        }

        // Now loop through the words and get correct indicies first
        for (int i = 0; i < word.length(); i++) {
            if (guess[i] == actual[i]) // Check if the letter is in the actual position
            {
                details[i] = new WordDetail(i, guess[i], GuessStatus.IN_WORD_CORRECT_INDEX);
                frequencies.put(guess[i], frequencies.get(guess[i]) - 1); // decrement the count since we found one
            }
            else // otherwise store it in a list of letters that
            {
                details[i] = new WordDetail(i, guess[i], GuessStatus.NOT_GUESSED);
            }
        }

        // loop through the remaining letters and determine if it appears in the map still
        for (WordDetail d : details)
        {
            // first want to check if the letter is already been guessed correctly
            if (d.getStatus() == GuessStatus.IN_WORD_CORRECT_INDEX) continue;

            if (frequencies.getOrDefault(d.getCharacter(), 0) > 0) {
                d.setStatus(GuessStatus.IN_WORD_DIFFERENT_INDEX);
                frequencies.put(d.getCharacter(), frequencies.get(d.getCharacter()) - 1); // decrement the count
            }
            else
            {
                d.setStatus(GuessStatus.NOT_IN_WORD);
            }
        }
        return details;
    }

    private void updateLeaderboard()
    {
        final int score = guessCount + 1; // 0- based
        currentUser.setScore(score);
        currentUser.setGamePlayed();
        notifyGameScore(score);

        leaderBoard.addOrReplace(currentUser);
        leaderBoard.write();
    }

    @Override
    public void addGameListener(GameListener listener)
    {
        viewListeners.add(listener);
    }

    @Override
    public void notifyInvalidWord() {
        for (GameListener l : viewListeners)
        {
            l.handleInvalidWord();
        }
    }

    @Override
    public void notifyWordDetails(WordDetail[] details) {
        for (GameListener l : viewListeners)
        {
            l.handleWordDetails(details);
        }
    }

    @Override
    public void notifyShowLeaderboard() {
        for (GameListener l : viewListeners)
        {
            l.handleShowLeaderboard(leaderBoard.getTopThree());
        }
    }

    @Override
    public void notifyGameScore(int score) {
        for (GameListener l : viewListeners)
        {
            l.handleShowScore(score);
        }
    }

    @Override
    public void notifyWin() {
        for (GameListener l : viewListeners)
        {
            l.handleWin();
        }
    }
}
