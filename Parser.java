/**
 * Parser — тоглогчийн бичсэн мөрийг команд болгоно.
 */
public class Parser {

    /**
     * "go east" → Command("go", "east"); "look" → Command("look", null); хоосон мөр → Command(null, null).
     * TODO: мөрийг trim, toLowerCase хийгээд split(" +")-оор үг болго.
     */
    public Command parse(String line) {
        return new Command(null, null);
    }
}
