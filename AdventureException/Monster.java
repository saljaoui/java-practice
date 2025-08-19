

public class Monster extends Character {
    public Monster(String name, int hp, Weapon weapon) {
        super(name, hp, weapon);
    }

    @Override
    public String toString() {
        String base;
        if (getCurrentHealth() <= 0) {
            base = String.format("%s is a monster and is dead", getName());
        } else {
            base = String.format("%s is a monster with %d HP", getName(), getCurrentHealth());
        }
        if (getWeapon() != null) {
                         base += String.format(
            " He has the weapon %s.",
            getWeapon().toString()
        );
        }
        return base;
    }

    public void attack(Character character) {
        if (this.getWeapon()!= null) {
        character.takeDamage(this.getWeapon().getDamage());
        } else {
        character.takeDamage(7);
        }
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