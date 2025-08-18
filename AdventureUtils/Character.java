import java.util.*;

public class Character {
    private final String name;
    private final int maxHealth;
    private int currentHealth;
    private static List<Character> allCharacters = new ArrayList<>();
    private static boolean fighting = false;

    public Character(String name, int maxHealth) {
        this.name = name;
        this.currentHealth = maxHealth;
        this.maxHealth = maxHealth;
        fighting = true;
        allCharacters.add(this);
    }

    public static String printStatus() {
        String add = "------------------------------------------";
        if (!fighting) {
            return String.format("%s\nNobody's fighting right now !\n%s\n", add, add);
        } else {
            StringBuilder res = new StringBuilder(add);
            res.append("\nCharacters currently fighting :\n");
            for (Character character : allCharacters) {
                res.append(" - ");
                res.append(character.toString());
                res.append("\n");
            }
            res.append(add);
            res.append("\n");
            return res.toString();
        }
    }

    public static Character fight(Character c1, Character c2) {
        while (c1.getCurrentHealth() > 0 && c2.getCurrentHealth() > 0) {
            c1.attack(c2);
            if (c2.getCurrentHealth() <= 0) break;
            c2.attack(c1);
            if (c1.getCurrentHealth() <= 0) break;
        }
        if (c1.getCurrentHealth() > 0) {
            return c1;
        } else {
            return c2;
        }
    }

    public int getMaxHealth() { return this.maxHealth; }
    public int getCurrentHealth() { return this.currentHealth; }
    public String getName() { return this.name; }

    @Override
    public String toString() {
        if (this.currentHealth <= 0) {
            return String.format("%s : KO", this.name);
        }
        return String.format("%s : %s/%s", this.name, this.currentHealth, this.maxHealth);
    }

    public void takeDamage(int damage) {
        this.currentHealth -= damage;
        if (this.currentHealth < 0) {
            this.currentHealth = 0;
        }
    }

    public void attack(Character character) {
        fighting = true;
        character.currentHealth -= 9;
        if (character.currentHealth < 0) {
            character.currentHealth = 0;
        }
    }
}