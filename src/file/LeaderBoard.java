package file;

import java.io.*;
import java.util.HashMap;
import game.User;

/**
 * Interfaces with the file storing the leaderboard statistics
 */
public class LeaderBoard {
    private final String FILENAME;
    private final HashMap<String, User> users;

    public LeaderBoard(String file)
    {
        users = new HashMap<>();
        FILENAME = file;
    }

    public void load()
    {
        // try and load all of the users in the file
        // I want to create an empty file if it doesn't exist
        try {
            File file = new File(FILENAME);
            if (!file.exists()) file.createNewFile();

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;
            while ((line = reader.readLine()) != null)
            {
                if (line.isEmpty()) continue; // don't process if there is nothing in the line
                User u = parseUser(line);
                addOrReplace(u);
            }
            reader.close();
        }
        catch (FileNotFoundException e)
        {
            throw new RuntimeException("Failed to load the file containing the leaderboard!");
        }
        catch (IOException e)
        {
            throw new RuntimeException("An error occurred while loading in the leaderboard users!");
        }
    }

    public void write()
    {
        // try and load all of the users in the file
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILENAME));

            for (User u : users.values())
            {
                writer.write(formatUser(u) + "\n");
            }

            writer.close();
        }
        catch (FileNotFoundException e)
        {
            throw new RuntimeException("Failed to load the file containing the leaderboard!");
        }
        catch (IOException e)
        {
            throw new RuntimeException("An error occurred while loading in the leaderboard users!");
        }
    }

    /**
     * Looks through known users and returns the user at that index otherwise it returns null to show that the user hasn't been added yet
     * @param user User to find
     * @return User if found
     */
    public User getUserStats(User user)
    {
        return users.get(user.getName());
    }

    /**
     * Adds a new user to the known map or replaces the one that is already there
     * @param user user info to add or replace
     */
    public void addOrReplace(User user) {
        // look if user exists and if so update the user
        User foundUser = users.get(user.getName());
        if (foundUser == null) {
            users.put(user.getName(), user);
        } else {
            users.replace(user.getName(), foundUser, user);
        }
    }

    /**
     * Gets or adds a user and returns its reference
     * @param user user to either get stats on or add
     * @return the user object added
     */
    public User getOrAdd(User user)
    {
        users.putIfAbsent(user.getName(), user);
        return users.get(user.getName());
    }

    /**
     * Returns to top three players based on their overall score and games played.
     * The user with the lowest overall score compared to their games played will be the best winner
     * @return top three user objects Can return null users if there haven't been more than three people play the game
     */
    public User[] getTopThree()
    {
        User u1 = null;
        User u2 = null;
        User u3 = null;

        for (User user : users.values())
        {
            // Will be null if it's not been set yet
            if (u1 == null || getWeightedAverageScore(user) < getWeightedAverageScore(u1))
            {
                u3 = u2;
                u2 = u1;
                u1 = user;
            }
            else if (u2 == null ||  getWeightedAverageScore(user) < getWeightedAverageScore(u2))
            {
                u3 = u2;
                u2 = user;
            }
            else if (u3 == null ||  getWeightedAverageScore(user) < getWeightedAverageScore(u3))
            {
                u3 = user;
            }
        }

        // I don't think this is what I actually want
        return new User[]{u1, u2, u3};
    }

    private static double getWeightedAverageScore(User user)
    {
        // Using beyesian weighted average to take away the advantage to someone that has only played a few games
        // average = (S + (B X W)) / (G + W)
        final double BASE_AVERAGE = 3.0; // on average it would take 3 guesses
        final int BASE_GAMES_PLAYED = 10;
        return (user.getOverallScore() + (BASE_AVERAGE * BASE_GAMES_PLAYED)) / (user.getGamesPlayed() + BASE_GAMES_PLAYED);
    }

    private static String formatUser(User user)
    {
        return user.getName() + "|" + user.getScore() + "|" + user.getOverallScore() + "|" + user.getGamesPlayed();
    }

    private static User parseUser(String line)
    {
        // Split based on parts
        String[] parts = line.split("\\|");

        // parse parts
        String name;
        int score;
        int overall;
        int games;

        name = parts[0];

        try
        {
            score = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            score = 0;
        }

        try {
            overall = Integer.parseInt(parts[2]);
        } catch (NumberFormatException e) {
            overall = Integer.MAX_VALUE;
        }
        try
        {
            games = Integer.parseInt(parts[3]);
        }
        catch (NumberFormatException e)
        {
            games = Integer.MAX_VALUE; // make sure they don't get the max value
        }

        return new User(name, score, overall, games);
    }
}
