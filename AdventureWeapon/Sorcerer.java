public class Sorcerer extends Character implements Healer {

    private final int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
    }

    @Override
    public int getHealCapacity() {
        return healCapacity;
    }


    @Override
    public void heal(Character character) {
        int newHealth = character.getCurrentHealth() + healCapacity;
        if (newHealth > character.getMaxHealth()) {
            newHealth = character.getMaxHealth();
        }
        character.setCurrentHealth(newHealth);
    }

    @Override
    public String toString() {
        String base;

        if (getCurrentHealth() == 0) {
            base = String.format(
                "%s is a dead sorcerer. So bad, it could heal %d HP.",
                getName(), healCapacity
            );
        } else {
             base = String.format(
                "%s is a sorcerer with %d HP. It can heal %d HP.",
                getName(), getCurrentHealth(), healCapacity
            );
        }
        if (getWeapon()!= null) {
                          base += String.format(
            " He has the weapon %s.",
            getWeapon().toString()
        );
        }
        return  base;
    }

    public void attack(Character character) {
        heal(this);  
        if (this.getWeapon()!= null) {
        character.takeDamage(this.getWeapon().getDamage());
        } else {
        character.takeDamage(10);
        }

        if (character.getCurrentHealth() < 0) {
            character.setCurrentHealth(0);
        }
    }

    public void takeDamage(int damage) {
    setCurrentHealth(getCurrentHealth() - damage);
    if (getCurrentHealth() < 0) {
        setCurrentHealth(0);
    }
    }
}
