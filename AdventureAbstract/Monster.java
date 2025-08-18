

public class Monster extends Character {
    public Monster(String name, int hp) {
        super(name, hp);
    }
    @Override
    public String toString() {
        if (getCurrentHealth() <= 0) {
            return String.format("%s is a monster and is dead", getName());
        }
        return String.format("%s is a monster with %s HP", getName(), getCurrentHealth());
    }

    public void attack(Character character) {
        character.takeDamage(7);
        if (character.getCurrentHealth() < 0) {
            character.setCurrentHealth(0);
        }
    }

    public void takeDamage(int damage) {
        int actualDamage = (int) Math.floor(damage * 0.8);
        setCurrentHealth(getCurrentHealth() - actualDamage);
    if (getCurrentHealth() < 0) {
        setCurrentHealth(0);
    }
    }
}