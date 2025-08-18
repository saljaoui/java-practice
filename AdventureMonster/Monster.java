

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
}