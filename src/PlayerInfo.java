import java.util.HashSet;
import java.util.Set;

public class PlayerInfo {
    private String name;
    private int hp;
    private static Set<String> usedNames = new HashSet<>();

    public PlayerInfo(String name) { // Constructor 1
        if(name == null || name.isEmpty()) name = "Player" + (usedNames.size()+1);
        if(usedNames.contains(name)) throw new IllegalArgumentException("name been used : " + name);
        this.name = name;
        this.hp = 100;
        usedNames.add(name);
    }

    public PlayerInfo(String name, int hp) { // Constructor 2 (Overloading)
        this(name);
        this.hp = hp;
    }

    public String getName() { return name; }
    public int getHP() { return hp; }
    public void takeDamage(int dmg) { hp = Math.max(0, hp - dmg); }

    public static void resetUsedNames() { usedNames.clear(); }
}