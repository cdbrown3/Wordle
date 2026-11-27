package file;

import game.WordDetail;

import java.io.*;
import java.util.*;

/**
 * Stores the words from a file so that we can handle loading in a random word
 */
public class Words {
    // Filename of the dictionary where word elements will be stored.
    private final String FILENAME;
    private final int REQUIRED_WORD_LENGTH;
    private ArrayList<String> words = new ArrayList<>();

    public Words(String file, int wordLength) throws RuntimeException{
        FILENAME = file;
        REQUIRED_WORD_LENGTH = wordLength;

        // try and load the file
        load();
    }

    public void load() throws RuntimeException
    {
        // read the input from the file and give each word an index
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILENAME));

            String line;
            int wordIndex = 0; // the index for the key of the word
            while ((line = reader.readLine()) != null)
            {
                //now line stores the word
                line = line.toUpperCase().strip();
                // check if the length of the word is less than our set maximum and that the word is valid i.e has no numbers or weird character
                if (line.length() == REQUIRED_WORD_LENGTH && isValidWord(line))
                {
                    words.add(line);
                    wordIndex++; // increment the word index since we have added the previous index to the map
                }
            }
            reader.close();
        }
        catch (FileNotFoundException e)
        {
            throw new RuntimeException("Failed to load the file containing words!");
        }
        catch (IOException e)
        {
            throw new RuntimeException("An error occurred while loading in the dictionary!");
        }
    }

    private boolean isValidWord(String word)
    {
        // A valid word does not have any numbers or other character types. Only letter characters.
        if (word == null || word.isEmpty())
        {
            return false;
        }

        // make sure it only contains characters and reject apostrophes
        for (char c : word.toCharArray())
        {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    /**
     * Method to get a randomized word from the dictionary
     * @return the random word
     */
    public String getWord()
    {
        // get a random word between 0 and the size of the map - 1
        Random generator = new Random();
        int wordIndex = generator.nextInt(0, words.size()); // 0 - map.size() - 1
        try {
            return words.get(wordIndex);
        }
        catch (Exception e)
        {
            // Call it again if the index was out of bounds
            return getWord();
        }
    }

    /**
     * Method to verify that the word passed is even an option in the loaded words
     * @param word word to check against
     * @return true if a word exists in the map matching the word, false if it doesn't
     */
    public boolean verifyWordOption(String word)
    {
        // Loop through each pair and see
        return words.contains(word.toUpperCase());
    }
}
