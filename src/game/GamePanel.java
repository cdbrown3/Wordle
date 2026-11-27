package game;

import interfaces.Theme;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

import static interfaces.Theme.TEXT_COLOR;

public class GamePanel extends JPanel {
    /**
     * Each row of guess labels are stored here
     */
    private ArrayList<JLabel[]> guesses = new ArrayList<>();

    /**
     * Map of all characters in the keyboard view to their actual label. Used for updating the keys as the user enters words
     */
    private HashMap<Character,JLabel> keys = new HashMap<>();

    /**
     * Keeps track of the label that should be updated on a key press
     */
    private int letterIndex;

    private final int numGuesses;
    private final int wordLength;

    public GamePanel(int guesses, int length)
    {
        letterIndex = 0;
        numGuesses = guesses;
        wordLength = length;

        initializePanelComponents();
    }

    public void reset()
    {
        letterIndex = 0;
        resetGuessInputLabels();
        resetKeyLabels();
    }

    private void initializePanelComponents()
    {
        BoxLayout bl = new BoxLayout(this, BoxLayout.Y_AXIS);
        this.setLayout(bl);

        // add guess panel
        this.add(initializeGuessPanel());

        // add keyboard panel
        this.add(initializeKeyboard());
        // Wrap the main panel in a box layout maybe?
    }

