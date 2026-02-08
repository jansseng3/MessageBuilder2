public class MessageBuilder {
    private String message;
    private int numWords;
    private String abb;
    private String[] tests = {"the", "book", "on", "the", "table"};

public MessageBuilder(String startingWord) { /* to be implemented in part (a) */
    String message = startingWord + " ";
    int numWords = 1;
    String abb = message.substring(0,1);
    String nextWord = getNextWord(startingWord);

    while (nextWord != null) {
        String message = startingWord + " " + nextWord;
        numWords++;
        nextWord = getNextWord();

    }
}
/**
 * Returns a word to follow the word specified by the
 * parameter or null if there are no remaining words.
 * Precondition: s is a single word with no spaces.
 * Postcondition: Returns an individual word with no spaces.
 */
public String getNextWord(String s) { /* implementation not shown */
    numWords++;
    if (tests.length > 5) {
        message = message + " " +
    }
}
/**
 * Returns an abbreviation for the instance variable message,
 * as described in part (b)
 * Preconditions: Each word in message is separated by a
 *
 *
 * Postcondition: message is unchanged.
 */
public String getAbbreviation() { /* to be implemented in part (b) */
    for (int i = 0; i < message.length(); i++) {
        if (message.substring((i - 1), i).equals(" ")) {
            abb = abb + message.substring(i+1,i+2);
        }
    }
}

/* There may be instance variables, constructors, and methods
that are not shown. */
}