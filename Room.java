
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Room — адал явдлын нэг өрөө: тайлбар ба гарцууд.
 * Гарц бүр: чиглэл ("north", "east", ...) → хөрш өрөө.
 */
public class Room {
    private String description;
    private HashMap<String, Room> exits;
    private ArrayList<Item> items;

    /** roomDescription тайлбартай, гарцгүй өрөө. */
    public Room(String roomDescription) {
        description = roomDescription;
        exits = new HashMap<>();
        items = new ArrayList<>();
    }

    /** Өрөөний тайлбар. */
    public String getDescription() {
        return description;
    }

    /** Гарц нэмнэ. */
    public void setExit(String direction, Room neighbor) {
        exits.put(direction, neighbor);
    }

    /** Хөрш өрөөг буцаана. */
    public Room getExit(String direction) {
        return exits.get(direction);
    }

    /** Байгаа гарцуудыг харуулна. */
    public String getExitString() {
        String returnString = "Гарц:";
        String[] directions = {"north", "east", "south", "west"};

        for (String dir : directions) {
            if (exits.containsKey(dir)) {
                returnString += " " + dir;
            }
        }

        return returnString;
    }

    /** Item-ийг өрөөнд нэмнэ. */
    public void addItem(Item item) {
        items.add(item);
    }

    /** Өрөөнд байгаа эд зүйлсийн нэрийг буцаана. */
    public String getItemString() {
        String returnString = "Эд зүйл:";

        for (Item item : items) {
            returnString += " " + item.getName();
        }

        return returnString;
    }

    /** Нэрээр нь эд зүйлийг хайж, олдвол устган буцаана. */
    public Item removeItem(String name) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getName().equals(name)) {
                return items.remove(i);
            }
        }

        return null;
    }

    /** Өрөөний дэлгэрэнгүй тайлбар. */
    public String getLongDescription() {
        String text = "Чи " + description + " байна.\n" + getExitString();

        if (!items.isEmpty()) {
            text = text + "\n" + getItemString();
        }

        return text;
    }
}
