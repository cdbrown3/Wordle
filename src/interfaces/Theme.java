package interfaces;

import java.awt.*;

/**
 * Manages all colors, themes, fonts, etc throughout the game
 */
public class Theme {
    public static final int INPUT_HORIZONTAL_GAP = 5;
    public static final int INPUT_VERTICAL_GAP = 5;
    public static final Dimension INPUT_GRID_DIMENSION = new Dimension(75, 75);
    public static final Dimension KEYBOARD_DIMENSION = new Dimension(75, 75);
    public static final Color BACKGROUND_COLOR = new Color(38, 38, 37);
    public static final Color TEXT_COLOR = new Color(212, 212, 212);
    public static final Font TEXT_FONT = new Font("Comic Sans", Font.BOLD, 40);
    public static final Color CORRECT_COLOR = Color.GREEN;
    public static final Color INVALID_COLOR = Color.RED;
    public static final Color WRONG_POSITION_COLOR = Color.ORANGE;
    public static final Color NOT_IN_WORD_COLOR = Color.BLACK;
}
