/**
 * Parser — тоглогчийн бичсэн мөрийг команд болгоно.
 */

public class Parser {

    /**
     * "go east" → Command("go", "east")
     * "look" → Command("look", null)
     * хоосон мөр → Command(null, null).
     */
    public Command parse(String line) {
        line = line.trim().toLowerCase();

        if (line.isEmpty()) {
            return new Command(null, null);
        }

        String[] words = line.split(" +");

        String firstWord = words[0];
        String secondWord = null;

        if (words.length > 1) {
            secondWord = words[1];
        }

        return new Command(firstWord, secondWord);
    }
}
