package game;

import interfaces.Theme;

import javax.swing.*;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import java.awt.*;
import java.util.prefs.BackingStoreException;

public class LeaderBoardPanel extends JPanel {
    private JButton restartButton;
    private JLabel[] winnerNames;
    private JLabel[] winnerScores;
    private JLabel[] winnerTotalScores;

    public LeaderBoardPanel()
    {
        winnerNames = new JLabel[3];
        winnerScores = new JLabel[3];
        winnerTotalScores = new JLabel[3];
        initializePanelComponents();
    }

    private void initializePanelComponents()
    {
        JPanel leaderBoardPanel = new JPanel();
        BoxLayout bl = new BoxLayout(leaderBoardPanel, BoxLayout.Y_AXIS);
        leaderBoardPanel.setLayout(bl);
        initializeComponent(leaderBoardPanel);

        JPanel u1 = initializeUserPanel(1);
        leaderBoardPanel.add(u1);
        JPanel u2 = initializeUserPanel(2);
        leaderBoardPanel.add(u2);
        JPanel u3 = initializeUserPanel(3);
        leaderBoardPanel.add(u3);

        leaderBoardPanel.add(Box.createVerticalStrut(500));

        restartButton = new JButton("RESTART");
        restartButton.setFocusable(false);
        restartButton.setFont(Theme.TEXT_FONT);
        restartButton.setForeground(Theme.TEXT_COLOR);
        restartButton.setBackground(Theme.BACKGROUND_COLOR);
        restartButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        leaderBoardPanel.add(restartButton);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        initializeComponent(wrapper);
        wrapper.add(leaderBoardPanel);

        this.setLayout(new BorderLayout());
        this.setBackground(Theme.BACKGROUND_COLOR);
        this.add(wrapper, BorderLayout.CENTER);
    }

    private JPanel initializeUserPanel(int userNum)
    {
        final int labelIndex = userNum - 1;
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        initializeComponent(userPanel);

        JLabel nameLabel = new JLabel("Name:");
        initializeComponent(nameLabel);
        userPanel.add(nameLabel);

        JLabel name = new JLabel();
        initializeComponent(name);
        name.setPreferredSize(new Dimension(200, 50));
        userPanel.add(name);
        winnerNames[labelIndex] = name;

        JLabel scoreLabel = new JLabel("Last Score:");
        initializeComponent(scoreLabel);
        userPanel.add(scoreLabel);

        JLabel score = new JLabel();
        initializeComponent(score);
        score.setPreferredSize(new Dimension(200, 50));
        userPanel.add(score);
        winnerScores[labelIndex] = score;

        JLabel totalScoreLabel = new JLabel("Lifetime Score:");
        initializeComponent(totalScoreLabel);
        userPanel.add(totalScoreLabel);

        JLabel totalScore = new JLabel();
        initializeComponent(totalScore);
        totalScore.setPreferredSize(new Dimension(200, 50));
        userPanel.add(totalScore);
        winnerTotalScores[labelIndex] = totalScore;

        return userPanel;
    }

    private void initializeComponent(JComponent comp)
    {
        comp.setBackground(Theme.BACKGROUND_COLOR);
        comp.setOpaque(true);
        comp.setForeground(Theme.TEXT_COLOR);
        comp.setFont(Theme.TEXT_FONT);
    }

    public JButton getRestartButton()
    {
        return this.restartButton;
    }

    public void showTopThree(User[] top3)
    {
        for (int i = 0; i < 3; i++)
        {
            if (top3[i] == null) continue;
            winnerNames[i].setText(top3[i].getName());
            winnerScores[i].setText(String.valueOf(top3[i].getScore()));
            winnerTotalScores[i].setText(String.valueOf(top3[i].getOverallScore()));
        }
    }
}
