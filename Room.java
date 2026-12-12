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

    /** Өрөөний тайлбар ("ангид" гэх мэт). */
    public String getDescription() {
        return description;
    }

    /**
     * direction зүгт neighbor өрөө рүү гарц тавина.
     * TODO: exits-д хадгал.
     */
    public void setExit(String direction, Room neighbor) {
        exits.put(direction, neighbor);
    }

    /**
     * direction зүгийн хөрш өрөө; гарц байхгүй бол null.
     * TODO: exits-ээс ав.
     */

    public Room getExit(String direction) {
        return exits.get(direction);
    }
    
    /**
     * "Гарц: north east" — байгаа гарцууд north, east, south, west дарааллаар.
     * TODO: чиглэл бүрт containsKey-ээр шалга.
     */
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
    
    /**
     * item-ийг өрөөнд тавина.
     * TODO: items-д нэм.
     */
    public void addItem(Item item) {
    }

    /**
     * "Эд зүйл: ном цүнх" — нэмсэн дарааллаар.
     * TODO: item бүрийн нэрийг " "-тэй нэм (getExitString шиг).
     */
    public String getItemString() {
        return "Эд зүйл:";
    }

    /**
     * name нэртэй эд зүйлийг өрөөнөөс гаргаж буцаана; байхгүй бол null.
     * TODO: дугаартай for-оор хай, олдвол items.remove(i)-ийг буцаа.
     */
    public Item removeItem(String name) {
        return null;
    }

    /** "Чи ангид байна.", гарцууд, эд зүйл байвал тэдгээр — тус бүр шинэ мөрөнд. */
    public String getLongDescription() {
        String text = "Чи " + description + " байна.\n" + getExitString();
        if (!items.isEmpty()) {
            text = text + "\n" + getItemString();
        }
        return text;
    }
}
