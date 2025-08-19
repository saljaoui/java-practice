public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;
    public Templar(String name, int maxHealth, int healCapacity, int shield, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }

    @Override
    public int getHealCapacity() {
        return this.healCapacity;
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
    public int getShield() {
        return this.shield;
    }

    @Override
    public String toString() {
        String base;

        if (getCurrentHealth() == 0) {
            base = String.format(
            "%s has been beaten, even with its %d shield. So bad, it could heal %d HP.",
            getName(), getShield(), getHealCapacity()
        );
        } else {
             base = String.format(
            "%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.",
            getName(), getCurrentHealth(), getHealCapacity(), getShield()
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
        character.takeDamage(6);
        }

        if (character.getCurrentHealth() < 0) {
            character.setCurrentHealth(0);
        }
    }

    public void takeDamage(int damage) {
        int actualDamage = damage - shield;
        if (actualDamage < 0) {
            actualDamage = 0;
        }
        setCurrentHealth(getCurrentHealth() - actualDamage);
        if (getCurrentHealth() < 0) {
        setCurrentHealth(0);
        }
    }
}