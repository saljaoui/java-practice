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
        return healCapacity;
    }

    @Override
    public void heal(Character character) throws DeadCharacterException {
        if (getCurrentHealth() <= 0) throw new DeadCharacterException(this);

        int newHealth = character.getCurrentHealth() + healCapacity;
        if (newHealth > character.getMaxHealth()) newHealth = character.getMaxHealth();
        character.setCurrentHealth(newHealth);
    }

    @Override
    public int getShield() {
        return shield;
    }

    @Override
    public String toString() {
        String base;
        if (getCurrentHealth() <= 0) {
            base = String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.", getName(), getShield(), getHealCapacity());
        } else {
            base = String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.", getName(), getCurrentHealth(), getHealCapacity(), getShield());
        }
        if (getWeapon() != null) base += " He has the weapon " + getWeapon();
        return base;
    }

    @Override
    public void attack(Character character) throws DeadCharacterException {
        if (getCurrentHealth() <= 0) throw new DeadCharacterException(this);

        heal(this);
        int dmg = (getWeapon() != null) ? getWeapon().getDamage() : 6;
        character.takeDamage(dmg);

        if (character.getCurrentHealth() < 0) character.setCurrentHealth(0);
    }

    @Override
    public void takeDamage(int damage) throws DeadCharacterException {
        if (getCurrentHealth() <= 0) throw new DeadCharacterException(this);

        int actualDamage = damage - shield;
        if (actualDamage < 0) actualDamage = 0;
        setCurrentHealth(getCurrentHealth() - actualDamage);

        if (getCurrentHealth() < 0) setCurrentHealth(0);
    }
}