    private JPanel initializeGuessPanel()
    {
        // use a grid layout to display the inputs. It needs to be word length for width and max guesses for height
        JPanel guessPanel = new JPanel();
        guessPanel.setLayout(new GridLayout(numGuesses, wordLength, Theme.INPUT_HORIZONTAL_GAP, Theme.INPUT_VERTICAL_GAP));
        guessPanel.setBorder(BorderFactory.createEmptyBorder(Theme.INPUT_VERTICAL_GAP, Theme.INPUT_HORIZONTAL_GAP, Theme.INPUT_VERTICAL_GAP, Theme.INPUT_HORIZONTAL_GAP));
        guessPanel.setBackground(Theme.BACKGROUND_COLOR);
        guessPanel.setOpaque(true);
        // initialize the labels for each guess
        for (int i = 0; i < numGuesses; i++)
        {
            // initialize a row of guess character entries
            JLabel[] guess = new JLabel[wordLength];

            // loop through and initialize each label for the character
            for (int characterLabelIndex = 0; characterLabelIndex < wordLength; characterLabelIndex++)
            {
                JLabel characterLabel = createCharacterLabel();
                // add to our current guess
                guess[characterLabelIndex] = characterLabel;
                // Also go ahead and add that label to the grid layout
                guessPanel.add(characterLabel);
            }
            // Add the guess to the array list
            guesses.add(guess);
        }

        // create the JPanel that will hold the guess inputs etc
        JPanel guessPanelWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER)); // wrapping the guess panel inside this panel will allow me to respect the size of the grid elements and keep the grid centered and at the top
        guessPanelWrapper.add(guessPanel);
        guessPanelWrapper.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
        guessPanelWrapper.setBackground(Theme.BACKGROUND_COLOR);
        guessPanelWrapper.setOpaque(true);
        return guessPanelWrapper;
    }

    private static JLabel createCharacterLabel() {
        JLabel characterLabel = new JLabel();
        characterLabel.setBackground(Theme.BACKGROUND_COLOR);
        characterLabel.setOpaque(true);
        characterLabel.setBorder(BorderFactory.createMatteBorder(1, 1,
                1, 1, Color.WHITE));
        characterLabel.setPreferredSize(Theme.INPUT_GRID_DIMENSION);
        characterLabel.setForeground(TEXT_COLOR);
        characterLabel.setHorizontalAlignment(JLabel.CENTER);
        characterLabel.setVerticalAlignment(JLabel.CENTER);
        characterLabel.setFont(Theme.TEXT_FONT);
        return characterLabel;
    }

    private JPanel initializeKeyboard()
    {
        // Create the JPanel that will hold the keyboard to show what characters have already been guessed.
        JPanel keyboardPanel = new JPanel();
        keyboardPanel.setBackground(Theme.BACKGROUND_COLOR);
        keyboardPanel.setOpaque(true);
        BoxLayout bl = new BoxLayout(keyboardPanel, BoxLayout.Y_AXIS);
        keyboardPanel.setLayout(bl);

        // need to build a keyboard with labels so that I can change their color depending on the users input and whether the character was in the word
        // Q W E R T Y U I O P
        //  A S D F G H J K L
        //   Z X C V B N M

        // Initialize Q W E R T Y U I O P
        JPanel row1KeysPanel = new JPanel();
        row1KeysPanel.setLayout(new GridLayout(1, 10, Theme.INPUT_HORIZONTAL_GAP, Theme.INPUT_VERTICAL_GAP));
        row1KeysPanel.setBackground(Theme.BACKGROUND_COLOR);
        row1KeysPanel.setOpaque(true);
        Character[] line1 = {'Q', 'W', 'E', 'R', 'T', 'Y', 'U', 'I', 'O', 'P'};
        for (char c : line1)
        {
            JLabel label = initializeKey(c);
            row1KeysPanel.add(label);
            keys.put(c, label);
        }
        JPanel row1Wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        row1Wrapper.setBackground(Theme.BACKGROUND_COLOR);
        row1Wrapper.setOpaque(true);
        row1Wrapper.add(row1KeysPanel);
        keyboardPanel.add(row1Wrapper);

        // Initialize  A S D F G H J K L
        JPanel row2KeysPanel = new JPanel();
        row2KeysPanel.setLayout(new GridLayout(1, 9, Theme.INPUT_HORIZONTAL_GAP, Theme.INPUT_VERTICAL_GAP));
        row2KeysPanel.setBackground(Theme.BACKGROUND_COLOR);
        row2KeysPanel.setOpaque(true);
        Character[] line2 = {'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L'};
        for (char c : line2)
        {
            JLabel label = initializeKey(c);
            row2KeysPanel.add(label);
            keys.put(c, label);
        }
        JPanel row2Wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        row2Wrapper.setBackground(Theme.BACKGROUND_COLOR);
        row2Wrapper.setOpaque(true);
        row2Wrapper.add(row2KeysPanel);
        keyboardPanel.add(row2Wrapper);

        // Initialize  Z X C V B N M
        JPanel row3KeysPanel = new JPanel();
        row3KeysPanel.setLayout(new GridLayout(1, 7, Theme.INPUT_HORIZONTAL_GAP, Theme.INPUT_VERTICAL_GAP));
        row3KeysPanel.setBackground(Theme.BACKGROUND_COLOR);
        row3KeysPanel.setOpaque(true);
        Character[] line3 = {'Z', 'X', 'C', 'V', 'B', 'N', 'M'};
        for (char c : line3)
        {
            JLabel label = initializeKey(c);
            row3KeysPanel.add(label);
            keys.put(c, label);
        }
        JPanel row3Wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        row3Wrapper.setBackground(Theme.BACKGROUND_COLOR);
        row3Wrapper.setOpaque(true);
        row3Wrapper.add(row3KeysPanel);
        keyboardPanel.add(row3Wrapper);

        JPanel keyboardPanelWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        keyboardPanelWrapper.add(keyboardPanel); // prevents the grid with keyboard from expanding
        keyboardPanelWrapper.setBackground(Theme.BACKGROUND_COLOR);
        keyboardPanelWrapper.setOpaque(true);
        keyboardPanelWrapper.setBorder(BorderFactory.createEmptyBorder(0,0,30,0));

        return keyboardPanelWrapper;
    }

    private JLabel initializeKey(char c)
    {
        JLabel label = new JLabel(String.valueOf(c));
        label.setVerticalAlignment(JLabel.CENTER);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setBackground(Theme.BACKGROUND_COLOR);
        label.setOpaque(true);
        label.setForeground(TEXT_COLOR);
        label.setFont(Theme.TEXT_FONT);
        label.setPreferredSize(Theme.KEYBOARD_DIMENSION);
        label.setBorder(
                BorderFactory.createMatteBorder(1, 1, 1, 1, Color.WHITE));
        return label;
    }

    public String getGuess(int guessCount)
    {
        String guess = "";
        try {
            JLabel[] guessLabels = guesses.get(guessCount);

            for (JLabel letter : guessLabels)
            {
                guess += letter.getText();
            }
        }
        catch (Exception e)
        {
            // TODO: HANDLE
        }
        letterIndex = 0; // set letter index back to zero for the next word to be entered
        return guess;
    }

    public void backspacePressed(int guessCount)
    {
        try {
            JLabel[] guessLabels = guesses.get(guessCount);
            if (letterIndex > 0) letterIndex--; // go back to the previous input
            guessLabels[letterIndex].setText("");

        } catch (Exception e)
        {
            // TODO: Handle this
        }
    }

    public void keyPressed(char key, int guessCount)
    {
        try {
            JLabel[] guessLabels = guesses.get(guessCount);

            // check if a previous state was invalid (background red)
            if (guessLabels[0].getBackground() == Theme.INVALID_COLOR) resetBackgroundAfterInvalidEntry(guessLabels);

            // get the actual label index we are at and set the text
            guessLabels[letterIndex].setText(String.valueOf(Character.toUpperCase(key)));
            if (letterIndex < wordLength) letterIndex++; // only increment if there is room in the array
        }
        catch (Exception e)
        {
            // TODO: Handle this
        }
    }

    public void showWin(int guessCount)
    {
        try {
            JLabel[] guess = guesses.get(guessCount);
            for (JLabel l : guess)
            {
                l.setBackground(Theme.CORRECT_COLOR);
                l.setForeground(Theme.BACKGROUND_COLOR);
            }
        } catch (Exception e) {
            // TODO: Handle this
        }
    }

    /**
     * Will display an invalid word by making the row of labels red
     * @param guessCount the current row that we are guessing on
     */
    public void showInvalidWord(int guessCount)
    {
        try {
            JLabel[] guess = guesses.get(guessCount);

            // loop through the labels backwards and remove the text and set background to be normal
            for (JLabel l : guess)
            {
                l.setBackground(Theme.INVALID_COLOR);
                l.setText("");
            }
        }
        catch (Exception e)
        {
            // TODO: Handle this
        }
    }

    public void showDetails(WordDetail[] details, int guessCount)
    {
        for (WordDetail letter : details)
        {
            showGuessInputDetail(letter, guessCount);
            showKeyboardDetail(letter);
        }
    }

    private void showGuessInputDetail(WordDetail detail, int guessCount)
    {
        try {
            int index = detail.getPosition();
            JLabel[] guess = guesses.get(guessCount);
            guess[index].setBackground(getBackgroundColorBasedOnStatus(detail.getStatus()));

            if (guess[index].getBackground() != Theme.BACKGROUND_COLOR)
            {
                // need to set the foreground to the background color because the label changed to a color other than background
                guess[index].setForeground(Theme.BACKGROUND_COLOR);
            }
        }
        catch (Exception e)
        {
            //TODO: HANDLE
        }
    }

    private void showKeyboardDetail(WordDetail detail)
    {
        JLabel key = keys.get(detail.getCharacter());
        if (key != null)
        {
            key.setBackground(getBackgroundColorBasedOnStatus(detail.getStatus()));
            // We want to set the foreground to the background color so the letter actually shows up
            if (key.getBackground() != Theme.BACKGROUND_COLOR)
            {
                key.setForeground(Theme.BACKGROUND_COLOR);
            }
        }
    }

    private static void resetGuessInputLabel(JLabel l)
    {
        resetKeyLabel(l);
        l.setText("");
    }

    private static void resetKeyLabel(JLabel l)
    {
        l.setBackground(Theme.BACKGROUND_COLOR);
        l.setForeground(TEXT_COLOR);
    }

    private void resetGuessInputLabels()
    {
        for (JLabel[] guess : guesses)
        {
            for (JLabel input : guess)
            {
                resetGuessInputLabel(input);
            }
        }
    }

    private void resetKeyLabels()
    {
        for (JLabel l : keys.values())
        {
            resetKeyLabel(l);
        }
    }

    private static void resetBackgroundAfterInvalidEntry(JLabel[] arr)
    {
        for (JLabel l : arr)
        {
            l.setBackground(Theme.BACKGROUND_COLOR);
        }
    }

    private static Color getBackgroundColorBasedOnStatus(GuessStatus status)
    {
        switch (status)
        {
            case IN_WORD_DIFFERENT_INDEX:
                return Theme.WRONG_POSITION_COLOR;
            case IN_WORD_CORRECT_INDEX:
                return Theme.CORRECT_COLOR;
            case NOT_IN_WORD: // THE LAST THREE WOULD JSUT BE THE BACKGROUND_COLOR so let it fall through
                return Theme.NOT_IN_WORD_COLOR;
            case NOT_GUESSED:
            default:
                return Theme.BACKGROUND_COLOR;
        }
    }
}
