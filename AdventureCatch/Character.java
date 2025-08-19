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


// fight must not throw: catch DeadCharacterException inside
public static Character fight(Character c1, Character c2) {
while (c1.getCurrentHealth() > 0 && c2.getCurrentHealth() > 0) {
try {
c1.attack(c2);
} catch (DeadCharacterException e) {
System.out.println(e.getMessage());
break;
}


if (c2.getCurrentHealth() <= 0) break;


try {
c2.attack(c1);
} catch (DeadCharacterException e) {
System.out.println(e.getMessage());
break;
}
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


// abstract signatures declare the checked exception
public abstract void takeDamage(int damage) throws DeadCharacterException;
public abstract void attack(Character character) throws DeadCharacterException;
}