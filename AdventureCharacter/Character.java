
public class Character {
    String final name;
    int final maxHealth;
    int currentHealth;

    public Character(String name, int maxHealth) {
        this.name = name;
        this.currentHealth = maxHealth;
        this.maxHealth = maxHealth;
    }

    public int getMaxHealth() { return maxHealth; }
    public int getCurrentHealth() { return currentHealth; }
    public String getName() { return name; }


    public String toString() {
        if (this.currentHealth == 0) {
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
        character.currentHealth -= 9;
        if (character.currentHealth < 0) {
            character.currentHealth = 0;
        }
    }
}
