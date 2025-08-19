import java.util.*;

public abstract class Character {
    private final String name;
    private final int maxHealth;
    private int currentHealth;
    private static List<Character> allCharacters = new ArrayList<>();
    private Weapon weapon;

    protected void setCurrentHealth(int newCurrentHealth) {
        this.currentHealth = newCurrentHealth;
    }

    public Character(String name, int maxHealth, Weapon weapon) {
        this.name = name;
        this.weapon = weapon;
        this.currentHealth = maxHealth;
        this.maxHealth = maxHealth;
        allCharacters.add(this);
    }

public static String printStatus() {
    String add = "------------------------------------------";
    if (allCharacters.isEmpty()) {
        return String.format("%s%nNobody's fighting right now !%n%s%n", add, add);
    } else {
        StringBuilder res = new StringBuilder(add);
        res.append("\nCharacters currently fighting :\n");
        for (Character character : allCharacters) {
            res.append(" - ").append(character.toString()).append("\n");
        }
        res.append(add).append("\n");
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
    public Weapon getWeapon() { return this.weapon; }


    @Override
    public String toString() {
        if (this.currentHealth <= 0) {
            return String.format("%s : KO", this.name);
        }
        return String.format("%s : %s/%s", this.name, this.currentHealth, this.maxHealth);
    }
    
    public abstract void takeDamage(int damage);
    public abstract void attack(Character character);
    // public void takeDamage(int damage) {
    //     this.currentHealth -= damage;
    //     if (this.currentHealth < 0) {
    //         this.currentHealth = 0;
    //     }
    // }

    // public void attack(Character character) {
    //     character.takeDamage(9);
    //     if (character.currentHealth < 0) {
    //         character.currentHealth = 0;
    //     }
    // }
}