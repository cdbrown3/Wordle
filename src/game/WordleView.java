package game;

import interfaces.GameListener;
import interfaces.Theme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Arrays;

import static interfaces.Theme.TEXT_COLOR;

public class WordleView implements KeyListener, GameListener {
    // Prefer composition since the class really just manages the frame
    private JFrame frame;
    private Game wordle;
    private GamePanel gamePanel;
    private LeaderBoardPanel leaderBoardPanel;
    private JLabel headerLabel;

    private CardLayout layout;
    private JPanel mainPanel;

    private static final int TIME_BEFORE_LEADERBOARD_SHOWN_SECONDS = 2;

    public WordleView() {
        // try and instantiate a game instance
        try {
            wordle = new Game();
            wordle.addGameListener(this);

            // if we have a game instance then initialize the frame
            initializeFrameComponents();

            // launch the login
            LoginView login = new LoginView(frame);
            login.getNameField().addActionListener(e ->
            {
                wordle.setUser(new User(login.getNameField().getText()));
                login.close(); // close once the user hits enter
            });
            login.show();
        } catch (RuntimeException e) {
            // Use the JOption Pane to display that an error occurred on startup
            JOptionPane.showMessageDialog(null,
                    "Failed to initialize wordle:\n" + e.getMessage(),
                    "Initialization Error",
                    JOptionPane.ERROR_MESSAGE);
            System.err.println(Arrays.toString(e.getStackTrace()));
        }
    }

    private void initializeFrameComponents() {
        frame = new JFrame();
        frame.setTitle("Wordle");
        // Sets the layout of the overall frame to be border
        frame.setLayout(new BorderLayout());
        frame.setBackground(Color.BLACK);

        initializeHeader();

        // initialize the cards in the layout
        layout = new CardLayout();
        mainPanel = new JPanel(layout);
        gamePanel = new GamePanel(wordle.getMaxGuesses(), wordle.getWordLength());
        mainPanel.add("Wordle", gamePanel);
        leaderBoardPanel = new LeaderBoardPanel();
        leaderBoardPanel.getRestartButton().addActionListener(e1 -> {
            restart();
        });
        mainPanel.add("Leader-Board", leaderBoardPanel);
        frame.add(mainPanel);

        // Use a key listener to detect when the user types input in
        frame.addKeyListener(this);

        // Pack the frame this will make it take up the biggest space available
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null); // make it open centered on the screen
        frame.setVisible(true);
    }

    private void initializeHeader()
    {
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        headerPanel.setBackground(Theme.BACKGROUND_COLOR);
        headerPanel.setOpaque(true);
        headerLabel = new JLabel("WORDLE");
        headerLabel.setFont(Theme.TEXT_FONT);
        headerLabel.setForeground(TEXT_COLOR);

        headerPanel.add(headerLabel);
        frame.add(headerPanel, BorderLayout.NORTH);
    }

    private void processEnter()
    {
        // check if game is over. if it is no need to be able to process anymore entries
        if (wordle.isGameOver())
        {
            return;
        }
        // get the guess
        String guess = gamePanel.getGuess(wordle.getCurrentGuessCount());

        // is winner will process the word if you aren't a winner and use observer pattern to tell the view to update the labels
        wordle.processInput(guess);
    }

    private void processBackspace()
    {
        gamePanel.backspacePressed(wordle.getCurrentGuessCount());
    }

    private void processKeyTyped(char key)
    {
        // if key isn't a letter then exit
        if (!Character.isLetter(key)) return;
        gamePanel.keyPressed(key, wordle.getCurrentGuessCount());
    }

    private void restart()
    {
        headerLabel.setText("Wordle");
        layout.show(mainPanel, "Wordle");
        gamePanel.reset();
        wordle.reset();
        frame.requestFocusInWindow();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        if (wordle.isGameOver()) return;
        processKeyTyped(e.getKeyChar());
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (wordle.isGameOver()) return;
        switch (e.getKeyCode())
        {
            case KeyEvent.VK_ENTER:
                processEnter();
                break;
            case KeyEvent.VK_BACK_SPACE:
                processBackspace();
        }
    }

    @Override
    public void keyReleased(KeyEvent e)
    {
        // do nothing here
    }

    @Override
    public void handleInvalidWord()
    {
        // Called when an invalid word is presented to the game model
        gamePanel.showInvalidWord(wordle.getCurrentGuessCount());
    }

    @Override
    public void handleWordDetails(WordDetail[] details)
    {
        gamePanel.showDetails(details, wordle.getCurrentGuessCount());
    }

    @Override
    public void handleShowLeaderboard(User[] top3) {
        // I want it to wait for like 3 seconds before switching to the next page
        Timer timer = new Timer(TIME_BEFORE_LEADERBOARD_SHOWN_SECONDS * 1000, e -> {
            // move to the leaderboard panel after the set amount of seconds
            layout.show(mainPanel, "Leader-Board");
            headerLabel.setText("Leader Board");
        });
        timer.setRepeats(false);
        timer.start();
        leaderBoardPanel.showTopThree(top3);
    }

    @Override
    public void handleShowScore(int score)
    {
        // TODO: Handle showing the score v2

    }

    @Override
    public void handleWin()
    {
        gamePanel.showWin(wordle.getCurrentGuessCount());
    }
}
